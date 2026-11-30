package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.ReservationRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;

import java.util.List;

public interface IReservationService {
    List<ReservationResponseDTO> findAll();

    ReservationResponseDTO findById(Long id);

    ReservationResponseDTO save(ReservationRequestDTO dto);

    ReservationResponseDTO update(Long id, ReservationRequestDTO dto);

    void deleteById(Long id);

    long count();
}
