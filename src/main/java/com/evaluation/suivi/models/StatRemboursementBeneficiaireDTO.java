package com.evaluation.suivi.models;

import lombok.Data;

@Data
public class StatRemboursementBeneficiaireDTO {
    private Long entrepreneurId;
    private String nom;
    private String prenom;
    private double montantPret; // Sera toujours 500000
    private double totalVerse;
    private double reliquat;
    private double tauxRemboursement; // en pourcentage (0-100)
}
