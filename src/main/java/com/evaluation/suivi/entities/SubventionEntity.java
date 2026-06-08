package com.evaluation.suivi.entities;

import com.evaluation.suivi.entities.audits.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Set;

@Table(name = "subvention")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubventionEntity extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sub_id")
    private Long id;

    @Column(name = "sub_annee", nullable = false, unique = true)
    private int annee;

    @Column(name = "sub_budget_global")
    private double budgetGlobal;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "subvention_secteur",
        joinColumns = @JoinColumn(name = "sub_id"),
        inverseJoinColumns = @JoinColumn(name = "sec_id")
    )
    private Set<SecteurEntity> secteursEligibles;

    @Column(name = "sub_statut", length = 20)
    private String statut; // 'Ouvert' or 'Fermé'
}
