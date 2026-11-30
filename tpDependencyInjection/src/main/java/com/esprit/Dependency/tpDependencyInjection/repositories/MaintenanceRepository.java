package com.esprit.Dependency.tpDependencyInjection.repositories;

import com.esprit.Dependency.tpDependencyInjection.entities.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Atelier 3 : repository Spring Data JPA de l'entité Maintenance.
 */
@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    /** Atelier 7 : maintenance identifiée par sa description. */
    Optional<Maintenance> findFirstByDescription(String description);
}
