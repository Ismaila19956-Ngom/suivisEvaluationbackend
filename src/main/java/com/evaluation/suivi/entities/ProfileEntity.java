package com.evaluation.suivi.entities;

import com.evaluation.suivi.entities.enums.Portee;
import com.evaluation.suivi.entities.audits.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Collection;

@Table(name = "profile")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ProfileEntity extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prf_id")
    private Long id;

    @Column(name = "prf_code", unique = true, nullable = false)
    private String code;

    @Column(name = "prf_libelle")
    private String libelle;

    @Column(name = "prf_portee")
    @Enumerated(EnumType.STRING)
    private Portee portee;

    @ElementCollection(targetClass = String.class, fetch = FetchType.EAGER)
    @CollectionTable(name = "profile_permission", joinColumns = @JoinColumn(name = "prf_id"))
    @Column(name = "permission", nullable = false)
    private Collection<String> permissions;
}
