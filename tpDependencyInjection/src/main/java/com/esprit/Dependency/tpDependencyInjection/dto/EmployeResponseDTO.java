package com.esprit.Dependency.tpDependencyInjection.dto;

import com.esprit.Dependency.tpDependencyInjection.entities.RoleEmploye;

/**
 * DTO de sortie pour l'entité Employe : seules les données utiles sont exposées
 * (pas de graphe d'objets JPA ni de références cycliques).
 */
public record EmployeResponseDTO(
        Long id,
        String nom,
        String prenom,
        RoleEmploye role,
        Long agenceId,
        String agenceNom
) {
}
