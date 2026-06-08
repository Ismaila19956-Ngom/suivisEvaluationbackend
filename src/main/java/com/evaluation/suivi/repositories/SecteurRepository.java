package com.evaluation.suivi.repositories;

import com.evaluation.suivi.entities.SecteurEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SecteurRepository extends JpaRepository<SecteurEntity, Long> {
    List<SecteurEntity> findByActifTrue();
    boolean existsByNom(String nom);
}
