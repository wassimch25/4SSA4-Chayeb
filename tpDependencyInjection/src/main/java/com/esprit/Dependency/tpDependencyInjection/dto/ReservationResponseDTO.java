package com.esprit.Dependency.tpDependencyInjection.dto;

import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import java.time.LocalDate;

/**
 * DTO de sortie pour l'entité Reservation : seules les données utiles sont exposées
 * (pas de graphe d'objets JPA ni de références cycliques).
 */
public record ReservationResponseDTO(
        Long id,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        Long clientId,
        Long vehiculeId,
        Long contratId
) {
}
