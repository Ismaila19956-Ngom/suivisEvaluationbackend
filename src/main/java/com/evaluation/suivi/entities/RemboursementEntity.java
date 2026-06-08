package com.evaluation.suivi.entities;

import com.evaluation.suivi.entities.audits.Auditable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@Table(name = "remboursement")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RemboursementEntity extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rem_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rem_entrepreneur_id", nullable = false)
    @JsonIgnore
    private EntrepreneurEntity entrepreneur;

    @Column(name = "rem_reference", length = 50)
    private String reference;

    @Column(name = "rem_date")
    private LocalDate date;

    @Column(name = "rem_echeance")
    private LocalDate echeance;

    @Column(name = "rem_montant")
    private double montant;
}
