package com.esprit.Dependency.tpDependencyInjection.dto;

import java.time.LocalDate;

/**
 * DTO de sortie pour l'entité Client : seules les données utiles sont exposées
 * (pas de graphe d'objets JPA ni de références cycliques).
 */
public record ClientResponseDTO(
        Long id,
        String nom,
        String prenom,
        String email,
        String telephone,
        LocalDate dateInscription
) {
}
