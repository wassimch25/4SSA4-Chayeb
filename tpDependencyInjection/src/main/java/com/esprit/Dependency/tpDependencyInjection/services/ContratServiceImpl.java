package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.repositories.ContratRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ReservationRepository;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Contrat;
import com.esprit.Dependency.tpDependencyInjection.entities.Reservation;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.mapper.ContratMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Contrat : manipule les entités en interne et ne retourne que des DTO.
 * Injection par constructeur (recommandée par Sonar à la place de @Autowired sur champ).
 */
@Service
@Transactional
public class ContratServiceImpl implements IContratService {

    private final ContratRepository contratRepository;
    private final ReservationRepository reservationRepository;
    private final ContratMapper contratMapper;

    public ContratServiceImpl(ContratRepository contratRepository, ReservationRepository reservationRepository, ContratMapper contratMapper) {
        this.contratRepository = contratRepository;
        this.reservationRepository = reservationRepository;
        this.contratMapper = contratMapper;
    }

    @Override
    public List<ContratResponseDTO> findAll() {
        return contratRepository.findAll().stream()
                .map(contratMapper::toDto)
                .toList();
    }

    @Override
    public ContratResponseDTO findById(Long id) {
        return contratMapper.toDto(getEntity(id));
    }

    @Override
    public ContratResponseDTO save(ContratRequestDTO dto) {
        Contrat contrat = contratMapper.toEntity(dto);
        resolveRelations(contrat, dto);
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    public ContratResponseDTO update(Long id, ContratRequestDTO dto) {
        Contrat contrat = getEntity(id);
        contratMapper.updateEntity(contrat, dto);
        resolveRelations(contrat, dto);
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    public void deleteById(Long id) {
        getEntity(id);
        contratRepository.deleteById(id);
    }

    @Override
    public long count() {
        return contratRepository.count();
    }

    private Contrat getEntity(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
    }

    /** Résout les relations à partir des identifiants reçus dans le DTO. */
    private void resolveRelations(Contrat contrat, ContratRequestDTO dto) {
        contrat.setReservation(dto.reservationId() == null ? null : findReservation(dto.reservationId()));
    }

    private Reservation findReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }
}
