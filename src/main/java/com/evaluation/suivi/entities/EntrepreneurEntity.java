package com.evaluation.suivi.entities;

import com.evaluation.suivi.entities.enums.EtatIncubation;
import com.evaluation.suivi.entities.enums.Periodicite;
import com.evaluation.suivi.entities.audits.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Table(name = "entrepreneur")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntrepreneurEntity extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ent_id")
    private Long id;

    @Column(name = "ent_nom", nullable = false, length = 100)
    private String nom;

    @Column(name = "ent_prenom", nullable = false, length = 100)
    private String prenom;

    @Column(name = "ent_departement", length = 100)
    private String departement;

    @Column(name = "ent_projet", length = 255)
    private String projet;

    @Column(name = "ent_domaine_activite", length = 100)
    private String domaineActivite;

    @Column(name = "ent_localisation", length = 255)
    private String localisation;

    @Column(name = "ent_sexe", length = 10)
    private String sexe;

    @Column(name = "ent_date_naissance")
    private LocalDate dateNaissance;

    @Column(name = "ent_telephone", length = 30)
    private String telephone;

    @Column(name = "ent_cni_passport", length = 50)
    private String cniPassport;

    @Column(name = "ent_montant_pret")
    private double montantPret;

    @Column(name = "ent_statut_paiement")
    private int statutPaiement; // percentage (0-100)

    @Enumerated(EnumType.STRING)
    @Column(name = "ent_incubation_mentorat")
    private EtatIncubation incubationMentorat;

    @Enumerated(EnumType.STRING)
    @Column(name = "ent_incubation_visite")
    private EtatIncubation incubationVisite;

    @Enumerated(EnumType.STRING)
    @Column(name = "ent_periodicite")
    private Periodicite periodicite;

    @Column(name = "ent_date_effet_contrat")
    private LocalDate dateEffetContrat;

    @Column(name = "ent_date_echeance_contrat")
    private LocalDate dateEcheanceContrat;

    @OneToMany(mappedBy = "entrepreneur", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<VisiteEntity> visites = new ArrayList<>();

    @OneToMany(mappedBy = "entrepreneur", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<RemboursementEntity> remboursements = new ArrayList<>();
}
