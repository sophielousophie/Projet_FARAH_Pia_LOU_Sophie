package org.formation.projetproxibanque.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.projetproxibanque.dto.*;
import org.formation.projetproxibanque.service.CompteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
public class CompteController {

    private final CompteService compteService;

    @PostMapping("/courant")
    @ResponseStatus(HttpStatus.CREATED)
    public CompteDto creerCompteCourant(
            @Valid @RequestBody CompteCreateDto dto) {

        return compteService.creerCompteCourant(dto);
    }

    @PostMapping("/epargne")
    @ResponseStatus(HttpStatus.CREATED)
    public CompteDto creerCompteEpargne(
            @Valid @RequestBody CompteCreateDto dto) {

        return compteService.creerCompteEpargne(dto);
    }

    @GetMapping("/{numero}")
    public CompteDto consulterCompte(
            @PathVariable String numero) {

        return compteService.consulterCompte(numero);
    }
}