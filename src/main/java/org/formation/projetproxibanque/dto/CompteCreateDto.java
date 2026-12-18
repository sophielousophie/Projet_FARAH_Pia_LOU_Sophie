package org.formation.projetproxibanque.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class CompteCreateDto {

    @NotNull
    @Positive
    private Long clientId;

    @NotNull
    @PositiveOrZero
    private BigDecimal soldeInitial;
}