package com.esprit.Dependency.tpDependencyInjection.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO d'entrée (création / mise à jour) pour l'entité Agence.
 * Porte les contraintes de validation (contrôle de saisie).
 */
public record AgenceRequestDTO(
        @NotBlank(message = "Le nom de l'agence est obligatoire")
        @Size(min = 2, max = 50, message = "Le nom doit contenir entre 2 et 50 caractères")
        String nom,
        @NotBlank(message = "La ville est obligatoire")
        String ville,
        @NotBlank(message = "L'adresse est obligatoire")
        @Size(max = 150, message = "L'adresse ne doit pas dépasser 150 caractères")
        String adresse,
        @NotBlank(message = "Le téléphone est obligatoire")
        @Pattern(regexp = "\\d{8}", message = "Le téléphone doit contenir exactement 8 chiffres")
        String telephone
) {
}
