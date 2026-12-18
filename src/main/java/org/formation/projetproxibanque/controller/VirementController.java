package org.formation.projetproxibanque.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.projetproxibanque.dto.VirementDto;
import org.formation.projetproxibanque.dto.VirementResultDto;
import org.formation.projetproxibanque.service.VirementService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/virements")
@RequiredArgsConstructor
public class VirementController {

    private final VirementService virementService;

    @PostMapping("/verifier")
    public Map<String, Object> verifierVirement(
            @Valid @RequestBody VirementDto dto) {

        virementService.verifierVirement(dto);

        return Map.of(
                "valide", true,
                "message", "Le virement est autorisé"
        );
    }

    @PostMapping
    public VirementResultDto effectuerVirement(
            @Valid @RequestBody VirementDto dto) {

        return virementService.effectuerVirement(dto);
    }
}