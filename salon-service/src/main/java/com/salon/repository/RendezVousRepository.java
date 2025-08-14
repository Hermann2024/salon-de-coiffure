package com.salon.repository;

import com.salon.entity.RendezVous;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {
    List<RendezVous> findByCoiffeurIdAndDateHeureBetween(Long coiffeurId, LocalDateTime start, LocalDateTime end);
    List<RendezVous> findByClientId(Long clientId);
    List<RendezVous> findBySalonId(Long salonId);
    List<RendezVous> findByStatut(String statut);
}
