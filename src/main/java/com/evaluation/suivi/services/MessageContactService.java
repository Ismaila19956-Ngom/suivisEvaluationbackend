package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.MessageContact;
import com.evaluation.suivi.repositories.MessageContactRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MessageContactService {

    private final MessageContactRepository repository;

    public MessageContactService(MessageContactRepository repository) {
        this.repository = repository;
    }

    public List<MessageContact> getAll() {
        return repository.findAll();
    }

    public MessageContact save(MessageContact message) {
        return repository.save(message);
    }

    public MessageContact updateStatut(Long id, String statut) {
        MessageContact message = repository.findById(id).orElseThrow(() -> new RuntimeException("Message introuvable"));
        message.setStatut(statut);
        return repository.save(message);
    }

    public MessageContact markAsRead(Long id) {
        MessageContact message = repository.findById(id).orElseThrow(() -> new RuntimeException("Message introuvable"));
        message.setLu(true);
        return repository.save(message);
    }
}
