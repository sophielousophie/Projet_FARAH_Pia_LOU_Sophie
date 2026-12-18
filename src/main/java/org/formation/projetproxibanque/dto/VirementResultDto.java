package org.formation.projetproxibanque.dto;

import lombok.Getter;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class VirementResultDto {

    private String compteSource;
    private String compteDestination;
    private BigDecimal montant;
    private BigDecimal nouveauSoldeSource;
    private BigDecimal nouveauSoldeDestination;
}