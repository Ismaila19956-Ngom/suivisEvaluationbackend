package com.evaluation.suivi.repositories;

import com.evaluation.suivi.entities.EntrepreneurEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntrepreneurRepository extends JpaRepository<EntrepreneurEntity, Long> {
}
