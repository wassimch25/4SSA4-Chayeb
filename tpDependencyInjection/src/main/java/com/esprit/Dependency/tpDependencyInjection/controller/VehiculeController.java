package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.services.IVehiculeService;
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
 * Endpoints REST de l'entité Vehicule : toutes les réponses sont des DTO.
 */
@RestController
@Tag(name = "Vehicule", description = "Gestion des vehicules (CRUD)")
@RequestMapping("/api/vehicules")
@Validated
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @Operation(summary = "Lister tous les vehicules")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des vehicules retournee")
    })
    @GetMapping
    public ResponseEntity<List<VehiculeResponseDTO>> getAll() {
        return ResponseEntity.ok(vehiculeService.findAll());
    }

    @Operation(summary = "Recuperer un(e) vehicule par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicule trouve(e)"),
            @ApiResponse(responseCode = "400", description = "Identifiant invalide"),
            @ApiResponse(responseCode = "404", description = "Vehicule introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<VehiculeResponseDTO> getById(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(vehiculeService.findById(id));
    }

    @Operation(summary = "Creer un(e) vehicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vehicule cree(e)"),
            @ApiResponse(responseCode = "400", description = "Donnees invalides (controle de saisie)"),
            @ApiResponse(responseCode = "404", description = "Relation introuvable")
    })
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.save(dto));
    }

    @Operation(summary = "Modifier un(e) vehicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicule modifie(e)"),
            @ApiResponse(responseCode = "400", description = "Donnees invalides"),
            @ApiResponse(responseCode = "404", description = "Vehicule introuvable")
    })
    @PutMapping("/{id}")
    public ResponseEntity<VehiculeResponseDTO> update(@PathVariable @Positive Long id,
                                                 @Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.ok(vehiculeService.update(id, dto));
    }

    @Operation(summary = "Supprimer un(e) vehicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Vehicule supprime(e)"),
            @ApiResponse(responseCode = "404", description = "Vehicule introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Compter les vehicules")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Nombre de vehicules")
    })
    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(vehiculeService.count());
    }
}
