package com.esprit.Dependency.tpDependencyInjection.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * DTO d'entrée (création / mise à jour) pour l'entité Maintenance.
 * Porte les contraintes de validation (contrôle de saisie).
 */
public record MaintenanceRequestDTO(
        @NotNull(message = "La date de début est obligatoire")
        LocalDate dateDebut,
        @NotNull(message = "La date de fin est obligatoire")
        LocalDate dateFin,
        @NotBlank(message = "La description est obligatoire")
        @Size(max = 255, message = "La description ne doit pas dépasser 255 caractères")
        String description,
        @Positive(message = "L'identifiant du véhicule doit être positif")
        Long vehiculeId
) {

    /**
     * Contrôle de saisie inter-champs : la date de fin doit être postérieure
     * ou égale à la date de début.
     */
    @AssertTrue(message = "La date de fin doit être postérieure ou égale à la date de début")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
