package org.formation.projetproxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("COURANT")
@Getter
@Setter
@NoArgsConstructor
public class CompteCourant extends Compte {

    private BigDecimal decouvertAutorise =
            new BigDecimal("1000");
}