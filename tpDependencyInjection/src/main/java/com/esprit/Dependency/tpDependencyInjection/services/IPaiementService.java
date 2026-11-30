package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.PaiementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.PaiementResponseDTO;

import java.util.List;

public interface IPaiementService {
    List<PaiementResponseDTO> findAll();

    PaiementResponseDTO findById(Long id);

    PaiementResponseDTO save(PaiementRequestDTO dto);

    PaiementResponseDTO update(Long id, PaiementRequestDTO dto);

    void deleteById(Long id);

    long count();
}
