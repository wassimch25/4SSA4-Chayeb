package com.esprit.Dependency.tpDependencyInjection.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import java.time.LocalDate;

/**
 * DTO d'entrée (création / mise à jour) pour l'entité Reservation.
 * Porte les contraintes de validation (contrôle de saisie).
 */
public record ReservationRequestDTO(
        @NotNull(message = "La date de début est obligatoire")
        @FutureOrPresent(message = "La date de début ne peut pas être dans le passé")
        LocalDate dateDebut,
        @NotNull(message = "La date de fin est obligatoire")
        LocalDate dateFin,
        @NotNull(message = "Le statut est obligatoire")
        StatutReservation statut,
        @Positive(message = "L'identifiant du client doit être positif")
        Long clientId,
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
