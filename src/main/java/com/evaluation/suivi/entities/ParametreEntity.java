package com.evaluation.suivi.entities;

import com.evaluation.suivi.entities.audits.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Table(name = "parametre")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParametreEntity extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "par_id")
    private Long id;

    @Column(name = "par_type", nullable = false, length = 50)
    private String type; // ex: "DEPARTEMENT", "OBJET_VISITE"

    @Column(name = "par_code", nullable = false, length = 50)
    private String code; // ex: "FATICK"

    @Column(name = "par_libelle", nullable = false, length = 150)
    private String libelle; // ex: "Fatick"

    @Column(name = "par_actif")
    private boolean actif;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private ParametreEntity parent;
}
