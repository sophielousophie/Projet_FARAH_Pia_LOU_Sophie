package org.formation.projetproxibanque.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.formation.projetproxibanque.dto.ClientCreateDto;
import org.formation.projetproxibanque.dto.ClientDto;
import org.formation.projetproxibanque.entity.Client;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "id", ignore = true)
    Client toEntity(ClientCreateDto dto);

    ClientDto toDto(Client client);
}