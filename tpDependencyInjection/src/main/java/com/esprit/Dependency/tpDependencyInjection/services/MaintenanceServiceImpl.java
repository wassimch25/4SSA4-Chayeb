package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.repositories.MaintenanceRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.VehiculeRepository;
import com.esprit.Dependency.tpDependencyInjection.dto.MaintenanceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.MaintenanceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Maintenance;
import com.esprit.Dependency.tpDependencyInjection.entities.Vehicule;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.mapper.MaintenanceMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Maintenance : manipule les entités en interne et ne retourne que des DTO.
 * Injection par constructeur (recommandée par Sonar à la place de @Autowired sur champ).
 */
@Service
@Transactional
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final MaintenanceMapper maintenanceMapper;

    public MaintenanceServiceImpl(MaintenanceRepository maintenanceRepository, VehiculeRepository vehiculeRepository, MaintenanceMapper maintenanceMapper) {
        this.maintenanceRepository = maintenanceRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.maintenanceMapper = maintenanceMapper;
    }

    @Override
    public List<MaintenanceResponseDTO> findAll() {
        return maintenanceRepository.findAll().stream()
                .map(maintenanceMapper::toDto)
                .toList();
    }

    @Override
    public MaintenanceResponseDTO findById(Long id) {
        return maintenanceMapper.toDto(getEntity(id));
    }

    @Override
    public MaintenanceResponseDTO save(MaintenanceRequestDTO dto) {
        Maintenance maintenance = maintenanceMapper.toEntity(dto);
        resolveRelations(maintenance, dto);
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    public MaintenanceResponseDTO update(Long id, MaintenanceRequestDTO dto) {
        Maintenance maintenance = getEntity(id);
        maintenanceMapper.updateEntity(maintenance, dto);
        resolveRelations(maintenance, dto);
        return maintenanceMapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    public void deleteById(Long id) {
        getEntity(id);
        maintenanceRepository.deleteById(id);
    }

    @Override
    public long count() {
        return maintenanceRepository.count();
    }

    private Maintenance getEntity(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
    }

    /** Résout les relations à partir des identifiants reçus dans le DTO. */
    private void resolveRelations(Maintenance maintenance, MaintenanceRequestDTO dto) {
        maintenance.setVehicule(dto.vehiculeId() == null ? null : findVehicule(dto.vehiculeId()));
    }

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }
}
