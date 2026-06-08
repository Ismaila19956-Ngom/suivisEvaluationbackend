package com.evaluation.suivi.controllers;

import com.evaluation.suivi.models.StatRemboursementBeneficiaireDTO;
import com.evaluation.suivi.models.StatRemboursementDepartementDTO;
import com.evaluation.suivi.services.StatistiquesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/statistiques")
@RequiredArgsConstructor
public class StatistiquesController {

    private final StatistiquesService statistiquesService;

    @GetMapping("/beneficiaire/{id}")
    public ResponseEntity<StatRemboursementBeneficiaireDTO> getStatBeneficiaire(@PathVariable Long id) {
        return ResponseEntity.ok(statistiquesService.getStatBeneficiaire(id));
    }

    @GetMapping("/departement/{nomDepartement}")
    public ResponseEntity<StatRemboursementDepartementDTO> getStatDepartement(@PathVariable String nomDepartement) {
        return ResponseEntity.ok(statistiquesService.getStatDepartement(nomDepartement));
    }

    @GetMapping("/beneficiaires")
    public ResponseEntity<List<StatRemboursementBeneficiaireDTO>> getAllStatsBeneficiaires() {
        return ResponseEntity.ok(statistiquesService.getAllStatsBeneficiaires());
    }

    @GetMapping("/departements")
    public ResponseEntity<List<StatRemboursementDepartementDTO>> getAllStatsDepartements() {
        return ResponseEntity.ok(statistiquesService.getAllStatsDepartements());
    }

    @GetMapping("/global")
    public ResponseEntity<StatRemboursementDepartementDTO> getStatGlobal() {
        return ResponseEntity.ok(statistiquesService.getStatGlobal());
    }
}
