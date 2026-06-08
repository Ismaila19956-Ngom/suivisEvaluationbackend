package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.ProjetSoumis;
import com.evaluation.suivi.repositories.ProjetSoumisRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjetSoumisService {

    private final ProjetSoumisRepository repository;

    public ProjetSoumisService(ProjetSoumisRepository repository) {
        this.repository = repository;
    }

    public List<ProjetSoumis> getAll() {
        return repository.findAll();
    }

    public ProjetSoumis save(ProjetSoumis projet) {
        return repository.save(projet);
    }

    public ProjetSoumis updateStatut(Long id, String statut) {
        ProjetSoumis projet = repository.findById(id).orElseThrow(() -> new RuntimeException("Projet introuvable"));
        projet.setStatut(statut);
        return repository.save(projet);
    }
}
