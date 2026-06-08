package com.evaluation.suivi.controllers;

import com.evaluation.suivi.models.ParametreDTO;
import com.evaluation.suivi.services.ParametreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parametres")
@RequiredArgsConstructor
public class ParametreController {

    private final ParametreService parametreService;

    @GetMapping
    public ResponseEntity<List<ParametreDTO>> getAll() {
        return ResponseEntity.ok(parametreService.getAll());
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<ParametreDTO>> getByType(@PathVariable String type) {
        return ResponseEntity.ok(parametreService.getByType(type));
    }

    @GetMapping("/type/{type}/actifs")
    public ResponseEntity<List<ParametreDTO>> getActifsByType(@PathVariable String type) {
        return ResponseEntity.ok(parametreService.getActifsByType(type));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParametreDTO> getById(@PathVariable Long id) {
        return parametreService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ParametreDTO> create(@Valid @RequestBody ParametreDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(parametreService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParametreDTO> update(@PathVariable Long id, @Valid @RequestBody ParametreDTO dto) {
        return ResponseEntity.ok(parametreService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        parametreService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
