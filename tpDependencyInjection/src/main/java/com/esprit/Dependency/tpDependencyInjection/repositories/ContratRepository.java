package com.esprit.Dependency.tpDependencyInjection.repositories;

import com.esprit.Dependency.tpDependencyInjection.dto.ChiffreAffairesAgenceDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Contrat;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

/**
 * Atelier 3 : repository Spring Data JPA de l'entité Contrat.
 */
@Repository
public interface ContratRepository extends JpaRepository<Contrat, Long> {

    /** Keyword 1 : contrats d'un client identifié par son nom et son prénom. */
    List<Contrat> findByReservationClientNomAndReservationClientPrenom(String nom, String prenom);

    /** JPQL 2 : chiffre d'affaires (somme des montants de contrats) par agence. */
    @Query("SELECT new com.esprit.Dependency.tpDependencyInjection.dto.ChiffreAffairesAgenceDTO("
            + "a.idAgence, a.nom, SUM(c.montantTotal)) "
            + "FROM Contrat c JOIN c.reservation r JOIN r.vehicule v JOIN v.agence a "
            + "GROUP BY a.idAgence, a.nom ORDER BY SUM(c.montantTotal) DESC")
    List<ChiffreAffairesAgenceDTO> chiffreAffairesParAgence();

    /**
     * JPQL 3 : contrats arrivant à échéance (date de fin de la réservation) entre aujourd'hui
     * et la date limite calculée à partir de N heures. Les réservations closes sont exclues.
     */
    @Query("SELECT c FROM Contrat c JOIN c.reservation r "
            + "WHERE r.dateFin BETWEEN :debut AND :limite AND r.statut NOT IN :statutsExclus "
            + "ORDER BY r.dateFin ASC")
    List<Contrat> findContratsArrivantAEcheance(@Param("debut") LocalDate debut,
                                                @Param("limite") LocalDate limite,
                                                @Param("statutsExclus") Collection<StatutReservation> statutsExclus);
}
