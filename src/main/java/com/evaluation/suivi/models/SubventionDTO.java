package com.evaluation.suivi.models;

import lombok.*;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubventionDTO {
    private Long id;
    private int annee;
    private double budgetGlobal;
    private Set<Long> secteursEligibles;
    private String statut;
}
