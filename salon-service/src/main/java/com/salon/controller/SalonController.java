package com.salon.controller;

import com.salon.entity.Salon;
import com.salon.service.SalonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/salons")
@CrossOrigin(origins = "*")
public class SalonController {
    
    @Autowired
    private SalonService salonService;
    
    @GetMapping
    public ResponseEntity<List<Salon>> getAllSalons() {
        return ResponseEntity.ok(salonService.getAllSalons());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Salon> getSalonById(@PathVariable Long id) {
        return salonService.getSalonById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Salon> createSalon(@RequestBody Salon salon) {
        Salon createdSalon = salonService.createSalon(salon);
        return ResponseEntity.ok(createdSalon);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Salon> updateSalon(@PathVariable Long id, @RequestBody Salon salon) {
        Salon updatedSalon = salonService.updateSalon(id, salon);
        return ResponseEntity.ok(updatedSalon);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSalon(@PathVariable Long id) {
        salonService.deleteSalon(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/initialize")
    public ResponseEntity<Void> initializeSalons() {
        salonService.initializeSalons();
        return ResponseEntity.ok().build();
    }
}
