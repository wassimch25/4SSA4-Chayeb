package com.esprit.Dependency.tpDependencyInjection.scheduler;

import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.services.IRechercheService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Atelier 8 - Q1 : tous les jours de la semaine (lundi -> vendredi) à 7h00,
 * identifie les contrats arrivant à échéance sous 48 heures.
 */
@Service
public class ContratSchedulerService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ContratSchedulerService.class);
    static final long DELAI_ECHEANCE_HEURES = 48;

    private final IRechercheService rechercheService;

    public ContratSchedulerService(IRechercheService rechercheService) {
        this.rechercheService = rechercheService;
    }

    /** cron = "0 0 7 * * MON-FRI" (seconde minute heure jour mois jour-semaine). */
    @Scheduled(cron = "${autoloc.scheduler.contrats-echeance.cron:0 0 7 * * MON-FRI}")
    public List<ContratResponseDTO> identifierContratsArrivantAEcheance() {
        List<ContratResponseDTO> contrats = rechercheService.getContratsArrivantAEcheance(DELAI_ECHEANCE_HEURES);
        LOGGER.info("[SCHEDULER 7h] {} contrat(s) arrivant à échéance sous {}h", contrats.size(), DELAI_ECHEANCE_HEURES);
        contrats.forEach(c -> LOGGER.info("   -> Contrat #{} (réservation #{}, montant {})",
                c.id(), c.reservationId(), c.montantTotal()));
        return contrats;
    }
}
