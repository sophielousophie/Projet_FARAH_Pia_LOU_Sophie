package org.formation.projetproxibanque.service;

import lombok.RequiredArgsConstructor;
import org.formation.projetproxibanque.dto.*;
import org.formation.projetproxibanque.entity.*;
import org.formation.projetproxibanque.mapper.CompteMapper;
import org.formation.projetproxibanque.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CompteService {

    private final CompteRepository compteRepository;
    private final ClientRepository clientRepository;
    private final CompteMapper compteMapper;

    public CompteDto creerCompteCourant(CompteCreateDto dto) {

        Client client = trouverClient(dto.getClientId());

        verifierTypeCompte(client.getId(), CompteCourant.class);

        CompteCourant compte = new CompteCourant();

        compte.setNumero(UUID.randomUUID().toString());
        compte.setClient(client);
        compte.setSolde(dto.getSoldeInitial());

        return compteMapper.toDto(
                compteRepository.save(compte));
    }

    public CompteDto creerCompteEpargne(CompteCreateDto dto) {

        Client client = trouverClient(dto.getClientId());

        verifierTypeCompte(client.getId(), CompteEpargne.class);

        CompteEpargne compte = new CompteEpargne();

        compte.setNumero(UUID.randomUUID().toString());
        compte.setClient(client);
        compte.setSolde(dto.getSoldeInitial());

        return compteMapper.toDto(
                compteRepository.save(compte));
    }

    public CompteDto consulterCompte(String numero) {

        Compte compte = compteRepository.findById(numero)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Compte introuvable"));

        return compteMapper.toDto(compte);
    }

    private Client trouverClient(Long id) {

        return clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Client introuvable"));
    }

    private void verifierTypeCompte(
            Long clientId,
            Class<? extends Compte> type) {

        boolean existe = compteRepository
                .findByClientId(clientId)
                .stream()
                .anyMatch(type::isInstance);

        if (existe) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Le client possède déjà ce type de compte");
        }
    }


    public List<CompteDto> getComptesByClientId(Long clientId) {

        trouverClient(clientId);

        return compteRepository.findByClientId(clientId)
                .stream()
                .map(compteMapper::toDto)
                .toList();
    }
}