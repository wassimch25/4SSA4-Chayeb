package com.esprit.Dependency.tpDependencyInjection.repositories;

import com.esprit.Dependency.tpDependencyInjection.entities.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Atelier 3 : repository Spring Data JPA de l'entité Paiement (CRUD complet hérité de JpaRepository).
 */
@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
}
