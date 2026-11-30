package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationWithContratRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;

import java.time.LocalDate;

/**
 * Atelier 7 : services d'affectation entre entités (Spring Data JPA).
 * Toutes les réponses sont des DTO.
 */
public interface IAffectationService {

    ReservationResponseDTO affecterReservationAClient(Long idReservation, String nom, String prenom);

    VehiculeResponseDTO affecterVehiculeAEquipement(Long idVehicule, Long idEquipement);

    VehiculeResponseDTO affecterMaintenanceAvehicule(String description, String immatriculation);

    ContratResponseDTO affecterContratAReservation(LocalDate dateSignature, LocalDate dateDebut, LocalDate dateFin);

    ReservationResponseDTO creerReservationEtContratAssocie(ReservationWithContratRequestDTO requestDTO);
}
