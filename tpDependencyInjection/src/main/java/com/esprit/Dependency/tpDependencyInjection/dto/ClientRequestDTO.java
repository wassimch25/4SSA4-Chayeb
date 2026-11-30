package com.esprit.Dependency.tpDependencyInjection.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * DTO d'entrée (création / mise à jour) pour l'entité Client.
 * Porte les contraintes de validation (contrôle de saisie).
 */
public record ClientRequestDTO(
        @NotBlank(message = "Le nom est obligatoire")
        String nom,
        @NotBlank(message = "Le prénom est obligatoire")
        String prenom,
        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Format d'email invalide")
        String email,
        @NotBlank(message = "Le téléphone est obligatoire")
        @Pattern(regexp = "\\d{8}", message = "Le téléphone doit contenir exactement 8 chiffres")
        String telephone,
        @NotBlank(message = "Le numéro de permis est obligatoire")
        @Size(min = 5, max = 20, message = "Le numéro de permis doit contenir entre 5 et 20 caractères")
        String numPermis,
        @PastOrPresent(message = "La date d'inscription ne peut pas être dans le futur")
        LocalDate dateInscription
) {
}
