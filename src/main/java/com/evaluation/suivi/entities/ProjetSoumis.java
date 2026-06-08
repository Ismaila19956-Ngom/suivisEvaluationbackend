package com.evaluation.suivi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "projets_soumis")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjetSoumis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomComplet;
    private String telephone;
    private String email;
    private String region;
    private String titreProjet;
    private String secteur;
    private Double montantDemande;
    
    @Column(columnDefinition = "TEXT")
    private String description;

    private String statut; // "En cours" ou "Validé"

    private LocalDateTime dateSoumission;

    @PrePersist
    protected void onCreate() {
        this.dateSoumission = LocalDateTime.now();
        if (this.statut == null) {
            this.statut = "En cours";
        }
    }
}
