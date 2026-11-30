package com.esprit.Dependency.tpDependencyInjection.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import com.esprit.Dependency.tpDependencyInjection.entities.ModePaiement;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO d'entrée (création / mise à jour) pour l'entité Paiement.
 * Porte les contraintes de validation (contrôle de saisie).
 */
public record PaiementRequestDTO(
        @NotNull(message = "Le montant est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le montant doit être strictement positif")
        BigDecimal montant,
        @NotNull(message = "La date de paiement est obligatoire")
        @PastOrPresent(message = "La date de paiement ne peut pas être dans le futur")
        LocalDate datePaiement,
        @NotNull(message = "Le mode de paiement est obligatoire (CARTE, ESPECES ou VIREMENT)")
        ModePaiement modePaiement,
        @Positive(message = "L'identifiant du contrat doit être positif")
        Long contratId
) {
}
