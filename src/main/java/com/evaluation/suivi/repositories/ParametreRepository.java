package com.evaluation.suivi.repositories;

import com.evaluation.suivi.entities.ParametreEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParametreRepository extends JpaRepository<ParametreEntity, Long> {
    List<ParametreEntity> findByTypeOrderByLibelleAsc(String type);
    List<ParametreEntity> findByTypeAndActifTrueOrderByLibelleAsc(String type);
    Optional<ParametreEntity> findByTypeAndCode(String type, String code);
}
