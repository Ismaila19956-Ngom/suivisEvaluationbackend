package com.evaluation.suivi.entities.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum EtatIncubation {
    OUI("Oui"),
    NON("Non"),
    A_VENIR("À venir");

    private final String value;

    EtatIncubation(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static EtatIncubation fromValue(String value) {
        for (EtatIncubation status : EtatIncubation.values()) {
            if (status.value.equalsIgnoreCase(value) || status.name().equalsIgnoreCase(value)) {
                return status;
            }
        }
        return A_VENIR;
    }
}
