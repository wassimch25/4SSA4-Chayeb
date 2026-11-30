package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.ClientRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ClientResponseDTO;

import java.util.List;

public interface IClientService {
    List<ClientResponseDTO> findAll();

    ClientResponseDTO findById(Long id);

    ClientResponseDTO save(ClientRequestDTO dto);

    ClientResponseDTO update(Long id, ClientRequestDTO dto);

    void deleteById(Long id);

    long count();
}
