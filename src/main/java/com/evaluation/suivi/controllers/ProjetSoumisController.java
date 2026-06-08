package com.evaluation.suivi.controllers;

import com.evaluation.suivi.entities.ProjetSoumis;
import com.evaluation.suivi.services.ProjetSoumisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projets-soumis")
@CrossOrigin(origins = "*")
public class ProjetSoumisController {

    private final ProjetSoumisService service;

    public ProjetSoumisController(ProjetSoumisService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProjetSoumis> getAll() {
        return service.getAll();
    }

    @PostMapping
    public ProjetSoumis create(@RequestBody ProjetSoumis projet) {
        return service.save(projet);
    }

    @PutMapping("/{id}/statut")
    public ResponseEntity<ProjetSoumis> updateStatut(@PathVariable Long id, @RequestParam String statut) {
        return ResponseEntity.ok(service.updateStatut(id, statut));
    }
}
