package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.EmployeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EmployeResponseDTO;

import java.util.List;

public interface IEmployeService {
    List<EmployeResponseDTO> findAll();

    EmployeResponseDTO findById(Long id);

    EmployeResponseDTO save(EmployeRequestDTO dto);

    EmployeResponseDTO update(Long id, EmployeRequestDTO dto);

    void deleteById(Long id);

    long count();
}
