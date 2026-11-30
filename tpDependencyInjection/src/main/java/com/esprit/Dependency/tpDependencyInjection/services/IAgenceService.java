package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.AgenceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.AgenceResponseDTO;

import java.util.List;

public interface IAgenceService {
    List<AgenceResponseDTO> findAll();

    AgenceResponseDTO findById(Long id);

    AgenceResponseDTO save(AgenceRequestDTO dto);

    AgenceResponseDTO update(Long id, AgenceRequestDTO dto);

    void deleteById(Long id);

    long count();
}
