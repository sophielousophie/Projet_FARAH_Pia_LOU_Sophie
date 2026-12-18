package org.formation.projetproxibanque.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.formation.projetproxibanque.dto.ClientCreateDto;
import org.formation.projetproxibanque.dto.ClientDto;
import org.formation.projetproxibanque.dto.ClientUpdateDto;
import org.formation.projetproxibanque.entity.Client;
import org.formation.projetproxibanque.mapper.ClientMapper;
import org.formation.projetproxibanque.repository.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public ClientDto creerClient(ClientCreateDto dto) {

        Client client = clientMapper.toEntity(dto);

        Client clientEnregistre = clientRepository.save(client);

        return clientMapper.toDto(clientEnregistre);
    }
    public List<ClientDto> getAllClients() {
        return clientRepository.findAll()
                .stream()
                .map(clientMapper::toDto)
                .toList();
    }

    public ClientDto getClientById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Client introuvable"
                ));

        return clientMapper.toDto(client);
    }

    public ClientDto modifierClient(Long id, ClientUpdateDto dto) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Client introuvable"
                ));
        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setAdresse(dto.getAdresse());
        client.setCodePostal(dto.getCodePostal());
        client.setVille(dto.getVille());
        client.setTelephone(dto.getTelephone());
        client.setTypeClient(dto.getTypeClient());

        Client clientModifie = clientRepository.save(client);

        return clientMapper.toDto(clientModifie);
    }
}