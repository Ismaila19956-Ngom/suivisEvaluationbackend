package com.evaluation.suivi.controllers;

import com.evaluation.suivi.models.EntrepreneurDTO;
import com.evaluation.suivi.services.EntrepreneurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entrepreneurs")
@RequiredArgsConstructor
public class EntrepreneurController {

    private final EntrepreneurService entrepreneurService;

    @GetMapping
    public ResponseEntity<List<EntrepreneurDTO>> getAll() {
        return ResponseEntity.ok(entrepreneurService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntrepreneurDTO> getById(@PathVariable Long id) {
        return entrepreneurService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EntrepreneurDTO> add(@Valid @RequestBody EntrepreneurDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(entrepreneurService.add(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntrepreneurDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody EntrepreneurDTO dto) {
        return ResponseEntity.ok(entrepreneurService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        entrepreneurService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/incubation")
    public ResponseEntity<Void> updateIncubation(
            @PathVariable Long id,
            @RequestBody EntrepreneurDTO.Incubation incubation) {
        entrepreneurService.updateIncubation(id, incubation);
        return ResponseEntity.ok().build();
    }
}
