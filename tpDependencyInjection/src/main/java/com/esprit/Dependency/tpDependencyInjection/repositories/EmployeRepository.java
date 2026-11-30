package com.esprit.Dependency.tpDependencyInjection.repositories;

import com.esprit.Dependency.tpDependencyInjection.entities.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Atelier 3 : repository Spring Data JPA de l'entité Employe (CRUD complet hérité de JpaRepository).
 */
@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {
}
