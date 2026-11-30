package com.esprit.Dependency.tpDependencyInjection;

import com.esprit.Dependency.tpDependencyInjection.controller.AgenceController;
import com.esprit.Dependency.tpDependencyInjection.controller.EmployeController;
import com.esprit.Dependency.tpDependencyInjection.controller.ToDoController;
import com.esprit.Dependency.tpDependencyInjection.controller.VehiculeController;
import com.esprit.Dependency.tpDependencyInjection.dao.IToDoDao;
import com.esprit.Dependency.tpDependencyInjection.dto.AgenceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.AgenceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ChiffreAffairesAgenceDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ClientRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ClientResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EmployeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EmployeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EquipementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EquipementResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationWithContratRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.TopClientDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.CategorieVehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.RoleEmploye;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutVehicule;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.scheduler.ContratSchedulerService;
import com.esprit.Dependency.tpDependencyInjection.scheduler.VehiculeSchedulerService;
import com.esprit.Dependency.tpDependencyInjection.services.IAffectationService;
import com.esprit.Dependency.tpDependencyInjection.services.IClientService;
import com.esprit.Dependency.tpDependencyInjection.services.IEquipementService;
import com.esprit.Dependency.tpDependencyInjection.services.IRechercheService;
import com.esprit.Dependency.tpDependencyInjection.services.IReservationService;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests d'intégration (base H2 en mémoire). Chaque test est annulé (rollback) à la fin.
 */
@SpringBootTest(properties = "autoloc.data.init=false")
@Transactional
class TpDependencyInjectionTest {

    private static final LocalDate TODAY = LocalDate.now();

    @Autowired private ApplicationContext context;
    @Autowired private AgenceController agenceController;
    @Autowired private VehiculeController vehiculeController;
    @Autowired private EmployeController employeController;
    @Autowired private IClientService clientService;
    @Autowired private IReservationService reservationService;
    @Autowired private IEquipementService equipementService;
    @Autowired private IAffectationService affectationService;
    @Autowired private IRechercheService rechercheService;
    @Autowired private ContratSchedulerService contratScheduler;
    @Autowired private VehiculeSchedulerService vehiculeScheduler;

    // ======================== TP injection de dépendances ========================

    @Test
    void testContextLoadsAndCoursesAreSpring() {
        List<String> courses = context.getBean(ToDoController.class).getCoursesList();
        assertTrue(courses.containsAll(List.of("Maven", "Dependency Injection", "Spring Data JPA", "Spring AOP")));
    }

    @Test
    void testBothDaoBeansExistAndReturnCorrectCourses() {
        IToDoDao springDao = (IToDoDao) context.getBean("toDoDao");
        IToDoDao umlDao = (IToDoDao) context.getBean("toDoDao2");
        assertTrue(springDao.getCoursesList().contains("Spring Data JPA"));
        assertTrue(umlDao.getCoursesList().contains("diagramme de classes"));
    }

    // ======================== Atelier 3 : Repository ========================

    @Test
    void testEtudeDeCasAllLayersInjected() {
        for (String entite : List.of("agence", "employe", "vehicule", "maintenance", "equipement",
                "client", "reservation", "contrat", "paiement")) {
            assertTrue(context.containsBean(entite + "Controller"), entite + "Controller manquant");
            assertTrue(context.containsBean(entite + "ServiceImpl"), entite + "ServiceImpl manquant");
            assertTrue(context.containsBean(entite + "Mapper"), entite + "Mapper manquant");
            assertTrue(context.containsBean(entite + "Repository"), entite + "Repository manquant");
        }
    }

    // ======================== Atelier 4 + 6 : MVC, DTO, validation ========================

    @Test
    void testEndToEndWithDto() {
        AgenceResponseDTO agence = agenceController
                .create(new AgenceRequestDTO("AutoLoc Sousse", "Sousse", "Avenue Habib Bourguiba", "73000000"))
                .getBody();
        assertNotNull(agence);

        ResponseEntity<VehiculeResponseDTO> response = vehiculeController.create(new VehiculeRequestDTO(
                "999-TN-888", "Peugeot", "208", CategorieVehicule.CITADINE, new BigDecimal("75.00"),
                StatutVehicule.DISPONIBLE, agence.id()));

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        VehiculeResponseDTO vehicule = response.getBody();
        assertNotNull(vehicule);
        assertEquals(agence.id(), vehicule.agenceId());
        assertEquals(1L, vehiculeController.count().getBody());
        assertEquals("Peugeot", vehiculeController.getById(vehicule.id()).getBody().marque());
    }

    @Test
    void testValidationRejectsInvalidDto() {
        AgenceRequestDTO invalide = new AgenceRequestDTO("", "Tunis", "Centre", "12AB");
        ConstraintViolationException ex = assertThrows(ConstraintViolationException.class,
                () -> agenceController.create(invalide));
        assertTrue(ex.getConstraintViolations().size() >= 2);
    }

