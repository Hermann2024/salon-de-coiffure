package com.salon.repository;

import com.salon.entity.Coiffeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CoiffeurRepository extends JpaRepository<Coiffeur, Long> {
    List<Coiffeur> findBySalonId(Long salonId);
    List<Coiffeur> findBySpecialite(String specialite);
}
