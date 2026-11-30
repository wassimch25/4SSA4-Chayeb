package com.esprit.Dependency.tpDependencyInjection.mapper;

import com.esprit.Dependency.tpDependencyInjection.dto.EmployeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EmployeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Employe;
import org.springframework.stereotype.Component;

/**
 * Mapper Employe : conversion Entity <-> DTO.
 */
@Component
public class EmployeMapper {

    public EmployeResponseDTO toDto(Employe e) {
        if (e == null) {
            return null;
        }
        return new EmployeResponseDTO(
                e.getIdEmploye(),
                e.getNom(),
                e.getPrenom(),
                e.getRole(),
                e.getAgence() == null ? null : e.getAgence().getIdAgence(),
                e.getAgence() == null ? null : e.getAgence().getNom()
        );
    }

    public Employe toEntity(EmployeRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Employe employe = new Employe();
        updateEntity(employe, dto);
        return employe;
    }

    /** Recopie les champs simples du DTO dans une entité existante (mise à jour). */
    public void updateEntity(Employe employe, EmployeRequestDTO dto) {
        employe.setNom(dto.nom());
        employe.setPrenom(dto.prenom());
        employe.setRole(dto.role());
    }
}
