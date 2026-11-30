package com.esprit.Dependency.tpDependencyInjection.dto;

import java.math.BigDecimal;

/**
 * Résultat JPQL : chiffre d'affaires (somme des montants de contrats) d'une agence.
 */
public record ChiffreAffairesAgenceDTO(Long agenceId, String nomAgence, BigDecimal chiffreAffaires) {
}
