package com.esprit.Dependency.tpDependencyInjection.dto;

import com.esprit.Dependency.tpDependencyInjection.entities.ModePaiement;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO de sortie pour l'entité Paiement : seules les données utiles sont exposées
 * (pas de graphe d'objets JPA ni de références cycliques).
 */
public record PaiementResponseDTO(
        Long id,
        BigDecimal montant,
        LocalDate datePaiement,
        ModePaiement modePaiement,
        Long contratId
) {
}
