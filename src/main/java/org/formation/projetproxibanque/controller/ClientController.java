package org.formation.projetproxibanque.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.projetproxibanque.dto.ClientCreateDto;
import org.formation.projetproxibanque.dto.ClientDto;
import org.formation.projetproxibanque.dto.CompteDto;
import org.formation.projetproxibanque.service.ClientService;
import org.formation.projetproxibanque.service.CompteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.formation.projetproxibanque.dto.ClientUpdateDto;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;
    private final CompteService compteService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDto creerClient(@Valid @RequestBody ClientCreateDto dto) {
        return clientService.creerClient(dto);
    }
    @GetMapping
    public List<ClientDto> getAllClients() {
        return clientService.getAllClients();
    }

    @GetMapping("/{id}")
    public ClientDto getClientById(@PathVariable Long id) {
        return clientService.getClientById(id);
    }

    @PutMapping("/{id}")
    public ClientDto modifierClient(
            @PathVariable Long id,
            @Valid @RequestBody ClientUpdateDto dto
    ) {
        return clientService.modifierClient(id, dto);
    }

    @GetMapping("/{id}/comptes")
    public List<CompteDto> getComptesByClientId(
            @PathVariable Long id) {

        return compteService.getComptesByClientId(id);
    }
}