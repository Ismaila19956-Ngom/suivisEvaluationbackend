package com.evaluation.suivi.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecteurDTO {
    private Long id;
    private String nom;
    private String description;
    private boolean actif;
    private Double montantPret;
}
