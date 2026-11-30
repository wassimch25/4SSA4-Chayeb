package com.esprit.Dependency.tpDependencyInjection.dto;

/**
 * DTO de sortie pour l'entité Equipement : seules les données utiles sont exposées
 * (pas de graphe d'objets JPA ni de références cycliques).
 */
public record EquipementResponseDTO(
        Long id,
        String libelle
) {
}
