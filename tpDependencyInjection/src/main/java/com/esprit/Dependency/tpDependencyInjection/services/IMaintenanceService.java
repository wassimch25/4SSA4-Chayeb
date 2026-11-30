package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.MaintenanceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.MaintenanceResponseDTO;

import java.util.List;

public interface IMaintenanceService {
    List<MaintenanceResponseDTO> findAll();

    MaintenanceResponseDTO findById(Long id);

    MaintenanceResponseDTO save(MaintenanceRequestDTO dto);

    MaintenanceResponseDTO update(Long id, MaintenanceRequestDTO dto);

    void deleteById(Long id);

    long count();
}
