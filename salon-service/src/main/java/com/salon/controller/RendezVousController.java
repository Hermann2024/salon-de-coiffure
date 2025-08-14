package com.salon.controller;

import com.salon.entity.RendezVous;
import com.salon.service.RendezVousService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/rendez-vous")
@CrossOrigin(origins = "*")
public class RendezVousController {
    
    @Autowired
    private RendezVousService rendezVousService;
    
    @GetMapping
    public ResponseEntity<List<RendezVous>> getAllRendezVous() {
        return ResponseEntity.ok(rendezVousService.getAllRendezVous());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<RendezVous> getRendezVousById(@PathVariable Long id) {
        return rendezVousService.getRendezVousById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<RendezVous>> getRendezVousByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(rendezVousService.getRendezVousByClient(clientId));
    }
    
    @GetMapping("/coiffeur/{coiffeurId}")
    public ResponseEntity<List<RendezVous>> getRendezVousByCoiffeur(@PathVariable Long coiffeurId) {
        return ResponseEntity.ok(rendezVousService.getRendezVousByCoiffeur(coiffeurId));
    }
    
    @GetMapping("/salon/{salonId}")
    public ResponseEntity<List<RendezVous>> getRendezVousBySalon(@PathVariable Long salonId) {
        return ResponseEntity.ok(rendezVousService.getRendezVousBySalon(salonId));
    }
    
    @PostMapping
    public ResponseEntity<RendezVous> createRendezVous(
            @RequestBody RendezVous rendezVous,
            @RequestParam Long clientId,
            @RequestParam Long coiffeurId,
            @RequestParam Long salonId) {
        
        RendezVous createdRendezVous = rendezVousService.createRendezVous(rendezVous, clientId, coiffeurId, salonId);
        return ResponseEntity.ok(createdRendezVous);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<RendezVous> updateRendezVous(@PathVariable Long id, @RequestBody RendezVous rendezVous) {
        RendezVous updatedRendezVous = rendezVousService.updateRendezVous(id, rendezVous);
        return ResponseEntity.ok(updatedRendezVous);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRendezVous(@PathVariable Long id) {
        rendezVousService.deleteRendezVous(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/coiffeur/{coiffeurId}/available-slots")
    public ResponseEntity<List<RendezVous>> getAvailableSlots(
            @PathVariable Long coiffeurId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDateTime date) {
        
        List<RendezVous> availableSlots = rendezVousService.getAvailableSlots(coiffeurId, date);
        return ResponseEntity.ok(availableSlots);
    }
    
    @GetMapping("/coiffeur/{coiffeurId}/check-availability")
    public ResponseEntity<Boolean> checkSlotAvailability(
            @PathVariable Long coiffeurId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateHeure) {
        
        boolean isAvailable = rendezVousService.isSlotAvailable(coiffeurId, dateHeure);
        return ResponseEntity.ok(isAvailable);
    }
}
