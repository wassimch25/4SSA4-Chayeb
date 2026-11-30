package com.esprit.Dependency.tpDependencyInjection.repositories;

import com.esprit.Dependency.tpDependencyInjection.dto.TopClientDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Client;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Atelier 3 : repository Spring Data JPA de l'entité Client.
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    /** Atelier 7 : recherche d'un client par nom et prénom. */
    Optional<Client> findFirstByNomAndPrenom(String nom, String prenom);

    /** JPQL 4 : classement des clients par nombre de réservations (top N via Pageable). */
    @Query("SELECT new com.esprit.Dependency.tpDependencyInjection.dto.TopClientDTO("
            + "c.idClient, c.nom, c.prenom, COUNT(r)) "
            + "FROM Client c JOIN c.reservations r "
            + "GROUP BY c.idClient, c.nom, c.prenom ORDER BY COUNT(r) DESC")
    List<TopClientDTO> findTopClients(Pageable pageable);
}
