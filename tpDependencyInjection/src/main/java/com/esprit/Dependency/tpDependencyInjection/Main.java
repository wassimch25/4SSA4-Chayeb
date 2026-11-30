package com.esprit.Dependency.tpDependencyInjection;

import com.esprit.Dependency.tpDependencyInjection.controller.AgenceController;
import com.esprit.Dependency.tpDependencyInjection.controller.ClientController;
import com.esprit.Dependency.tpDependencyInjection.controller.ContratController;
import com.esprit.Dependency.tpDependencyInjection.controller.EmployeController;
import com.esprit.Dependency.tpDependencyInjection.controller.EquipementController;
import com.esprit.Dependency.tpDependencyInjection.controller.MaintenanceController;
import com.esprit.Dependency.tpDependencyInjection.controller.PaiementController;
import com.esprit.Dependency.tpDependencyInjection.controller.ReservationController;
import com.esprit.Dependency.tpDependencyInjection.controller.ToDoController;
import com.esprit.Dependency.tpDependencyInjection.controller.VehiculeController;
import com.esprit.Dependency.tpDependencyInjection.dto.AgenceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.AgenceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ClientRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ClientResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EmployeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EquipementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.MaintenanceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.PaiementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.CategorieVehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.ModePaiement;
import com.esprit.Dependency.tpDependencyInjection.entities.RoleEmploye;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutVehicule;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Démonstration console : conteneur IoC Spring + couches Controller -> Service -> Repository (JPA)
 * avec DTO, mappers, validation et gestion des erreurs.
 * (Pour l'API REST, lancer TpDependencyInjectionApplication.)
 */
public final class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);
    private static final String SEPARATEUR = "==================================================";

    private Main() {
    }

    public static void main(String[] args) {
        try (ConfigurableApplicationContext context = new SpringApplicationBuilder(TpDependencyInjectionApplication.class)
                .web(WebApplicationType.NONE)
                .properties("autoloc.data.init=false")
                .run(args)) {

            LOGGER.info(SEPARATEUR);
            LOGGER.info("PARTIE 1 : TP INJECTION DE DEPENDANCES");
            LOGGER.info(SEPARATEUR);
            LOGGER.info("getCoursesList() : {}", context.getBean(ToDoController.class).getCoursesList());

            LOGGER.info(SEPARATEUR);
            LOGGER.info("PARTIE 2 : ENDPOINTS AVEC DTO (Controller -> Service -> Mapper -> Repository)");
            LOGGER.info(SEPARATEUR);

            AgenceController agenceController = context.getBean(AgenceController.class);
            AgenceResponseDTO agence = agenceController
                    .create(new AgenceRequestDTO("AutoLoc Tunis", "Tunis", "Centre Ville", "71000000")).getBody();
            LOGGER.info("[OK] Agence : {}", agence);
            Long agenceId = agence == null ? null : agence.id();

            EmployeController employeController = context.getBean(EmployeController.class);
            LOGGER.info("[OK] Employe : {}", employeController
                    .create(new EmployeRequestDTO("Ben Ali", "Ahmed", RoleEmploye.MANAGER, agenceId)).getBody());

            VehiculeController vehiculeController = context.getBean(VehiculeController.class);
            VehiculeResponseDTO vehicule = vehiculeController.create(new VehiculeRequestDTO("123-TN-456", "Renault",
                    "Clio", CategorieVehicule.CITADINE, new BigDecimal("80.00"), StatutVehicule.DISPONIBLE,
                    agenceId)).getBody();
            LOGGER.info("[OK] Vehicule : {}", vehicule);
            Long vehiculeId = vehicule == null ? null : vehicule.id();

            EquipementController equipementController = context.getBean(EquipementController.class);
            LOGGER.info("[OK] Equipement : {}",
                    equipementController.create(new EquipementRequestDTO("GPS Navigation")).getBody());

            MaintenanceController maintenanceController = context.getBean(MaintenanceController.class);
            LOGGER.info("[OK] Maintenance : {}", maintenanceController.create(new MaintenanceRequestDTO(
                    LocalDate.now(), LocalDate.now().plusDays(2), "Vidange", vehiculeId)).getBody());

            ClientController clientController = context.getBean(ClientController.class);
            ClientResponseDTO client = clientController.create(new ClientRequestDTO("Trabelsi", "Sami",
                    "sami@gmail.com", "98000000", "P123456", LocalDate.now())).getBody();
            LOGGER.info("[OK] Client : {}", client);
            Long clientId = client == null ? null : client.id();

            ReservationController reservationController = context.getBean(ReservationController.class);
            ReservationResponseDTO reservation = reservationController.create(new ReservationRequestDTO(
                    LocalDate.now(), LocalDate.now().plusDays(5), StatutReservation.CONFIRMEE, clientId,
                    vehiculeId)).getBody();
            LOGGER.info("[OK] Reservation : {}", reservation);
            Long reservationId = reservation == null ? null : reservation.id();

            ContratController contratController = context.getBean(ContratController.class);
            ContratResponseDTO contrat = contratController.create(new ContratRequestDTO(LocalDate.now(),
                    new BigDecimal("400.00"), true, reservationId)).getBody();
            LOGGER.info("[OK] Contrat : {}", contrat);
            Long contratId = contrat == null ? null : contrat.id();

            PaiementController paiementController = context.getBean(PaiementController.class);
            LOGGER.info("[OK] Paiement : {}", paiementController.create(new PaiementRequestDTO(
                    new BigDecimal("400.00"), LocalDate.now(), ModePaiement.CARTE, contratId)).getBody());

            LOGGER.info("[OK] Liste des agences (DTO) : {}", agenceController.getAll().getBody());

            LOGGER.info(SEPARATEUR);
            LOGGER.info("PARTIE 3 : CONTROLE DE SAISIE ET GESTION DES ERREURS");
            LOGGER.info(SEPARATEUR);
            try {
                agenceController.create(new AgenceRequestDTO("", "Tunis", "Centre", "123"));
            } catch (ConstraintViolationException ex) {
                ex.getConstraintViolations().forEach(v ->
                        LOGGER.warn("[VALIDATION] {} : {}", v.getPropertyPath(), v.getMessage()));
            }
            try {
                vehiculeController.getById(999L);
            } catch (ResourceNotFoundException ex) {
                LOGGER.warn("[404] {}", ex.getMessage());
            }

            LOGGER.info(SEPARATEUR);
            LOGGER.info("TOUTES LES COUCHES CONTROLLER -> SERVICE -> MAPPER -> REPOSITORY SONT FONCTIONNELLES !");
            LOGGER.info(SEPARATEUR);
        }
    }
}
