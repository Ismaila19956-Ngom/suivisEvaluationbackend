package com.evaluation.suivi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages_contact")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageContact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String prenom;
    private String nom;
    private String telephone;
    private String email;
    private String objet;
    
    @Column(columnDefinition = "TEXT")
    private String message;

    private String statut; // "En cours" ou "Validé"
    
    private boolean lu;

    private LocalDateTime dateEnvoi;

    @PrePersist
    protected void onCreate() {
        this.dateEnvoi = LocalDateTime.now();
        if (this.statut == null) {
            this.statut = "En cours";
        }
        this.lu = false;
    }
}
