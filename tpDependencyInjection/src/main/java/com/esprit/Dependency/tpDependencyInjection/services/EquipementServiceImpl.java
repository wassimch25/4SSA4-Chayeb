package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.repositories.EquipementRepository;
import com.esprit.Dependency.tpDependencyInjection.dto.EquipementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EquipementResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Equipement;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.mapper.EquipementMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Equipement : manipule les entités en interne et ne retourne que des DTO.
 * Injection par constructeur (recommandée par Sonar à la place de @Autowired sur champ).
 */
@Service
@Transactional
public class EquipementServiceImpl implements IEquipementService {

    private final EquipementRepository equipementRepository;
    private final EquipementMapper equipementMapper;

    public EquipementServiceImpl(EquipementRepository equipementRepository, EquipementMapper equipementMapper) {
        this.equipementRepository = equipementRepository;
        this.equipementMapper = equipementMapper;
    }

    @Override
    public List<EquipementResponseDTO> findAll() {
        return equipementRepository.findAll().stream()
                .map(equipementMapper::toDto)
                .toList();
    }

    @Override
    public EquipementResponseDTO findById(Long id) {
        return equipementMapper.toDto(getEntity(id));
    }

    @Override
    public EquipementResponseDTO save(EquipementRequestDTO dto) {
        Equipement equipement = equipementMapper.toEntity(dto);
        return equipementMapper.toDto(equipementRepository.save(equipement));
    }

    @Override
    public EquipementResponseDTO update(Long id, EquipementRequestDTO dto) {
        Equipement equipement = getEntity(id);
        equipementMapper.updateEntity(equipement, dto);
        return equipementMapper.toDto(equipementRepository.save(equipement));
    }

    @Override
    public void deleteById(Long id) {
        getEntity(id);
        equipementRepository.deleteById(id);
    }

    @Override
    public long count() {
        return equipementRepository.count();
    }

    private Equipement getEntity(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }
}
