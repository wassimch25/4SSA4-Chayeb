package com.esprit.Dependency.tpDependencyInjection.mapper;

import com.esprit.Dependency.tpDependencyInjection.dto.PaiementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.PaiementResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Paiement;
import org.springframework.stereotype.Component;

/**
 * Mapper Paiement : conversion Entity <-> DTO.
 */
@Component
public class PaiementMapper {

    public PaiementResponseDTO toDto(Paiement e) {
        if (e == null) {
            return null;
        }
        return new PaiementResponseDTO(
                e.getIdPaiement(),
                e.getMontant(),
                e.getDatePaiement(),
                e.getModePaiement(),
                e.getContrat() == null ? null : e.getContrat().getIdContrat()
        );
    }

    public Paiement toEntity(PaiementRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Paiement paiement = new Paiement();
        updateEntity(paiement, dto);
        return paiement;
    }

    /** Recopie les champs simples du DTO dans une entité existante (mise à jour). */
    public void updateEntity(Paiement paiement, PaiementRequestDTO dto) {
        paiement.setMontant(dto.montant());
        paiement.setDatePaiement(dto.datePaiement());
        paiement.setModePaiement(dto.modePaiement());
    }
}
