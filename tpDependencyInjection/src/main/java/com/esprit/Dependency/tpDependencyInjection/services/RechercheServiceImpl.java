package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.AgenceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ChiffreAffairesAgenceDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.TopClientDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.CategorieVehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutReservation;
import com.esprit.Dependency.tpDependencyInjection.entities.StatutVehicule;
import com.esprit.Dependency.tpDependencyInjection.mapper.AgenceMapper;
import com.esprit.Dependency.tpDependencyInjection.mapper.ContratMapper;
import com.esprit.Dependency.tpDependencyInjection.mapper.ReservationMapper;
import com.esprit.Dependency.tpDependencyInjection.mapper.VehiculeMapper;
import com.esprit.Dependency.tpDependencyInjection.repositories.AgenceRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ClientRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ContratRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ReservationRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.VehiculeRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class RechercheServiceImpl implements IRechercheService {

    private final ContratRepository contratRepository;
    private final ReservationRepository reservationRepository;
    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;
    private final ContratMapper contratMapper;
    private final ReservationMapper reservationMapper;
    private final AgenceMapper agenceMapper;
    private final VehiculeMapper vehiculeMapper;

    public RechercheServiceImpl(ContratRepository contratRepository, ReservationRepository reservationRepository,
                                AgenceRepository agenceRepository, VehiculeRepository vehiculeRepository,
                                ClientRepository clientRepository, ContratMapper contratMapper,
                                ReservationMapper reservationMapper, AgenceMapper agenceMapper,
                                VehiculeMapper vehiculeMapper) {
        this.contratRepository = contratRepository;
        this.reservationRepository = reservationRepository;
        this.agenceRepository = agenceRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.clientRepository = clientRepository;
        this.contratMapper = contratMapper;
        this.reservationMapper = reservationMapper;
        this.agenceMapper = agenceMapper;
        this.vehiculeMapper = vehiculeMapper;
    }

    @Override
    public List<ContratResponseDTO> getContratsParClient(String nom, String prenom) {
        return contratRepository.findByReservationClientNomAndReservationClientPrenom(nom, prenom).stream()
                .map(contratMapper::toDto)
                .toList();
    }

    @Override
    public List<ReservationResponseDTO> getReservationsClientVehiculeEntreDates(Long idClient, Long idVehicule,
                                                                                LocalDate dateMin, LocalDate dateMax) {
        verifierPeriode(dateMin, dateMax);
        return reservationRepository
                .findByClientIdClientAndVehiculeIdVehiculeAndDateFinBetweenOrderByDateFinDesc(
                        idClient, idVehicule, dateMin, dateMax).stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Override
    public List<AgenceResponseDTO> getAgencesAvecContratSuperieurA(BigDecimal montant) {
        return agenceRepository.findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(montant).stream()
                .map(agenceMapper::toDto)
                .toList();
    }

    @Override
    public List<VehiculeResponseDTO> getVehiculesDisponibles(String ville, CategorieVehicule categorie,
                                                             LocalDate dateDebut, LocalDate dateFin) {
        verifierPeriode(dateDebut, dateFin);
        return vehiculeRepository.findVehiculesDisponibles(ville, categorie, dateDebut, dateFin,
                        StatutVehicule.MAINTENANCE, StatutReservation.ANNULEE).stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    public List<ChiffreAffairesAgenceDTO> getChiffreAffairesParAgence() {
        return contratRepository.chiffreAffairesParAgence();
    }

    @Override
    public List<ContratResponseDTO> getContratsArrivantAEcheance(long heures) {
        if (heures < 0) {
            throw new IllegalArgumentException("Le nombre d'heures doit être positif");
        }
        LocalDateTime maintenant = LocalDateTime.now();
        return contratRepository.findContratsArrivantAEcheance(maintenant.toLocalDate(),
                        maintenant.plusHours(heures).toLocalDate(),
                        EnumSet.of(StatutReservation.ANNULEE, StatutReservation.TERMINEE)).stream()
                .map(contratMapper::toDto)
                .toList();
    }

    @Override
    public List<TopClientDTO> getTop5Clients() {
        return clientRepository.findTopClients(PageRequest.of(0, 5));
    }

    private static void verifierPeriode(LocalDate debut, LocalDate fin) {
        if (debut.isAfter(fin)) {
            throw new IllegalArgumentException("La date de début doit être antérieure ou égale à la date de fin");
        }
    }
}
