package org.formation.projetproxibanque.dto;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.formation.projetproxibanque.entity.TypeClient;

@Getter
@Setter
@NoArgsConstructor
public class ClientCreateDto {

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotBlank(message = "L'adresse est obligatoire")
    private String adresse;

    @NotBlank(message = "Le code postal est obligatoire")
    @Pattern(regexp = "\\d{5}", message = "Le code postal doit contenir 5 chiffres")
    private String codePostal;

    @NotBlank(message = "La ville est obligatoire")
    private String ville;

    @NotBlank(message = "Le téléphone est obligatoire")
    @Pattern(regexp = "0[1-9]\\d{8}", message = "Le téléphone doit contenir 10 chiffres et commencer par 01 à 09")
    private String telephone;


    @NotNull(message = "Le type de client est obligatoire")
    private TypeClient typeClient;
}



