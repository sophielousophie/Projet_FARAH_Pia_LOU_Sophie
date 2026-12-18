package org.formation.projetproxibanque.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class CompteDto {

    private String numero;
    private BigDecimal solde;
    private LocalDate dateOuverture;
    private Long clientId;
    private String type;
    private BigDecimal decouvertAutorise;
    private BigDecimal tauxRemuneration;
}