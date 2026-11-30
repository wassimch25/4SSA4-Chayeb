package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dto.AgenceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ChiffreAffairesAgenceDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.TopClientDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.CategorieVehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Requêtes métier avancées : Keywords (méthodes dérivées) et JPQL (@Query).
 */
public interface IRechercheService {

    // ---------------- Atelier Keyword ----------------

    List<ContratResponseDTO> getContratsParClient(String nom, String prenom);

    List<ReservationResponseDTO> getReservationsClientVehiculeEntreDates(Long idClient, Long idVehicule,
                                                                         LocalDate dateMin, LocalDate dateMax);

    List<AgenceResponseDTO> getAgencesAvecContratSuperieurA(BigDecimal montant);

    // ---------------- Atelier JPQL ----------------

    List<VehiculeResponseDTO> getVehiculesDisponibles(String ville, CategorieVehicule categorie,
                                                      LocalDate dateDebut, LocalDate dateFin);

    List<ChiffreAffairesAgenceDTO> getChiffreAffairesParAgence();

    List<ContratResponseDTO> getContratsArrivantAEcheance(long heures);

    List<TopClientDTO> getTop5Clients();
}
