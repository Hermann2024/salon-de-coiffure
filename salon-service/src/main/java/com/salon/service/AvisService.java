package com.salon.service;

import com.salon.entity.Avis;
import com.salon.entity.Client;
import com.salon.entity.Coiffeur;
import com.salon.entity.Salon;
import com.salon.repository.AvisRepository;
import com.salon.repository.ClientRepository;
import com.salon.repository.CoiffeurRepository;
import com.salon.repository.SalonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AvisService {
    
    @Autowired
    private AvisRepository avisRepository;
    
    @Autowired
    private ClientRepository clientRepository;
    
    @Autowired
    private CoiffeurRepository coiffeurRepository;
    
    @Autowired
    private SalonRepository salonRepository;
    
    public List<Avis> getAllAvis() {
        return avisRepository.findAll();
    }
    
    public Optional<Avis> getAvisById(Long id) {
        return avisRepository.findById(id);
    }
    
    public List<Avis> getAvisBySalon(Long salonId) {
        return avisRepository.findBySalonId(salonId);
    }
    
    public List<Avis> getAvisByCoiffeur(Long coiffeurId) {
        return avisRepository.findByCoiffeurId(coiffeurId);
    }
    
    public List<Avis> getAvisByClient(Long clientId) {
        return avisRepository.findByClientId(clientId);
    }
    
    public Avis createAvis(Avis avis, Long clientId, Long coiffeurId, Long salonId) {
        Client client = clientRepository.findById(clientId)
            .orElseThrow(() -> new RuntimeException("Client non trouvé"));
        
        Coiffeur coiffeur = coiffeurRepository.findById(coiffeurId)
            .orElseThrow(() -> new RuntimeException("Coiffeur non trouvé"));
        
        Salon salon = salonRepository.findById(salonId)
            .orElseThrow(() -> new RuntimeException("Salon non trouvé"));
        
        avis.setClient(client);
        avis.setCoiffeur(coiffeur);
        avis.setSalon(salon);
        
        return avisRepository.save(avis);
    }
    
    public Avis updateAvis(Long id, Avis avisDetails) {
        Avis avis = avisRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Avis non trouvé"));
        
        avis.setNote(avisDetails.getNote());
        avis.setCommentaire(avisDetails.getCommentaire());
        
        return avisRepository.save(avis);
    }
    
    public void deleteAvis(Long id) {
        avisRepository.deleteById(id);
    }
    
    public double getAverageRatingBySalon(Long salonId) {
        List<Avis> avis = avisRepository.findBySalonId(salonId);
        if (avis.isEmpty()) {
            return 0.0;
        }
        
        double sum = avis.stream()
            .mapToDouble(Avis::getNote)
            .sum();
        
        return sum / avis.size();
    }
    
    public double getAverageRatingByCoiffeur(Long coiffeurId) {
        List<Avis> avis = avisRepository.findByCoiffeurId(coiffeurId);
        if (avis.isEmpty()) {
            return 0.0;
        }
        
        double sum = avis.stream()
            .mapToDouble(Avis::getNote)
            .sum();
        
        return sum / avis.size();
    }
}
