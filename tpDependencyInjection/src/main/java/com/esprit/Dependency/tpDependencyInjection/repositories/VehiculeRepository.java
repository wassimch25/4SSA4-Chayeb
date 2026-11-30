package com.esprit.Dependency.tpDependencyInjection.repositories;

import com.esprit.Dependency.tpDependencyInjection.entities.CategorieVehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutVehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Atelier 3 : repository Spring Data JPA de l'entité Vehicule.
 */
@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    Optional<Vehicule> findByImmatriculation(String immatriculation);

    /**
     * JPQL 1 : véhicules disponibles pour une ville, une catégorie et une période données,
     * en excluant ceux ayant une réservation (non annulée) qui chevauche la période.
     */
    @Query("SELECT v FROM Vehicule v "
            + "WHERE v.agence.ville = :ville AND v.categorie = :categorie AND v.statut <> :statutExclu "
            + "AND NOT EXISTS (SELECT r FROM Reservation r WHERE r.vehicule = v "
            + "AND r.statut <> :annulee AND r.dateDebut <= :dateFin AND r.dateFin >= :dateDebut)")
    List<Vehicule> findVehiculesDisponibles(@Param("ville") String ville,
                                            @Param("categorie") CategorieVehicule categorie,
                                            @Param("dateDebut") LocalDate dateDebut,
                                            @Param("dateFin") LocalDate dateFin,
                                            @Param("statutExclu") StatutVehicule statutExclu,
                                            @Param("annulee") StatutReservation annulee);
}
