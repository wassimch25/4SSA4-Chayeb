package com.esprit.Dependency.tpDependencyInjection.dto;

import java.time.LocalDate;

/**
 * DTO de sortie pour l'entité Maintenance : seules les données utiles sont exposées
 * (pas de graphe d'objets JPA ni de références cycliques).
 */
public record MaintenanceResponseDTO(
        Long id,
        LocalDate dateDebut,
        LocalDate dateFin,
        String description,
        Long vehiculeId
) {
}
