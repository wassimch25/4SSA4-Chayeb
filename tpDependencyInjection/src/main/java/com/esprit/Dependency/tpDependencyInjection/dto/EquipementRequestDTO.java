package com.esprit.Dependency.tpDependencyInjection.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO d'entrée (création / mise à jour) pour l'entité Equipement.
 * Porte les contraintes de validation (contrôle de saisie).
 */
public record EquipementRequestDTO(
        @NotBlank(message = "Le libellé est obligatoire")
        @Size(min = 2, max = 100, message = "Le libellé doit contenir entre 2 et 100 caractères")
        String libelle
) {
}
