package com.evaluation.suivi.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParametreDTO {
    private Long id;
    private String type;
    private String code;
    private String libelle;
    private boolean actif;
    private Long parentId;
}
