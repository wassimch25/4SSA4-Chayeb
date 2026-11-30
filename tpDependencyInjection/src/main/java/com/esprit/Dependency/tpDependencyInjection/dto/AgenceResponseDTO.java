package com.esprit.Dependency.tpDependencyInjection.dto;

/**
 * DTO de sortie pour l'entité Agence : seules les données utiles sont exposées
 * (pas de graphe d'objets JPA ni de références cycliques).
 */
public record AgenceResponseDTO(
        Long id,
        String nom,
        String ville,
        String adresse,
        String telephone
) {
}
