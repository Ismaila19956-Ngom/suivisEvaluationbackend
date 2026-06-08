package com.evaluation.suivi.repositories;

import com.evaluation.suivi.entities.VisiteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VisiteRepository extends JpaRepository<VisiteEntity, Long> {
    List<VisiteEntity> findByEntrepreneurId(Long entrepreneurId);
}
