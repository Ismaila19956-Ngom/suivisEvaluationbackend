package com.evaluation.suivi.entities.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Periodicite {
    MENSUEL("Mensuel"),
    BIMESTRIEL("Bimestriel"),
    TRIMESTRIEL("Trimestriel");

    private final String value;

    Periodicite(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Periodicite fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (Periodicite p : Periodicite.values()) {
            if (p.value.equalsIgnoreCase(value) || p.name().equalsIgnoreCase(value)) {
                return p;
            }
        }
        return null;
    }
}
