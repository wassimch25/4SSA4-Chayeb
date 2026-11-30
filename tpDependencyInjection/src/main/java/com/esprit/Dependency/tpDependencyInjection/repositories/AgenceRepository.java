package com.esprit.Dependency.tpDependencyInjection.repositories;

import com.esprit.Dependency.tpDependencyInjection.entities.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Atelier 3 : repository Spring Data JPA de l'entité Agence.
 */
@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    /** Keyword 3 : agences ayant au moins un contrat dont le montant total dépasse un montant donné. */
    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);
}
