package com.evaluation.suivi.entities;

import com.evaluation.suivi.entities.enums.Sexe;
import com.evaluation.suivi.entities.audits.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

@Table(name = "agent")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentEntity extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "agt_id")
    private Long id;

    @Column(name = "agt_matricule", length = 100, unique = true)
    private String matricule;

    @Column(name = "agt_nom", length = 50)
    private String nom;

    @Column(name = "agt_prenom", length = 100)
    private String prenom;

    @Column(name = "agt_date_de_naissance")
    @Temporal(TemporalType.DATE)
    private Date dateNaissance;

    @Enumerated(EnumType.STRING)
    @Column(name = "agt_sexe")
    private Sexe sexe;

    @Column(name = "agt_email", length = 100, unique = true)
    private String email;

    @Column(name = "agt_telephone", length = 20, unique = true)
    private String telephone;

    @Column(name="agt_photo", length = 255)
    private String photoProfil;
}
