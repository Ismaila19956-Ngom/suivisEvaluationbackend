package com.evaluation.suivi.controllers;

import com.evaluation.suivi.models.SecteurDTO;
import com.evaluation.suivi.services.SecteurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/secteurs")
@RequiredArgsConstructor
public class SecteurController {

    private final SecteurService secteurService;

    @GetMapping
    public ResponseEntity<List<SecteurDTO>> getAll() {
        return ResponseEntity.ok(secteurService.getAll());
    }

    @GetMapping("/actifs")
    public ResponseEntity<List<SecteurDTO>> getActifs() {
        return ResponseEntity.ok(secteurService.getActifs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SecteurDTO> getById(@PathVariable Long id) {
        return secteurService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SecteurDTO> create(@Valid @RequestBody SecteurDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(secteurService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SecteurDTO> update(@PathVariable Long id, @Valid @RequestBody SecteurDTO dto) {
        return ResponseEntity.ok(secteurService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        secteurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
