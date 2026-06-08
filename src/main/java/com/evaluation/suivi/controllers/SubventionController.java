package com.evaluation.suivi.controllers;

import com.evaluation.suivi.models.SubventionDTO;
import com.evaluation.suivi.services.SubventionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subventions")
@RequiredArgsConstructor
public class SubventionController {

    private final SubventionService subventionService;

    @GetMapping
    public ResponseEntity<List<SubventionDTO>> getAll() {
        return ResponseEntity.ok(subventionService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubventionDTO> getById(@PathVariable Long id) {
        return subventionService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SubventionDTO> create(@Valid @RequestBody SubventionDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(subventionService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubventionDTO> update(@PathVariable Long id, @Valid @RequestBody SubventionDTO dto) {
        return ResponseEntity.ok(subventionService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        subventionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
