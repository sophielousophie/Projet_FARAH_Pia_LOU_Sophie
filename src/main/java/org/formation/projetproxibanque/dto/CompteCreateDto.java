package org.formation.projetproxibanque.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotNull;
import org.formation.projetproxibanque.entity.TypeClient;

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