    @Test
    void testResourceNotFound() {
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class,
                () -> vehiculeController.getById(999L));
        assertTrue(ex.getMessage().contains("999"));
    }

    @Test
    void testUpdateAndDeleteWithDto() {
        EmployeResponseDTO cree = employeController
                .create(new EmployeRequestDTO("Ben Ali", "Ahmed", RoleEmploye.AGENT, null)).getBody();
        assertNotNull(cree);
        EmployeResponseDTO modifie = employeController
                .update(cree.id(), new EmployeRequestDTO("Ben Ali", "Ahmed", RoleEmploye.MANAGER, null)).getBody();
        assertNotNull(modifie);
        assertEquals(RoleEmploye.MANAGER, modifie.role());
        assertEquals(HttpStatus.NO_CONTENT, employeController.delete(cree.id()).getStatusCode());
        assertEquals(0L, employeController.count().getBody());
    }

    // ======================== Atelier 7 : Affectations ========================

    @Test
    void testAffectations() {
        Jeu jeu = creerJeu();

        ReservationResponseDTO sansClient = reservationService.save(new ReservationRequestDTO(
                TODAY.plusDays(30), TODAY.plusDays(32), StatutReservation.EN_ATTENTE, null, jeu.vehicule.id()));
        ReservationResponseDTO affectee = affectationService.affecterReservationAClient(sansClient.id(), "Trabelsi", "Sami");
        assertEquals(jeu.client.id(), affectee.clientId());

        EquipementResponseDTO gps = equipementService.save(new EquipementRequestDTO("GPS"));
        VehiculeResponseDTO avecGps = affectationService.affecterVehiculeAEquipement(jeu.vehicule.id(), gps.id());
        assertTrue(avecGps.equipementIds().contains(gps.id()));

        VehiculeResponseDTO avecMaintenance = affectationService.affecterMaintenanceAvehicule("Vidange", "123-TN-4567");
        assertEquals(1, avecMaintenance.maintenanceIds().size());

        ContratResponseDTO contrat = affectationService.affecterContratAReservation(TODAY, TODAY.plusDays(30), TODAY.plusDays(32));
        assertEquals(sansClient.id(), contrat.reservationId());
        assertEquals(0, new BigDecimal("160.00").compareTo(contrat.montantTotal()));

        ReservationResponseDTO avecContrat = affectationService.creerReservationEtContratAssocie(
                new ReservationWithContratRequestDTO(TODAY.plusDays(40), TODAY.plusDays(43), StatutReservation.CONFIRMEE,
                        jeu.client.id(), jeu.vehicule.id(), TODAY, null, true));
        assertNotNull(avecContrat.contratId());
    }

    // ======================== Ateliers Keyword et JPQL ========================

    @Test
    void testKeywordsEtJpql() {
        Jeu jeu = creerJeu();
        affectationService.creerReservationEtContratAssocie(new ReservationWithContratRequestDTO(
                TODAY.minusDays(3), TODAY.plusDays(1), StatutReservation.CONFIRMEE,
                jeu.client.id(), jeu.vehicule.id(), TODAY.minusDays(3), new BigDecimal("320"), true));

        assertEquals(1, rechercheService.getContratsParClient("Trabelsi", "Sami").size());
        assertEquals(1, rechercheService.getReservationsClientVehiculeEntreDates(
                jeu.client.id(), jeu.vehicule.id(), TODAY, TODAY.plusDays(5)).size());
        assertEquals(1, rechercheService.getAgencesAvecContratSuperieurA(new BigDecimal("300")).size());
        assertEquals(0, rechercheService.getAgencesAvecContratSuperieurA(new BigDecimal("500")).size());

        // véhicule réservé jusqu'à demain : indisponible aujourd'hui, disponible dans 10 jours
        assertEquals(0, rechercheService.getVehiculesDisponibles("Tunis", CategorieVehicule.CITADINE, TODAY, TODAY).size());
        assertEquals(1, rechercheService.getVehiculesDisponibles("Tunis", CategorieVehicule.CITADINE,
                TODAY.plusDays(10), TODAY.plusDays(12)).size());

        List<ChiffreAffairesAgenceDTO> ca = rechercheService.getChiffreAffairesParAgence();
        assertEquals(0, new BigDecimal("320").compareTo(ca.get(0).chiffreAffaires()));

        assertEquals(1, rechercheService.getContratsArrivantAEcheance(48).size());

        List<TopClientDTO> top = rechercheService.getTop5Clients();
        assertEquals(1L, top.get(0).nombreReservations());
    }

    // ======================== Atelier 8 : Scheduler ========================

    @Test
    void testSchedulers() {
        Jeu jeu = creerJeu();
        affectationService.creerReservationEtContratAssocie(new ReservationWithContratRequestDTO(
                TODAY.minusDays(5), TODAY.minusDays(1), StatutReservation.CONFIRMEE,
                jeu.client.id(), jeu.vehicule.id(), TODAY.minusDays(5), null, true));
        affectationService.creerReservationEtContratAssocie(new ReservationWithContratRequestDTO(
                TODAY, TODAY.plusDays(1), StatutReservation.CONFIRMEE,
                jeu.client.id(), jeu.vehicule.id(), TODAY, null, true));

        assertEquals(1, contratScheduler.identifierContratsArrivantAEcheance().size());
        assertEquals(1, vehiculeScheduler.cloturerLocationsTerminees());
        assertEquals(StatutVehicule.DISPONIBLE, vehiculeController.getById(jeu.vehicule.id()).getBody().statut());
    }

    // ----------------------------------------------------------------------------

    private record Jeu(ClientResponseDTO client, VehiculeResponseDTO vehicule) {
    }

    private Jeu creerJeu() {
        AgenceResponseDTO agence = agenceController
                .create(new AgenceRequestDTO("AutoLoc Tunis", "Tunis", "Centre Ville", "71000000")).getBody();
        assertNotNull(agence);
        VehiculeResponseDTO vehicule = vehiculeController.create(new VehiculeRequestDTO("123-TN-4567", "Renault",
                "Clio", CategorieVehicule.CITADINE, new BigDecimal("80"), StatutVehicule.LOUE, agence.id())).getBody();
        ClientResponseDTO client = clientService.save(new ClientRequestDTO("Trabelsi", "Sami", "sami@gmail.com",
                "98000000", "P123456", TODAY));
        return new Jeu(client, vehicule);
    }
}
