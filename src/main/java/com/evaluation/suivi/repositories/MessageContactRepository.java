package com.evaluation.suivi.repositories;

import com.evaluation.suivi.entities.MessageContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageContactRepository extends JpaRepository<MessageContact, Long> {
}
