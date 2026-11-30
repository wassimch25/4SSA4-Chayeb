package com.esprit.Dependency.tpDependencyInjection.mapper;

import com.esprit.Dependency.tpDependencyInjection.dto.EquipementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EquipementResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Equipement;
import org.springframework.stereotype.Component;

/**
 * Mapper Equipement : conversion Entity <-> DTO.
 */
@Component
public class EquipementMapper {

    public EquipementResponseDTO toDto(Equipement e) {
        if (e == null) {
            return null;
        }
        return new EquipementResponseDTO(
                e.getIdEquipement(),
                e.getLibelle()
        );
    }

    public Equipement toEntity(EquipementRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Equipement equipement = new Equipement();
        updateEntity(equipement, dto);
        return equipement;
    }

    /** Recopie les champs simples du DTO dans une entité existante (mise à jour). */
    public void updateEntity(Equipement equipement, EquipementRequestDTO dto) {
        equipement.setLibelle(dto.libelle());
    }
}
