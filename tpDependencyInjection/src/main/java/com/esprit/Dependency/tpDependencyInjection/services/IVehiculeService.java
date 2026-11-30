package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;

import java.util.List;

public interface IVehiculeService {
    List<VehiculeResponseDTO> findAll();

    VehiculeResponseDTO findById(Long id);

    VehiculeResponseDTO save(VehiculeRequestDTO dto);

    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);

    void deleteById(Long id);

    long count();
}
