package com.esprit.Dependency.tpDependencyInjection.config;

import com.esprit.Dependency.tpDependencyInjection.entities.Agence;
import com.esprit.Dependency.tpDependencyInjection.entities.CategorieVehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.Client;
import com.esprit.Dependency.tpDependencyInjection.entities.Contrat;
import com.esprit.Dependency.tpDependencyInjection.entities.Equipement;
import com.esprit.Dependency.tpDependencyInjection.entities.Reservation;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutVehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.Vehicule;
import com.esprit.Dependency.tpDependencyInjection.repositories.AgenceRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ClientRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.EquipementRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ReservationRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.VehiculeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Jeu de données de démonstration (uniquement si la base est vide) pour tester
 * les endpoints avec Postman / Swagger. Désactivable : autoloc.data.init=false
 */
@Component
@ConditionalOnProperty(name = "autoloc.data.init", havingValue = "true")
public class DataInitializer implements CommandLineRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(DataInitializer.class);

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;
    private final ReservationRepository reservationRepository;
    private final EquipementRepository equipementRepository;

    public DataInitializer(AgenceRepository agenceRepository, VehiculeRepository vehiculeRepository,
                           ClientRepository clientRepository, ReservationRepository reservationRepository,
                           EquipementRepository equipementRepository) {
        this.agenceRepository = agenceRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.clientRepository = clientRepository;
        this.reservationRepository = reservationRepository;
        this.equipementRepository = equipementRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (agenceRepository.count() > 0) {
            return;
        }
        LocalDate today = LocalDate.now();

        Agence tunis = agenceRepository.save(new Agence(null, "AutoLoc Tunis", "Tunis", "Centre Ville", "71000000"));
        Agence sousse = agenceRepository.save(new Agence(null, "AutoLoc Sousse", "Sousse", "Bd Habib Bourguiba", "73000000"));

        Vehicule clio = vehicule("123-TN-4567", "Renault", "Clio", CategorieVehicule.CITADINE, "80", tunis);
        Vehicule p208 = vehicule("124-TN-1111", "Peugeot", "208", CategorieVehicule.CITADINE, "75", tunis);
        Vehicule tucson = vehicule("200-TN-2222", "Hyundai", "Tucson", CategorieVehicule.SUV, "150", sousse);

        equipementRepository.save(new Equipement(null, "GPS Navigation"));
        equipementRepository.save(new Equipement(null, "Siège bébé"));

        Client sami = clientRepository.save(new Client(null, "Trabelsi", "Sami", "sami@gmail.com", "98000000", "P123456", today));
        Client amira = clientRepository.save(new Client(null, "Ben Salah", "Amira", "amira@gmail.com", "97000000", "P654321", today));

        // Location terminée hier (clôturée par le scheduler de 1h)
        reservation(today.minusDays(5), today.minusDays(1), StatutReservation.CONFIRMEE, sami, clio, today.minusDays(5));
        // Location en cours, se termine demain (contrat à échéance sous 48h)
        reservation(today.minusDays(2), today.plusDays(1), StatutReservation.CONFIRMEE, sami, p208, today.minusDays(2));
        // Location future (chevauche une période de recherche)
        reservation(today.plusDays(10), today.plusDays(15), StatutReservation.EN_ATTENTE, amira, tucson, today);
        // Réservation sans contrat (pour l'affectation de contrat - Atelier 7)
        reservation(today.plusDays(20), today.plusDays(22), StatutReservation.EN_ATTENTE, amira, clio, null);

        LOGGER.info("Jeu de données AutoLoc initialisé : 2 agences, 3 véhicules, 2 clients, 4 réservations");
    }

    private Vehicule vehicule(String immat, String marque, String modele, CategorieVehicule categorie,
                              String tarif, Agence agence) {
        Vehicule v = new Vehicule(null, immat, marque, modele, categorie, new BigDecimal(tarif), StatutVehicule.DISPONIBLE);
        v.setAgence(agence);
        return vehiculeRepository.save(v);
    }

    private void reservation(LocalDate debut, LocalDate fin, StatutReservation statut, Client client,
                             Vehicule vehicule, LocalDate dateSignature) {
        Reservation r = new Reservation(null, debut, fin, statut);
        r.setClient(client);
        r.setVehicule(vehicule);
        if (dateSignature != null) {
            long jours = Math.max(1, java.time.temporal.ChronoUnit.DAYS.between(debut, fin));
            Contrat contrat = new Contrat(null, dateSignature,
                    vehicule.getTarifJournalier().multiply(BigDecimal.valueOf(jours)), true);
            contrat.setReservation(r);
            r.setContrat(contrat);
        }
        if (statut == StatutReservation.CONFIRMEE && !fin.isBefore(LocalDate.now())) {
            vehicule.setStatut(StatutVehicule.LOUE);
        }
        reservationRepository.save(r);
    }
}
