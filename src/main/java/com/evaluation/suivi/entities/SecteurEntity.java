package com.evaluation.suivi.entities;

import com.evaluation.suivi.entities.audits.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Table(name = "secteur")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecteurEntity extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sec_id")
    private Long id;

    @Column(name = "sec_nom", nullable = false)
    private String nom;

    @Column(name = "sec_description", length = 500)
    private String description;

    @Column(name = "sec_actif")
    private boolean actif;

    @Column(name = "sec_montant_pret")
    private double montantPret;
}
