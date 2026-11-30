package com.esprit.Dependency.tpDependencyInjection.mapper;

import com.esprit.Dependency.tpDependencyInjection.dto.ContratRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Contrat;
import org.springframework.stereotype.Component;

/**
 * Mapper Contrat : conversion Entity <-> DTO.
 */
@Component
public class ContratMapper {

    public ContratResponseDTO toDto(Contrat e) {
        if (e == null) {
            return null;
        }
        return new ContratResponseDTO(
                e.getIdContrat(),
                e.getDateSignature(),
                e.getMontantTotal(),
                e.isValide(),
                e.getReservation() == null ? null : e.getReservation().getIdReservation()
        );
    }

    public Contrat toEntity(ContratRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Contrat contrat = new Contrat();
        updateEntity(contrat, dto);
        return contrat;
    }

    /** Recopie les champs simples du DTO dans une entité existante (mise à jour). */
    public void updateEntity(Contrat contrat, ContratRequestDTO dto) {
        contrat.setDateSignature(dto.dateSignature());
        contrat.setMontantTotal(dto.montantTotal());
        contrat.setValide(dto.valide());
    }
}
