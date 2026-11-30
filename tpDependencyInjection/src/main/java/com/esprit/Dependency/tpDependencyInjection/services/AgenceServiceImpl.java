package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.repositories.AgenceRepository;
import com.esprit.Dependency.tpDependencyInjection.dto.AgenceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.AgenceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Agence;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.mapper.AgenceMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Agence : manipule les entités en interne et ne retourne que des DTO.
 * Injection par constructeur (recommandée par Sonar à la place de @Autowired sur champ).
 */
@Service
@Transactional
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    public AgenceServiceImpl(AgenceRepository agenceRepository, AgenceMapper agenceMapper) {
        this.agenceRepository = agenceRepository;
        this.agenceMapper = agenceMapper;
    }

    @Override
    public List<AgenceResponseDTO> findAll() {
        return agenceRepository.findAll().stream()
                .map(agenceMapper::toDto)
                .toList();
    }

    @Override
    public AgenceResponseDTO findById(Long id) {
        return agenceMapper.toDto(getEntity(id));
    }

    @Override
    public AgenceResponseDTO save(AgenceRequestDTO dto) {
        Agence agence = agenceMapper.toEntity(dto);
        return agenceMapper.toDto(agenceRepository.save(agence));
    }

    @Override
    public AgenceResponseDTO update(Long id, AgenceRequestDTO dto) {
        Agence agence = getEntity(id);
        agenceMapper.updateEntity(agence, dto);
        return agenceMapper.toDto(agenceRepository.save(agence));
    }

    @Override
    public void deleteById(Long id) {
        getEntity(id);
        agenceRepository.deleteById(id);
    }

    @Override
    public long count() {
        return agenceRepository.count();
    }

    private Agence getEntity(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }
}
