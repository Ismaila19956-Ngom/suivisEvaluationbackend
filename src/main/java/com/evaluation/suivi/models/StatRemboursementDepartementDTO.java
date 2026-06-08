package com.evaluation.suivi.models;

import lombok.Data;

@Data
public class StatRemboursementDepartementDTO {
    private String departement;
    private double montantAttendu; // Sera toujours 11000000
    private double totalVerse;
    private double reliquat;
    private double tauxRemboursement; // en pourcentage (0-100)
}
