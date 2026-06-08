package com.evaluation.suivi.security;

import lombok.Getter;

public enum SecurityPermissions {
    ALL_ACCESS("Toutes les permissions"),
    READ_USER("Consulter utilisateur"),
    READ_PROFILE("Consulter profil"),
    READ_AGENT("Consulter agent"),
    READ_PROJECT("Consulter projet"),
    READ_INDICATOR("Consulter indicateur"),
    READ_ENTREPRENEUR("Consulter entrepreneur"),
    CREATE_ENTREPRENEUR("Créer entrepreneur"),
    UPDATE_ENTREPRENEUR("Modifier entrepreneur"),
    DELETE_ENTREPRENEUR("Supprimer entrepreneur");

    @Getter
    private final String description;

    SecurityPermissions(String description) {
        this.description = description;
    }
}
