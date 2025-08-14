package com.salon.service;

import com.salon.entity.RendezVous;
import com.salon.entity.Client;
import com.salon.entity.Coiffeur;
import com.salon.entity.Salon;
import com.salon.repository.RendezVousRepository;
import com.salon.repository.ClientRepository;
import com.salon.repository.CoiffeurRepository;
import com.salon.repository.SalonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RendezVousService {
    
    @Autowired
    private RendezVousRepository rendezVousRepository;
    
    @Autowired
    private ClientRepository clientRepository;
    
    @Autowired
    private CoiffeurRepository coiffeurRepository;
    
    @Autowired
    private SalonRepository salonRepository;
    
    public List<RendezVous> getAllRendezVous() {
        return rendezVousRepository.findAll();
    }
    
    public Optional<RendezVous> getRendezVousById(Long id) {
        return rendezVousRepository.findById(id);
    }
    
    public List<RendezVous> getRendezVousByClient(Long clientId) {
        return rendezVousRepository.findByClientId(clientId);
    }
    
    public List<RendezVous> getRendezVousByCoiffeur(Long coiffeurId) {
        return rendezVousRepository.findByCoiffeurId(coiffeurId);
    }
    
    public List<RendezVous> getRendezVousBySalon(Long salonId) {
        return rendezVousRepository.findBySalonId(salonId);
    }
    
    public RendezVous createRendezVous(RendezVous rendezVous, Long clientId, Long coiffeurId, Long salonId) {
        Client client = clientRepository.findById(clientId)
            .orElseThrow(() -> new RuntimeException("Client non trouvé"));
        
        Coiffeur coiffeur = coiffeurRepository.findById(coiffeurId)
            .orElseThrow(() -> new RuntimeException("Coiffeur non trouvé"));
        
        Salon salon = salonRepository.findById(salonId)
            .orElseThrow(() -> new RuntimeException("Salon non trouvé"));
        
        if (isSlotAvailable(coiffeurId, rendezVous.getDateHeure())) {
            rendezVous.setClient(client);
            rendezVous.setCoiffeur(coiffeur);
            rendezVous.setSalon(salon);
            rendezVous.setStatut(RendezVous.STATUS_CONFIRME);
            
            return rendezVousRepository.save(rendezVous);
        } else {
            throw new RuntimeException("Créneau non disponible");
        }
    }
    
    public RendezVous updateRendezVous(Long id, RendezVous rendezVousDetails) {
        RendezVous rendezVous = rendezVousRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Rendez-vous non trouvé"));
        
        rendezVous.setDateHeure(rendezVousDetails.getDateHeure());
        rendezVous.setService(rendezVousDetails.getService());
        rendezVous.setStatut(rendezVousDetails.getStatut());
        rendezVous.setCommentaire(rendezVousDetails.getCommentaire());
        
        return rendezVousRepository.save(rendezVous);
    }
    
    public void deleteRendezVous(Long id) {
        rendezVousRepository.deleteById(id);
    }
    
    public boolean isSlotAvailable(Long coiffeurId, LocalDateTime dateHeure) {
        LocalDateTime start = dateHeure.minusHours(1);
        LocalDateTime end = dateHeure.plusHours(1);
        
        List<RendezVous> existingRendezVous = rendezVousRepository
            .findByCoiffeurIdAndDateHeureBetween(coiffeurId, start, end);
        
        return existingRendezVous.isEmpty();
    }
    
    public List<RendezVous> getAvailableSlots(Long coiffeurId, LocalDateTime date) {
        LocalDateTime startOfDay = date.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        
        List<RendezVous> existingRendezVous = rendezVousRepository
            .findByCoiffeurIdAndDateHeureBetween(coiffeurId, startOfDay, endOfDay);
        
        return existingRendezVous;
    }
}
