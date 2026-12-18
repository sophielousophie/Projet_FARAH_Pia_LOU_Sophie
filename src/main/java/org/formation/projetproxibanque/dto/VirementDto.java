package org.formation.projetproxibanque.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class VirementDto {

    @NotBlank(message = "Le compte source est obligatoire")
    private String compteSource;

    @NotBlank(message = "Le compte destinataire est obligatoire")
    private String compteDestination;

    @NotNull(message = "Le montant est obligatoire")
    @Positive(message = "Le montant doit être positif")
    @Digits(integer = 17, fraction = 2)
    private BigDecimal montant;
}