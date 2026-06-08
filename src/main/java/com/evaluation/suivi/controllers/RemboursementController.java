package com.evaluation.suivi.controllers;

import com.evaluation.suivi.models.RemboursementDTO;
import com.evaluation.suivi.services.EntrepreneurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entrepreneurs/{entrepreneurId}/remboursements")
@RequiredArgsConstructor
public class RemboursementController {

    private final EntrepreneurService entrepreneurService;

    @GetMapping
    public ResponseEntity<List<RemboursementDTO>> getAll(@PathVariable Long entrepreneurId) {
        return ResponseEntity.ok(entrepreneurService.getRemboursements(entrepreneurId));
    }

    @PostMapping
    public ResponseEntity<RemboursementDTO> create(
            @PathVariable Long entrepreneurId,
            @Valid @RequestBody RemboursementDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(entrepreneurService.addRemboursement(entrepreneurId, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long entrepreneurId,
            @PathVariable Long id) {
        entrepreneurService.deleteRemboursement(entrepreneurId, id);
        return ResponseEntity.noContent().build();
    }
}
