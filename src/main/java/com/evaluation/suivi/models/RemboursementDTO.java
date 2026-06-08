package com.evaluation.suivi.models;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RemboursementDTO {
    private Long id;
    private String reference;
    private LocalDate date;
    private LocalDate echeance;
    private double montant;
}
