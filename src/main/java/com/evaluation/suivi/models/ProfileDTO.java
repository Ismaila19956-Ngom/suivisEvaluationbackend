package com.evaluation.suivi.models;

import lombok.*;
import java.util.Collection;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileDTO {
    private Long id;
    private String code;
    private String libelle;
    private String portee;
    private Collection<String> permissions;
}
