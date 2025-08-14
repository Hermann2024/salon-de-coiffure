package com.salon.controller;

import com.salon.entity.Avis;
import com.salon.service.AvisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/avis")
@CrossOrigin(origins = "*")
public class AvisController {
    
    @Autowired
    private AvisService avisService;
    
    @GetMapping
    public ResponseEntity<List<Avis>> getAllAvis() {
        return ResponseEntity.ok(avisService.getAllAvis());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Avis> getAvisById(@PathVariable Long id) {
        return avisService.getAvisById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/salon/{salonId}")
    public ResponseEntity<List<Avis>> getAvisBySalon(@PathVariable Long salonId) {
        return ResponseEntity.ok(avisService.getAvisBySalon(salonId));
    }
    
    @GetMapping("/coiffeur/{coiffeurId}")
    public ResponseEntity<List<Avis>> getAvisByCoiffeur(@PathVariable Long coiffeurId) {
        return ResponseEntity.ok(avisService.getAvisByCoiffeur(coiffeurId));
    }
    
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Avis>> getAvisByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(avisService.getAvisByClient(clientId));
    }
    
    @PostMapping
    public ResponseEntity<Avis> createAvis(
            @RequestBody Avis avis,
            @RequestParam Long clientId,
            @RequestParam Long coiffeurId,
            @RequestParam Long salonId) {
        
        Avis createdAvis = avisService.createAvis(avis, clientId, coiffeurId, salonId);
        return ResponseEntity.ok(createdAvis);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Avis> updateAvis(@PathVariable Long id, @RequestBody Avis avis) {
        Avis updatedAvis = avisService.updateAvis(id, avis);
        return ResponseEntity.ok(updatedAvis);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAvis(@PathVariable Long id) {
        avisService.deleteAvis(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/salon/{salonId}/average-rating")
    public ResponseEntity<Double> getAverageRatingBySalon(@PathVariable Long salonId) {
        double averageRating = avisService.getAverageRatingBySalon(salonId);
        return ResponseEntity.ok(averageRating);
    }
    
    @GetMapping("/coiffeur/{coiffeurId}/average-rating")
    public ResponseEntity<Double> getAverageRatingByCoiffeur(@PathVariable Long coiffeurId) {
        double averageRating = avisService.getAverageRatingByCoiffeur(coiffeurId);
        return ResponseEntity.ok(averageRating);
    }
}
