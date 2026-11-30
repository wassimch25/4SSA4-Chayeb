package com.esprit.Dependency.tpDependencyInjection.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO d'entrée (création / mise à jour) pour l'entité Contrat.
 * Porte les contraintes de validation (contrôle de saisie).
 */
public record ContratRequestDTO(
        @NotNull(message = "La date de signature est obligatoire")
        @PastOrPresent(message = "La date de signature ne peut pas être dans le futur")
        LocalDate dateSignature,
        @NotNull(message = "Le montant total est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le montant total doit être strictement positif")
        BigDecimal montantTotal,
        boolean valide,
        @Positive(message = "L'identifiant de la réservation doit être positif")
        Long reservationId
) {
}
