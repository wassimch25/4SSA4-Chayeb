package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.repositories.EmployeRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.AgenceRepository;
import com.esprit.Dependency.tpDependencyInjection.dto.EmployeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EmployeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Employe;
import com.esprit.Dependency.tpDependencyInjection.entities.Agence;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.mapper.EmployeMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Employe : manipule les entités en interne et ne retourne que des DTO.
 * Injection par constructeur (recommandée par Sonar à la place de @Autowired sur champ).
 */
@Service
@Transactional
public class EmployeServiceImpl implements IEmployeService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    public EmployeServiceImpl(EmployeRepository employeRepository, AgenceRepository agenceRepository, EmployeMapper employeMapper) {
        this.employeRepository = employeRepository;
        this.agenceRepository = agenceRepository;
        this.employeMapper = employeMapper;
    }

    @Override
    public List<EmployeResponseDTO> findAll() {
        return employeRepository.findAll().stream()
                .map(employeMapper::toDto)
                .toList();
    }

    @Override
    public EmployeResponseDTO findById(Long id) {
        return employeMapper.toDto(getEntity(id));
    }

    @Override
    public EmployeResponseDTO save(EmployeRequestDTO dto) {
        Employe employe = employeMapper.toEntity(dto);
        resolveRelations(employe, dto);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    public EmployeResponseDTO update(Long id, EmployeRequestDTO dto) {
        Employe employe = getEntity(id);
        employeMapper.updateEntity(employe, dto);
        resolveRelations(employe, dto);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    public void deleteById(Long id) {
        getEntity(id);
        employeRepository.deleteById(id);
    }

    @Override
    public long count() {
        return employeRepository.count();
    }

    private Employe getEntity(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }

    /** Résout les relations à partir des identifiants reçus dans le DTO. */
    private void resolveRelations(Employe employe, EmployeRequestDTO dto) {
        employe.setAgence(dto.agenceId() == null ? null : findAgence(dto.agenceId()));
    }

    private Agence findAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }
}
