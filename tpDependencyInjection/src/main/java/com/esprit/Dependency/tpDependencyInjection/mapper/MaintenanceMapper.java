package com.esprit.Dependency.tpDependencyInjection.mapper;

import com.esprit.Dependency.tpDependencyInjection.dto.MaintenanceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.MaintenanceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Maintenance;
import org.springframework.stereotype.Component;

/**
 * Mapper Maintenance : conversion Entity <-> DTO.
 */
@Component
public class MaintenanceMapper {

    public MaintenanceResponseDTO toDto(Maintenance e) {
        if (e == null) {
            return null;
        }
        return new MaintenanceResponseDTO(
                e.getIdMaintenance(),
                e.getDateDebut(),
                e.getDateFin(),
                e.getDescription(),
                e.getVehicule() == null ? null : e.getVehicule().getIdVehicule()
        );
    }

    public Maintenance toEntity(MaintenanceRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Maintenance maintenance = new Maintenance();
        updateEntity(maintenance, dto);
        return maintenance;
    }

    /** Recopie les champs simples du DTO dans une entité existante (mise à jour). */
    public void updateEntity(Maintenance maintenance, MaintenanceRequestDTO dto) {
        maintenance.setDateDebut(dto.dateDebut());
        maintenance.setDateFin(dto.dateFin());
        maintenance.setDescription(dto.description());
    }
}
