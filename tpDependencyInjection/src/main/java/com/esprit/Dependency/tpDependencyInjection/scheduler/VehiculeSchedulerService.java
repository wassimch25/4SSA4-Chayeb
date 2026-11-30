package com.esprit.Dependency.tpDependencyInjection.scheduler;

import com.esprit.Dependency.tpDependencyInjection.entities.Reservation;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutVehicule;
import com.esprit.Dependency.tpDependencyInjection.repositories.ReservationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.EnumSet;
import java.util.List;

/**
 * Atelier 8 - Q2 : chaque jour à 1h00, pour chaque location terminée (date de fin dépassée) :
 * le véhicule repasse à DISPONIBLE et la réservation est fermée (StatutReservation.TERMINEE).
 */
@Service
public class VehiculeSchedulerService {

    private static final Logger LOGGER = LoggerFactory.getLogger(VehiculeSchedulerService.class);

    private final ReservationRepository reservationRepository;

    public VehiculeSchedulerService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    /** cron = "0 0 1 * * *" : tous les jours à 1h00 du matin. */
    @Scheduled(cron = "${autoloc.scheduler.fin-location.cron:0 0 1 * * *}")
    @Transactional
    public int cloturerLocationsTerminees() {
        List<Reservation> terminees = reservationRepository.findByDateFinBeforeAndStatutIn(
                LocalDate.now(), EnumSet.of(StatutReservation.CONFIRMEE, StatutReservation.EN_ATTENTE));
        for (Reservation reservation : terminees) {
            reservation.setStatut(StatutReservation.TERMINEE);
            if (reservation.getVehicule() != null) {
                reservation.getVehicule().setStatut(StatutVehicule.DISPONIBLE);
            }
            LOGGER.info("[SCHEDULER 1h] Réservation #{} TERMINEE, véhicule {} -> DISPONIBLE",
                    reservation.getIdReservation(),
                    reservation.getVehicule() == null ? "-" : reservation.getVehicule().getImmatriculation());
        }
        LOGGER.info("[SCHEDULER 1h] {} location(s) clôturée(s)", terminees.size());
        return terminees.size();
    }
}
