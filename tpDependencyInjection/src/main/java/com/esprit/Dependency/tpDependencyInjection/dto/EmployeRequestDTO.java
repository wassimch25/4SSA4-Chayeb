package com.esprit.Dependency.tpDependencyInjection.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import com.esprit.Dependency.tpDependencyInjection.entities.RoleEmploye;

/**
 * DTO d'entrée (création / mise à jour) pour l'entité Employe.
 * Porte les contraintes de validation (contrôle de saisie).
 */
public record EmployeRequestDTO(
        @NotBlank(message = "Le nom est obligatoire")
        @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères")
        String nom,
        @NotBlank(message = "Le prénom est obligatoire")
        @Size(max = 50, message = "Le prénom ne doit pas dépasser 50 caractères")
        String prenom,
        @NotNull(message = "Le rôle est obligatoire (AGENT ou MANAGER)")
        RoleEmploye role,
        @Positive(message = "L'identifiant de l'agence doit être positif")
        Long agenceId
) {
}
