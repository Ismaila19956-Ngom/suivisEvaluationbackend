package com.evaluation.suivi.repositories;

import com.evaluation.suivi.entities.AuditEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditRepository extends JpaRepository<AuditEntity, Long> {
    Page<AuditEntity> findAllByOrderByDateActionDesc(Pageable pageable);
}
