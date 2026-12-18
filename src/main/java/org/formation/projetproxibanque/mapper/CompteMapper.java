package org.formation.projetproxibanque.mapper;

import org.formation.projetproxibanque.dto.CompteDto;
import org.formation.projetproxibanque.entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CompteMapper {

    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "type", constant = "COURANT")
    @Mapping(target = "tauxRemuneration", ignore = true)
    CompteDto toDto(CompteCourant compte);

    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "type", constant = "EPARGNE")
    @Mapping(target = "decouvertAutorise", ignore = true)
    CompteDto toDto(CompteEpargne compte);

    default CompteDto toDto(Compte compte) {

        if (compte instanceof CompteCourant courant) {
            return toDto(courant);
        }

        if (compte instanceof CompteEpargne epargne) {
            return toDto(epargne);
        }

        throw new IllegalArgumentException(
                "Type de compte inconnu");
    }
}