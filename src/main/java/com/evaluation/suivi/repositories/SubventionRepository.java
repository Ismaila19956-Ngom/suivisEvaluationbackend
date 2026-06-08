package com.evaluation.suivi.repositories;

import com.evaluation.suivi.entities.SubventionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubventionRepository extends JpaRepository<SubventionEntity, Long> {
    Optional<SubventionEntity> findByAnnee(int annee);
}
