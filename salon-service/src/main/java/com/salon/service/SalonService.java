package com.salon.service;

import com.salon.entity.Salon;
import com.salon.repository.SalonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SalonService {
    
    @Autowired
    private SalonRepository salonRepository;
    
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }
    
    public Optional<Salon> getSalonById(Long id) {
        return salonRepository.findById(id);
    }
    
    public Salon createSalon(Salon salon) {
        return salonRepository.save(salon);
    }
    
    public Salon updateSalon(Long id, Salon salonDetails) {
        Salon salon = salonRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Salon non trouvé"));
        
        salon.setNom(salonDetails.getNom());
        salon.setAdresse(salonDetails.getAdresse());
        salon.setTelephone(salonDetails.getTelephone());
        salon.setEmail(salonDetails.getEmail());
        salon.setVille(salonDetails.getVille());
        salon.setCodePostal(salonDetails.getCodePostal());
        
        return salonRepository.save(salon);
    }
    
    public void deleteSalon(Long id) {
        salonRepository.deleteById(id);
    }
    
    public void initializeSalons() {
        if (salonRepository.count() == 0) {
            Salon salon1 = new Salon("Salon Élégance", "123 Rue de la Paix", "01 23 45 67 89", 
                "contact@salon-elegance.fr", "Paris", "75001");
            salonRepository.save(salon1);
            
            Salon salon2 = new Salon("Salon Moderne", "456 Avenue des Champs", "01 98 76 54 32", 
                "contact@salon-moderne.fr", "Paris", "75008");
            salonRepository.save(salon2);
        }
    }
}
