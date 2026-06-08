package com.evaluation.suivi.controllers;

import com.evaluation.suivi.models.VisiteDTO;
import com.evaluation.suivi.services.EntrepreneurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entrepreneurs/{entrepreneurId}/visites")
@RequiredArgsConstructor
public class VisiteController {

    private final EntrepreneurService entrepreneurService;

    @GetMapping
    public ResponseEntity<List<VisiteDTO>> getAll(@PathVariable Long entrepreneurId) {
        return ResponseEntity.ok(entrepreneurService.getVisites(entrepreneurId));
    }

    @PostMapping
    public ResponseEntity<VisiteDTO> create(
            @PathVariable Long entrepreneurId,
            @Valid @RequestBody VisiteDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(entrepreneurService.addVisite(entrepreneurId, dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VisiteDTO> update(
            @PathVariable Long entrepreneurId,
            @PathVariable Long id,
            @Valid @RequestBody VisiteDTO dto) {
        return ResponseEntity.ok(entrepreneurService.updateVisite(entrepreneurId, id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long entrepreneurId,
            @PathVariable Long id) {
        entrepreneurService.deleteVisite(entrepreneurId, id);
        return ResponseEntity.noContent().build();
    }
}
