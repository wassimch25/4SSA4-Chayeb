package com.esprit.Dependency.tpDependencyInjection.dto;

import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Atelier 7 : DTO d'entrée pour créer une réservation et son contrat associé en une seule opération.
 * Si montantTotal est absent, il est calculé (tarif journalier x nombre de jours).
 */
public record ReservationWithContratRequestDTO(
        @NotNull(message = "La date de début est obligatoire")
        LocalDate dateDebut,
        @NotNull(message = "La date de fin est obligatoire")
        LocalDate dateFin,
        @NotNull(message = "Le statut est obligatoire")
        StatutReservation statut,
        @NotNull(message = "L'identifiant du client est obligatoire")
        @Positive(message = "L'identifiant du client doit être positif")
        Long clientId,
        @NotNull(message = "L'identifiant du véhicule est obligatoire")
        @Positive(message = "L'identifiant du véhicule doit être positif")
        Long vehiculeId,
        @NotNull(message = "La date de signature est obligatoire")
        @PastOrPresent(message = "La date de signature ne peut pas être dans le futur")
        LocalDate dateSignature,
        @DecimalMin(value = "0.0", inclusive = false, message = "Le montant total doit être strictement positif")
        BigDecimal montantTotal,
        boolean valide
) {

    @AssertTrue(message = "La date de fin doit être postérieure ou égale à la date de début")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
