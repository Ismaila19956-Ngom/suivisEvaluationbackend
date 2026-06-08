package com.evaluation.suivi.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Table(name = "audit")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "aud_id")
    private Long id;

    @Column(name = "aud_date", nullable = false)
    private LocalDateTime dateAction;

    @Column(name = "aud_username", length = 100)
    private String username;

    @Column(name = "aud_action", length = 50, nullable = false)
    private String action; // CONNEXION, CREATION, MODIFICATION, SUPPRESSION, EXPORT

    @Column(name = "aud_module", length = 100, nullable = false)
    private String module;

    @Column(name = "aud_details", columnDefinition = "TEXT")
    private String details;

    @Column(name = "aud_ip", length = 50)
    private String ipAddress;
}
