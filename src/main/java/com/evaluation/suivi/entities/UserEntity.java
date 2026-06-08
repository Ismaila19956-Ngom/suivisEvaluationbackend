package com.evaluation.suivi.entities;

import com.evaluation.suivi.entities.audits.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Table(name = "users")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usr_id")
    private Long id;

    @Column(name = "usr_login", unique = true, nullable = false)
    private String login;

    @Column(name = "usr_password", nullable = false)
    private String password;

    @Column(name = "usr_first_attempt")
    private boolean firstAttempt;

    @Column(name = "usr_status")
    private Boolean status;

    @Column(name = "usr_online")
    private Boolean online;

    @Column(name = "usr_last_connexion")
    private LocalDateTime lastConnexion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usr_linked_agent")
    private AgentEntity agent;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usr_linked_profile")
    private ProfileEntity profile;
}
