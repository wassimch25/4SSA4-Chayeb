package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.dto.ClientRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ClientResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.services.IClientService;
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
 * Endpoints REST de l'entité Client : toutes les réponses sont des DTO.
 */
@RestController
@Tag(name = "Client", description = "Gestion des clients (CRUD)")
@RequestMapping("/api/clients")
@Validated
public class ClientController {

    private final IClientService clientService;

    public ClientController(IClientService clientService) {
        this.clientService = clientService;
    }

    @Operation(summary = "Lister tous les clients")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des clients retournee")
    })
    @GetMapping
    public ResponseEntity<List<ClientResponseDTO>> getAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @Operation(summary = "Recuperer un(e) client par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client trouve(e)"),
            @ApiResponse(responseCode = "400", description = "Identifiant invalide"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDTO> getById(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @Operation(summary = "Creer un(e) client")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Client cree(e)"),
            @ApiResponse(responseCode = "400", description = "Donnees invalides (controle de saisie)"),
            @ApiResponse(responseCode = "404", description = "Relation introuvable")
    })
    @PostMapping
    public ResponseEntity<ClientResponseDTO> create(@Valid @RequestBody ClientRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.save(dto));
    }

    @Operation(summary = "Modifier un(e) client")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client modifie(e)"),
            @ApiResponse(responseCode = "400", description = "Donnees invalides"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ClientResponseDTO> update(@PathVariable @Positive Long id,
                                                 @Valid @RequestBody ClientRequestDTO dto) {
        return ResponseEntity.ok(clientService.update(id, dto));
    }

    @Operation(summary = "Supprimer un(e) client")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Client supprime(e)"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        clientService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Compter les clients")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Nombre de clients")
    })
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(clientService.count());
    }
}
