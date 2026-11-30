package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationWithContratRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.services.IAffectationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

/**
 * Atelier 7 : exposition des services d'affectation (aucune logique métier ici).
 */
@RestController
@RequestMapping("/api/affectations")
@Validated
@Tag(name = "Affectations", description = "Atelier 7 - Spring Data JPA : affectations entre entités")
public class AffectationController {

    private final IAffectationService affectationService;

    public AffectationController(IAffectationService affectationService) {
        this.affectationService = affectationService;
    }

    @Operation(summary = "Affecter une réservation à un client (nom, prénom)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservation affectée"),
            @ApiResponse(responseCode = "404", description = "Réservation ou client introuvable")
    })
    @PutMapping("/reservations/{idReservation}/client")
    public ResponseEntity<ReservationResponseDTO> affecterReservationAClient(
            @PathVariable @Positive Long idReservation,
            @RequestParam @NotBlank String nom,
            @RequestParam @NotBlank String prenom) {
        return ResponseEntity.ok(affectationService.affecterReservationAClient(idReservation, nom, prenom));
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Equipement affecté"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    @PutMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public ResponseEntity<VehiculeResponseDTO> affecterVehiculeAEquipement(
            @PathVariable @Positive Long idVehicule,
            @PathVariable @Positive Long idEquipement) {
        return ResponseEntity.ok(affectationService.affecterVehiculeAEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "Affecter une maintenance (description) à un véhicule (immatriculation)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Maintenance affectée"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @PutMapping("/maintenances/vehicule")
    public ResponseEntity<VehiculeResponseDTO> affecterMaintenanceAvehicule(
            @RequestParam @NotBlank String description,
            @RequestParam @NotBlank String immatriculation) {
        return ResponseEntity.ok(affectationService.affecterMaintenanceAvehicule(description, immatriculation));
    }

    @Operation(summary = "Créer un contrat et l'affecter à la réservation de la période donnée")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat créé et affecté"),
            @ApiResponse(responseCode = "404", description = "Aucune réservation sans contrat pour cette période")
    })
    @PostMapping("/contrats")
    public ResponseEntity<ContratResponseDTO> affecterContratAReservation(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateSignature,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(affectationService.affecterContratAReservation(dateSignature, dateDebut, dateFin));
    }

    @Operation(summary = "Créer une réservation et son contrat associé")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Réservation et contrat créés"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Client ou véhicule introuvable")
    })
    @PostMapping("/reservations-contrat")
    public ResponseEntity<ReservationResponseDTO> creerReservationEtContratAssocie(
            @Valid @RequestBody ReservationWithContratRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(affectationService.creerReservationEtContratAssocie(requestDTO));
    }
}
