package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationWithContratRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Client;
import com.esprit.Dependency.tpDependencyInjection.entities.Contrat;
import com.esprit.Dependency.tpDependencyInjection.entities.Equipement;
import com.esprit.Dependency.tpDependencyInjection.entities.Maintenance;
import com.esprit.Dependency.tpDependencyInjection.entities.Reservation;
import com.esprit.Dependency.tpDependencyInjection.entities.Vehicule;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.mapper.ContratMapper;
import com.esprit.Dependency.tpDependencyInjection.mapper.ReservationMapper;
import com.esprit.Dependency.tpDependencyInjection.mapper.VehiculeMapper;
import com.esprit.Dependency.tpDependencyInjection.repositories.ClientRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ContratRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.EquipementRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.MaintenanceRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ReservationRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.VehiculeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Atelier 7 : affectations entre entités.
 * Règle JPA : c'est le côté PROPRIÉTAIRE de l'association (celui qui porte la clé étrangère /
 * la table de jointure) qui doit être mis à jour pour que la relation soit persistée.
 * Le côté inverse est aussi synchronisé pour garder le graphe d'objets cohérent.
 */
@Service
@Transactional
public class AffectationServiceImpl implements IAffectationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;
    private final MaintenanceRepository maintenanceRepository;
    private final ContratRepository contratRepository;
    private final ReservationMapper reservationMapper;
    private final VehiculeMapper vehiculeMapper;
    private final ContratMapper contratMapper;

    public AffectationServiceImpl(ReservationRepository reservationRepository, ClientRepository clientRepository,
                                  VehiculeRepository vehiculeRepository, EquipementRepository equipementRepository,
                                  MaintenanceRepository maintenanceRepository, ContratRepository contratRepository,
                                  ReservationMapper reservationMapper, VehiculeMapper vehiculeMapper,
                                  ContratMapper contratMapper) {
        this.reservationRepository = reservationRepository;
        this.clientRepository = clientRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.equipementRepository = equipementRepository;
        this.maintenanceRepository = maintenanceRepository;
        this.contratRepository = contratRepository;
        this.reservationMapper = reservationMapper;
        this.vehiculeMapper = vehiculeMapper;
        this.contratMapper = contratMapper;
    }

    /** Reservation (propriétaire, client_id) ManyToOne -> Client. */
    @Override
    public ReservationResponseDTO affecterReservationAClient(Long idReservation, String nom, String prenom) {
        Reservation reservation = findReservation(idReservation);
        Client client = clientRepository.findFirstByNomAndPrenom(nom, prenom)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + nom + " " + prenom));
        reservation.setClient(client);
        client.getReservations().add(reservation);
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    /** Vehicule (propriétaire, table vehicule_equipement) ManyToMany -> Equipement. */
    @Override
    public VehiculeResponseDTO affecterVehiculeAEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehicule(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement));
        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
            equipement.getVehicules().add(vehicule);
        }
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    /**
     * Maintenance (propriétaire, vehicule_id) ManyToOne -> Vehicule.
     * La maintenance est retrouvée par sa description ; si elle n'existe pas, elle est créée.
     */
    @Override
    public VehiculeResponseDTO affecterMaintenanceAvehicule(String description, String immatriculation) {
        Vehicule vehicule = vehiculeRepository.findByImmatriculation(immatriculation)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehicule introuvable avec l'immatriculation : " + immatriculation));
        Maintenance maintenance = maintenanceRepository.findFirstByDescription(description)
                .orElseGet(() -> {
                    Maintenance nouvelle = new Maintenance();
                    nouvelle.setDescription(description);
                    nouvelle.setDateDebut(LocalDate.now());
                    return nouvelle;
                });
        maintenance.setVehicule(vehicule);
        if (!vehicule.getMaintenances().contains(maintenance)) {
            vehicule.getMaintenances().add(maintenance);
        }
        maintenanceRepository.save(maintenance);
        return vehiculeMapper.toDto(vehicule);
    }

    /**
     * Contrat (propriétaire, reservation_id) OneToOne -> Reservation.
     * Crée un contrat signé à dateSignature et l'affecte à la réservation (sans contrat)
     * correspondant à la période [dateDebut, dateFin]. Le montant = tarif journalier x nb jours.
     */
    @Override
    public ContratResponseDTO affecterContratAReservation(LocalDate dateSignature, LocalDate dateDebut,
                                                          LocalDate dateFin) {
        Reservation reservation = reservationRepository.findFirstByDateDebutAndDateFinAndContratIsNull(dateDebut, dateFin)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aucune réservation sans contrat du " + dateDebut + " au " + dateFin));
        Contrat contrat = new Contrat();
        contrat.setDateSignature(dateSignature);
        contrat.setValide(true);
        contrat.setMontantTotal(calculerMontant(reservation));
        contrat.setReservation(reservation);
        reservation.setContrat(contrat);
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    /** Crée la réservation et son contrat : la cascade (Reservation.contrat, CascadeType.ALL) persiste les deux. */
    @Override
    public ReservationResponseDTO creerReservationEtContratAssocie(ReservationWithContratRequestDTO dto) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(dto.dateDebut());
        reservation.setDateFin(dto.dateFin());
        reservation.setStatut(dto.statut());
        reservation.setClient(clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client", dto.clientId())));
        reservation.setVehicule(findVehicule(dto.vehiculeId()));

        Contrat contrat = new Contrat();
        contrat.setDateSignature(dto.dateSignature());
        contrat.setValide(dto.valide());
        contrat.setMontantTotal(dto.montantTotal() != null ? dto.montantTotal() : calculerMontant(reservation));
        contrat.setReservation(reservation);
        reservation.setContrat(contrat);

        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    private BigDecimal calculerMontant(Reservation reservation) {
        if (reservation.getVehicule() == null || reservation.getVehicule().getTarifJournalier() == null) {
            throw new IllegalArgumentException("Impossible de calculer le montant : véhicule ou tarif absent");
        }
        long jours = Math.max(1, ChronoUnit.DAYS.between(reservation.getDateDebut(), reservation.getDateFin()));
        return reservation.getVehicule().getTarifJournalier().multiply(BigDecimal.valueOf(jours));
    }

    private Reservation findReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }
}
