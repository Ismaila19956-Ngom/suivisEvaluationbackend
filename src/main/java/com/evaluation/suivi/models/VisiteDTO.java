package com.evaluation.suivi.models;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisiteDTO {
    private Long id;
    private LocalDate date;
    private String animateur;
    private String lieu;
    private String objet;
    private String objetAutre;
    private String activitesPrevues;
    private String activitesRealisees;
    private int niveauAvancement;
    private String constatsTechniques;
    private double montantTotal;
    private double montantUtilise;
    private String utilisationConforme;
    private String piecesJustificatives;
    private String situationRemboursement;
    private boolean difficultesTechniques;
    private boolean difficultesFinancieres;
    private boolean difficultesOrganisationnelles;
    private boolean difficultesAutres;
    private String descriptionDifficultes;
    private String mesuresCorrectives;
    private String recommandations;
    private String appreciationGenerale;
    private String observations;
    private String engagementBeneficiaire;
}
