package org.formation.projetproxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "compte")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_compte")
@Getter
@Setter
@NoArgsConstructor
public abstract class Compte {

    @Id
    private String numero;

    @Column(nullable = false)
    private BigDecimal solde = BigDecimal.ZERO;

    @Column(nullable = false)
    private LocalDate dateOuverture = LocalDate.now();

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
}