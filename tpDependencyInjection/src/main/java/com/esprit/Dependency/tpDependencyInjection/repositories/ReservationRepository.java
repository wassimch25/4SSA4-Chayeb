package com.esprit.Dependency.tpDependencyInjection.repositories;

import com.esprit.Dependency.tpDependencyInjection.entities.Reservation;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * Atelier 3 : repository Spring Data JPA de l'entité Reservation.
 */
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /**
     * Keyword 2 : réservations d'un client pour un véhicule donné dont la date de fin est
     * entre deux dates, triées par date de fin décroissante.
     */
    List<Reservation> findByClientIdClientAndVehiculeIdVehiculeAndDateFinBetweenOrderByDateFinDesc(
            Long idClient, Long idVehicule, LocalDate dateMin, LocalDate dateMax);

    /** Atelier 7 : réservation (sans contrat) correspondant à une période. */
    Optional<Reservation> findFirstByDateDebutAndDateFinAndContratIsNull(LocalDate dateDebut, LocalDate dateFin);

    /** Atelier 8 : locations dont la date de fin est dépassée et qui sont encore ouvertes. */
    List<Reservation> findByDateFinBeforeAndStatutIn(LocalDate date, Collection<StatutReservation> statuts);
}
