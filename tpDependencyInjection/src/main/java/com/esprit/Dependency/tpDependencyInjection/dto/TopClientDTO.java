package com.esprit.Dependency.tpDependencyInjection.dto;

/**
 * Résultat JPQL : un client et son nombre de réservations.
 */
public record TopClientDTO(Long clientId, String nom, String prenom, Long nombreReservations) {
}
