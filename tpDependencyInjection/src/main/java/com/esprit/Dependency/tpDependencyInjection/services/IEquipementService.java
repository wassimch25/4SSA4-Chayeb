package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.EquipementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EquipementResponseDTO;

import java.util.List;

public interface IEquipementService {
    List<EquipementResponseDTO> findAll();

    EquipementResponseDTO findById(Long id);

    EquipementResponseDTO save(EquipementRequestDTO dto);

    EquipementResponseDTO update(Long id, EquipementRequestDTO dto);

    void deleteById(Long id);

    long count();
}
