package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.repositories.VehiculeRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.AgenceRepository;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Vehicule;
import com.esprit.Dependency.tpDependencyInjection.entities.Agence;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.mapper.VehiculeMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Vehicule : manipule les entités en interne et ne retourne que des DTO.
 * Injection par constructeur (recommandée par Sonar à la place de @Autowired sur champ).
 */
@Service
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeServiceImpl(VehiculeRepository vehiculeRepository, AgenceRepository agenceRepository, VehiculeMapper vehiculeMapper) {
        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.vehiculeMapper = vehiculeMapper;
    }

    @Override
    public List<VehiculeResponseDTO> findAll() {
        return vehiculeRepository.findAll().stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    public VehiculeResponseDTO findById(Long id) {
        return vehiculeMapper.toDto(getEntity(id));
    }

    @Override
    public VehiculeResponseDTO save(VehiculeRequestDTO dto) {
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        resolveRelations(vehicule, dto);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto) {
        Vehicule vehicule = getEntity(id);
        vehiculeMapper.updateEntity(vehicule, dto);
        resolveRelations(vehicule, dto);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public void deleteById(Long id) {
        getEntity(id);
        vehiculeRepository.deleteById(id);
    }

    @Override
    public long count() {
        return vehiculeRepository.count();
    }

    private Vehicule getEntity(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    /** Résout les relations à partir des identifiants reçus dans le DTO. */
    private void resolveRelations(Vehicule vehicule, VehiculeRequestDTO dto) {
        vehicule.setAgence(dto.agenceId() == null ? null : findAgence(dto.agenceId()));
    }

    private Agence findAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }
}
