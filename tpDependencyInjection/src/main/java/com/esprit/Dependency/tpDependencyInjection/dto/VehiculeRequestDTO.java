package com.esprit.Dependency.tpDependencyInjection.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import com.esprit.Dependency.tpDependencyInjection.entities.CategorieVehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutVehicule;
import java.math.BigDecimal;

/**
 * DTO d'entrée (création / mise à jour) pour l'entité Vehicule.
 * Porte les contraintes de validation (contrôle de saisie).
 */
public record VehiculeRequestDTO(
        @NotBlank(message = "L'immatriculation est obligatoire")
        @Pattern(regexp = "\\d{1,3}-TN-\\d{1,4}", message = "Format d'immatriculation invalide (ex : 123-TN-4567)")
        String immatriculation,
        @NotBlank(message = "La marque est obligatoire")
        String marque,
        @NotBlank(message = "Le modèle est obligatoire")
        String modele,
        @NotNull(message = "La catégorie est obligatoire")
        CategorieVehicule categorie,
        @NotNull(message = "Le tarif journalier est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le tarif journalier doit être strictement positif")
        BigDecimal tarifJournalier,
        @NotNull(message = "Le statut est obligatoire")
        StatutVehicule statut,
        @Positive(message = "L'identifiant de l'agence doit être positif")
        Long agenceId
) {
}
