package com.esprit.Dependency.tpDependencyInjection.repositories;

import com.esprit.Dependency.tpDependencyInjection.entities.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Atelier 3 : repository Spring Data JPA de l'entité Equipement (CRUD complet hérité de JpaRepository).
 */
@Repository
public interface EquipementRepository extends JpaRepository<Equipement, Long> {
}
