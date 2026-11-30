package com.esprit.Dependency.tpDependencyInjection.mapper;

import com.esprit.Dependency.tpDependencyInjection.dto.AgenceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.AgenceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Agence;
import org.springframework.stereotype.Component;

/**
 * Mapper Agence : conversion Entity <-> DTO.
 */
@Component
public class AgenceMapper {

    public AgenceResponseDTO toDto(Agence e) {
        if (e == null) {
            return null;
        }
        return new AgenceResponseDTO(
                e.getIdAgence(),
                e.getNom(),
                e.getVille(),
                e.getAdresse(),
                e.getTelephone()
        );
    }

    public Agence toEntity(AgenceRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Agence agence = new Agence();
        updateEntity(agence, dto);
        return agence;
    }

    /** Recopie les champs simples du DTO dans une entité existante (mise à jour). */
    public void updateEntity(Agence agence, AgenceRequestDTO dto) {
        agence.setNom(dto.nom());
        agence.setVille(dto.ville());
        agence.setAdresse(dto.adresse());
        agence.setTelephone(dto.telephone());
    }
}
