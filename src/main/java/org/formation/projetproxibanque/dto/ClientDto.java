package org.formation.projetproxibanque.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import org.formation.projetproxibanque.entity.TypeClient;

@Getter
@Setter
@NoArgsConstructor
public class ClientDto {

    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;
    private TypeClient typeClient;
}