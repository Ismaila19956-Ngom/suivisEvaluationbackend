package com.evaluation.suivi.repositories;

import com.evaluation.suivi.entities.RemboursementEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RemboursementRepository extends JpaRepository<RemboursementEntity, Long> {
    List<RemboursementEntity> findByEntrepreneurId(Long entrepreneurId);
}
