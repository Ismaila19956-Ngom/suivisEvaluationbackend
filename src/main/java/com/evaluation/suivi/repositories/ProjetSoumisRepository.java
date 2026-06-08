package com.evaluation.suivi.repositories;

import com.evaluation.suivi.entities.ProjetSoumis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjetSoumisRepository extends JpaRepository<ProjetSoumis, Long> {
}
