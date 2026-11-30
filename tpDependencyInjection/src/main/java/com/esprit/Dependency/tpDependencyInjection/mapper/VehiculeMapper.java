package com.esprit.Dependency.tpDependencyInjection.mapper;

import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.VehiculeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Equipement;
import com.esprit.Dependency.tpDependencyInjection.entities.Maintenance;
import com.esprit.Dependency.tpDependencyInjection.entities.Vehicule;
import org.springframework.stereotype.Component;

/**
 * Mapper Vehicule : conversion Entity <-> DTO.
 */
@Component
public class VehiculeMapper {

    public VehiculeResponseDTO toDto(Vehicule e) {
        if (e == null) {
            return null;
        }
        return new VehiculeResponseDTO(
                e.getIdVehicule(),
                e.getImmatriculation(),
                e.getMarque(),
                e.getModele(),
                e.getCategorie(),
                e.getTarifJournalier(),
                e.getStatut(),
                e.getAgence() == null ? null : e.getAgence().getIdAgence(),
                e.getEquipements().stream().map(Equipement::getIdEquipement).toList(),
                e.getMaintenances().stream().map(Maintenance::getIdMaintenance).toList()
        );
    }

    public Vehicule toEntity(VehiculeRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Vehicule vehicule = new Vehicule();
        updateEntity(vehicule, dto);
        return vehicule;
    }

    /** Recopie les champs simples du DTO dans une entité existante (mise à jour). */
    public void updateEntity(Vehicule vehicule, VehiculeRequestDTO dto) {
        vehicule.setImmatriculation(dto.immatriculation());
        vehicule.setMarque(dto.marque());
        vehicule.setModele(dto.modele());
        vehicule.setCategorie(dto.categorie());
        vehicule.setTarifJournalier(dto.tarifJournalier());
        vehicule.setStatut(dto.statut());
    }
}
