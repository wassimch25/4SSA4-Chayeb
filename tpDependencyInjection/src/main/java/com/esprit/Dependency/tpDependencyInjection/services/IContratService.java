package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.ContratRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;

import java.util.List;

public interface IContratService {
    List<ContratResponseDTO> findAll();

    ContratResponseDTO findById(Long id);

    ContratResponseDTO save(ContratRequestDTO dto);

    ContratResponseDTO update(Long id, ContratRequestDTO dto);

    void deleteById(Long id);

    long count();
}
