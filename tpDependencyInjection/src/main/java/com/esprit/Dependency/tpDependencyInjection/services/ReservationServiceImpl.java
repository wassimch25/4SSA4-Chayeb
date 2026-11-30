package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.repositories.ReservationRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ClientRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.VehiculeRepository;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Reservation;
import com.esprit.Dependency.tpDependencyInjection.entities.Client;
import com.esprit.Dependency.tpDependencyInjection.entities.Vehicule;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.mapper.ReservationMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Reservation : manipule les entités en interne et ne retourne que des DTO.
 * Injection par constructeur (recommandée par Sonar à la place de @Autowired sur champ).
 */
@Service
@Transactional
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ReservationMapper reservationMapper;

    public ReservationServiceImpl(ReservationRepository reservationRepository, ClientRepository clientRepository, VehiculeRepository vehiculeRepository, ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.clientRepository = clientRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.reservationMapper = reservationMapper;
    }

    @Override
    public List<ReservationResponseDTO> findAll() {
        return reservationRepository.findAll().stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Override
    public ReservationResponseDTO findById(Long id) {
        return reservationMapper.toDto(getEntity(id));
    }

    @Override
    public ReservationResponseDTO save(ReservationRequestDTO dto) {
        Reservation reservation = reservationMapper.toEntity(dto);
        resolveRelations(reservation, dto);
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    @Override
    public ReservationResponseDTO update(Long id, ReservationRequestDTO dto) {
        Reservation reservation = getEntity(id);
        reservationMapper.updateEntity(reservation, dto);
        resolveRelations(reservation, dto);
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    @Override
    public void deleteById(Long id) {
        getEntity(id);
        reservationRepository.deleteById(id);
    }

    @Override
    public long count() {
        return reservationRepository.count();
    }

    private Reservation getEntity(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    /** Résout les relations à partir des identifiants reçus dans le DTO. */
    private void resolveRelations(Reservation reservation, ReservationRequestDTO dto) {
        reservation.setClient(dto.clientId() == null ? null : findClient(dto.clientId()));
        reservation.setVehicule(dto.vehiculeId() == null ? null : findVehicule(dto.vehiculeId()));
    }

    private Client findClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }
}
