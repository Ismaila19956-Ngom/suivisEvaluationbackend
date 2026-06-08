package com.evaluation.suivi.entities;

import com.evaluation.suivi.entities.audits.Auditable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@Table(name = "visite")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisiteEntity extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vis_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vis_entrepreneur_id", nullable = false)
    @JsonIgnore
    private EntrepreneurEntity entrepreneur;

    @Column(name = "vis_date")
    private LocalDate date;

    @Column(name = "vis_animateur", length = 100)
    private String animateur;

    @Column(name = "vis_lieu", length = 100)
    private String lieu;

    @Column(name = "vis_objet", length = 100)
    private String objet;

    @Column(name = "vis_objet_autre", length = 255)
    private String objetAutre;

    @Column(name = "vis_activites_prevues", length = 1000)
    private String activitesPrevues;

    @Column(name = "vis_activites_realisees", length = 1000)
    private String activitesRealisees;

    @Column(name = "vis_niveau_avancement")
    private int niveauAvancement;

    @Column(name = "vis_constats_techniques", length = 1000)
    private String constatsTechniques;

    @Column(name = "vis_montant_total")
    private double montantTotal;

    @Column(name = "vis_montant_utilise")
    private double montantUtilise;

    @Column(name = "vis_utilisation_conforme", length = 10)
    private String utilisationConforme; // 'Oui' or 'Non'

    @Column(name = "vis_pieces_justificatives", length = 10)
    private String piecesJustificatives; // 'Oui' or 'Non'

    @Column(name = "vis_situation_remboursement", length = 50)
    private String situationRemboursement;

    @Column(name = "vis_diff_techniques")
    private boolean difficultesTechniques;

    @Column(name = "vis_diff_financieres")
    private boolean difficultesFinancieres;

    @Column(name = "vis_diff_organisationnelles")
    private boolean difficultesOrganisationnelles;

    @Column(name = "vis_diff_autres")
    private boolean difficultesAutres;

    @Column(name = "vis_desc_difficultes", length = 1000)
    private String descriptionDifficultes;

    @Column(name = "vis_mesures_correctives", length = 1000)
    private String mesuresCorrectives;

    @Column(name = "vis_recommandations", length = 1000)
    private String recommandations;

    @Column(name = "vis_appreciation_generale", length = 100)
    private String appreciationGenerale;

    @Column(name = "vis_observations", length = 1000)
    private String observations;

    @Column(name = "vis_engagement_beneficiaire", length = 1000)
    private String engagementBeneficiaire;
}
