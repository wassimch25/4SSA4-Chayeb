package com.esprit.Dependency.tpDependencyInjection.dto;

import com.esprit.Dependency.tpDependencyInjection.entities.CategorieVehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutVehicule;
import java.math.BigDecimal;
import java.util.List;

/**
 * DTO de sortie pour l'entité Vehicule : seules les données utiles sont exposées
 * (pas de graphe d'objets JPA ni de références cycliques).
 */
public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        Long agenceId,
        List<Long> equipementIds,
        List<Long> maintenanceIds
) {
}
