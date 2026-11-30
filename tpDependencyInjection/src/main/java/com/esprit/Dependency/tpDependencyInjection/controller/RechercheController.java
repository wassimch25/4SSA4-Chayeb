package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.dto.AgenceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ChiffreAffairesAgenceDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.TopClientDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.CategorieVehicule;
import com.esprit.Dependency.tpDependencyInjection.services.IRechercheService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Ateliers Keyword et JPQL : exposition des requêtes avancées.
 */
@RestController
@RequestMapping("/api/recherches")
@Validated
@Tag(name = "Recherches", description = "Ateliers Keyword et JPQL - requêtes avancées")
public class RechercheController {

    private final IRechercheService rechercheService;

    public RechercheController(IRechercheService rechercheService) {
        this.rechercheService = rechercheService;
    }

    // ===================== Keywords =====================

    @Operation(summary = "[Keyword] Contrats d'un client (nom, prénom)")
    @GetMapping("/contrats/client")
    public ResponseEntity<List<ContratResponseDTO>> contratsParClient(@RequestParam @NotBlank String nom,
                                                                      @RequestParam @NotBlank String prenom) {
        return ResponseEntity.ok(rechercheService.getContratsParClient(nom, prenom));
    }

    @Operation(summary = "[Keyword] Réservations d'un client pour un véhicule, date fin entre deux dates (tri décroissant)")
    @GetMapping("/reservations/client-vehicule")
    public ResponseEntity<List<ReservationResponseDTO>> reservationsClientVehicule(
            @RequestParam @Positive Long idClient,
            @RequestParam @Positive Long idVehicule,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateMin,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateMax) {
        return ResponseEntity.ok(rechercheService.getReservationsClientVehiculeEntreDates(
                idClient, idVehicule, dateMin, dateMax));
    }

    @Operation(summary = "[Keyword] Agences ayant un contrat dont le montant total dépasse un montant")
    @GetMapping("/agences/montant-superieur")
    public ResponseEntity<List<AgenceResponseDTO>> agencesMontantSuperieur(
            @RequestParam @PositiveOrZero BigDecimal montant) {
        return ResponseEntity.ok(rechercheService.getAgencesAvecContratSuperieurA(montant));
    }

    // ===================== JPQL =====================

    @Operation(summary = "[JPQL] Véhicules disponibles (ville, catégorie, période) sans réservation chevauchante")
    @GetMapping("/vehicules/disponibles")
    public ResponseEntity<List<VehiculeResponseDTO>> vehiculesDisponibles(
            @RequestParam @NotBlank String ville,
            @RequestParam CategorieVehicule categorie,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return ResponseEntity.ok(rechercheService.getVehiculesDisponibles(ville, categorie, dateDebut, dateFin));
    }

    @Operation(summary = "[JPQL] Chiffre d'affaires par agence")
    @GetMapping("/agences/chiffre-affaires")
    public ResponseEntity<List<ChiffreAffairesAgenceDTO>> chiffreAffairesParAgence() {
        return ResponseEntity.ok(rechercheService.getChiffreAffairesParAgence());
    }

    @Operation(summary = "[JPQL] Contrats arrivant à échéance sous N heures")
    @GetMapping("/contrats/echeance")
    public ResponseEntity<List<ContratResponseDTO>> contratsArrivantAEcheance(
            @RequestParam(defaultValue = "48") @PositiveOrZero long heures) {
        return ResponseEntity.ok(rechercheService.getContratsArrivantAEcheance(heures));
    }

    @Operation(summary = "[JPQL] Top 5 des clients par nombre de réservations")
    @GetMapping("/clients/top5")
    public ResponseEntity<List<TopClientDTO>> top5Clients() {
        return ResponseEntity.ok(rechercheService.getTop5Clients());
    }
}
