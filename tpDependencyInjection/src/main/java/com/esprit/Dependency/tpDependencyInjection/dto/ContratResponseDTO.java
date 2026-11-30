package com.esprit.Dependency.tpDependencyInjection.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO de sortie pour l'entité Contrat : seules les données utiles sont exposées
 * (pas de graphe d'objets JPA ni de références cycliques).
 */
public record ContratResponseDTO(
        Long id,
        LocalDate dateSignature,
        BigDecimal montantTotal,
        boolean valide,
        Long reservationId
) {
}
