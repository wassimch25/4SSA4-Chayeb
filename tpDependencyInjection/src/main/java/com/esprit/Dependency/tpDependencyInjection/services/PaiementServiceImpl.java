package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.repositories.PaiementRepository;
import com.esprit.Dependency.tpDependencyInjection.repositories.ContratRepository;
import com.esprit.Dependency.tpDependencyInjection.dto.PaiementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.PaiementResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Paiement;
import com.esprit.Dependency.tpDependencyInjection.entities.Contrat;
import com.esprit.Dependency.tpDependencyInjection.exception.ResourceNotFoundException;
import com.esprit.Dependency.tpDependencyInjection.mapper.PaiementMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Paiement : manipule les entités en interne et ne retourne que des DTO.
 * Injection par constructeur (recommandée par Sonar à la place de @Autowired sur champ).
 */
@Service
@Transactional
public class PaiementServiceImpl implements IPaiementService {

    private final PaiementRepository paiementRepository;
    private final ContratRepository contratRepository;
    private final PaiementMapper paiementMapper;

    public PaiementServiceImpl(PaiementRepository paiementRepository, ContratRepository contratRepository, PaiementMapper paiementMapper) {
        this.paiementRepository = paiementRepository;
        this.contratRepository = contratRepository;
        this.paiementMapper = paiementMapper;
    }

    @Override
    public List<PaiementResponseDTO> findAll() {
        return paiementRepository.findAll().stream()
                .map(paiementMapper::toDto)
                .toList();
    }

    @Override
    public PaiementResponseDTO findById(Long id) {
        return paiementMapper.toDto(getEntity(id));
    }

    @Override
    public PaiementResponseDTO save(PaiementRequestDTO dto) {
        Paiement paiement = paiementMapper.toEntity(dto);
        resolveRelations(paiement, dto);
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    @Override
    public PaiementResponseDTO update(Long id, PaiementRequestDTO dto) {
        Paiement paiement = getEntity(id);
        paiementMapper.updateEntity(paiement, dto);
        resolveRelations(paiement, dto);
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    @Override
    public void deleteById(Long id) {
        getEntity(id);
        paiementRepository.deleteById(id);
    }

    @Override
    public long count() {
        return paiementRepository.count();
    }

    private Paiement getEntity(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement", id));
    }

    /** Résout les relations à partir des identifiants reçus dans le DTO. */
    private void resolveRelations(Paiement paiement, PaiementRequestDTO dto) {
        paiement.setContrat(dto.contratId() == null ? null : findContrat(dto.contratId()));
    }

    private Contrat findContrat(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
    }
}
