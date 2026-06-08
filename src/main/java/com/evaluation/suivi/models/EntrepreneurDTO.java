package com.evaluation.suivi.models;

import lombok.*;
import java.time.LocalDate;
import java.util.List;
import com.evaluation.suivi.entities.enums.Periodicite;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntrepreneurDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String departement;
    private String projet;
    private String domaineActivite;
    private String localisation;
    private String sexe;
    private LocalDate dateNaissance;
    private String telephone;
    private String cniPassport;
    private Double montantPret;
    private Integer statutPaiement;
    private Periodicite periodicite;
    private LocalDate dateEffetContrat;
    private LocalDate dateEcheanceContrat;
    private Incubation incubation;
    private List<VisiteDTO> visites;
    private List<RemboursementDTO> remboursements;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Incubation {
        private String mentorat;
        private String visiteEntreprise;
    }
}
