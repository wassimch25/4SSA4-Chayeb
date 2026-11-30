package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.dto.AgenceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.AgenceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.services.IAgenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoints REST de l'entité Agence : toutes les réponses sont des DTO.
 */
@RestController
@Tag(name = "Agence", description = "Gestion des agences (CRUD)")
@RequestMapping("/api/agences")
@Validated
public class AgenceController {

    private final IAgenceService agenceService;

    public AgenceController(IAgenceService agenceService) {
        this.agenceService = agenceService;
    }

    @Operation(summary = "Lister tous les agences")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des agences retournee")
    })
    @GetMapping
    public ResponseEntity<List<AgenceResponseDTO>> getAll() {
        return ResponseEntity.ok(agenceService.findAll());
    }

    @Operation(summary = "Recuperer un(e) agence par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence trouve(e)"),
            @ApiResponse(responseCode = "400", description = "Identifiant invalide"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AgenceResponseDTO> getById(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(agenceService.findById(id));
    }

    @Operation(summary = "Creer un(e) agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Agence cree(e)"),
            @ApiResponse(responseCode = "400", description = "Donnees invalides (controle de saisie)"),
            @ApiResponse(responseCode = "404", description = "Relation introuvable")
    })
    @PostMapping
    public ResponseEntity<AgenceResponseDTO> create(@Valid @RequestBody AgenceRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agenceService.save(dto));
    }

    @Operation(summary = "Modifier un(e) agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence modifie(e)"),
            @ApiResponse(responseCode = "400", description = "Donnees invalides"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @PutMapping("/{id}")
    public ResponseEntity<AgenceResponseDTO> update(@PathVariable @Positive Long id,
                                                 @Valid @RequestBody AgenceRequestDTO dto) {
        return ResponseEntity.ok(agenceService.update(id, dto));
    }

    @Operation(summary = "Supprimer un(e) agence")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Agence supprime(e)"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        agenceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Compter les agences")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Nombre de agences")
    })
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(agenceService.count());
    }
}
