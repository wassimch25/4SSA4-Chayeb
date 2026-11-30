package com.esprit.Dependency.tpDependencyInjection.mapper;

import com.esprit.Dependency.tpDependencyInjection.dto.ReservationRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ReservationResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Reservation;
import org.springframework.stereotype.Component;

/**
 * Mapper Reservation : conversion Entity <-> DTO.
 */
@Component
public class ReservationMapper {

    public ReservationResponseDTO toDto(Reservation e) {
        if (e == null) {
            return null;
        }
        return new ReservationResponseDTO(
                e.getIdReservation(),
                e.getDateDebut(),
                e.getDateFin(),
                e.getStatut(),
                e.getClient() == null ? null : e.getClient().getIdClient(),
                e.getVehicule() == null ? null : e.getVehicule().getIdVehicule(),
                e.getContrat() == null ? null : e.getContrat().getIdContrat()
        );
    }

    public Reservation toEntity(ReservationRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Reservation reservation = new Reservation();
        updateEntity(reservation, dto);
        return reservation;
    }

    /** Recopie les champs simples du DTO dans une entité existante (mise à jour). */
    public void updateEntity(Reservation reservation, ReservationRequestDTO dto) {
        reservation.setDateDebut(dto.dateDebut());
        reservation.setDateFin(dto.dateFin());
        reservation.setStatut(dto.statut());
    }
}
