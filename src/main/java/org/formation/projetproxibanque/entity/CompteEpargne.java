package org.formation.projetproxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("EPARGNE")
@Getter
@Setter
@NoArgsConstructor
public class CompteEpargne extends Compte {

    private BigDecimal tauxRemuneration =
            new BigDecimal("0.03");
}