package org.formation.projetproxibanque.service;

import lombok.RequiredArgsConstructor;
import org.formation.projetproxibanque.dto.VirementDto;
import org.formation.projetproxibanque.dto.VirementResultDto;
import org.formation.projetproxibanque.entity.Compte;
import org.formation.projetproxibanque.entity.CompteCourant;
import org.formation.projetproxibanque.repository.CompteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class VirementService {

    private final CompteRepository compteRepository;

    @Transactional(readOnly = true)
    public void verifierVirement(VirementDto dto) {

        verifierNumeros(dto);

        Compte source = trouverCompte(dto.getCompteSource());
        Compte destination = trouverCompte(dto.getCompteDestination());

        verifierSolde(source, dto.getMontant());
    }

    @Transactional
    public VirementResultDto effectuerVirement(VirementDto dto) {

        verifierNumeros(dto);

        String numeroSource = dto.getCompteSource();
        String numeroDestination = dto.getCompteDestination();

        // Verrouiller les comptes dans un ordre stable
        boolean sourceEnPremier =
                numeroSource.compareTo(numeroDestination) < 0;

        Compte premier = trouverCompteAvecVerrou(
                sourceEnPremier ? numeroSource : numeroDestination);

        Compte second = trouverCompteAvecVerrou(
                sourceEnPremier ? numeroDestination : numeroSource);

        Compte source = sourceEnPremier ? premier : second;
        Compte destination = sourceEnPremier ? second : premier;

        BigDecimal montant = dto.getMontant();

        verifierSolde(source, montant);

        // Débiter le compte source
        source.setSolde(source.getSolde().subtract(montant));

        // Créditer le compte destinataire
        destination.setSolde(destination.getSolde().add(montant));

        compteRepository.save(source);
        compteRepository.save(destination);

        return new VirementResultDto(
                source.getNumero(),
                destination.getNumero(),
                montant,
                source.getSolde(),
                destination.getSolde()
        );
    }

    private void verifierNumeros(VirementDto dto) {

        if (dto.getCompteSource().equals(dto.getCompteDestination())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Les deux comptes doivent être différents");
        }

        if (dto.getMontant() == null ||
                dto.getMontant().compareTo(BigDecimal.ZERO) <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Le montant doit être positif");
        }
    }

    private void verifierSolde(Compte source, BigDecimal montant) {

        BigDecimal montantDisponible = source.getSolde();

        if (source instanceof CompteCourant courant) {
            montantDisponible = montantDisponible.add(
                    courant.getDecouvertAutorise());
        }

        if (montantDisponible.compareTo(montant) < 0) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Solde insuffisant pour effectuer le virement");
        }
    }

    private Compte trouverCompte(String numero) {

        return compteRepository.findById(numero)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Compte introuvable : " + numero));
    }

    private Compte trouverCompteAvecVerrou(String numero) {

        return compteRepository.findByNumero(numero)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Compte introuvable : " + numero));
    }
}