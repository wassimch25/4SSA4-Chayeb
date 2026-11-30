package com.esprit.Dependency.tpDependencyInjection.mapper;

import com.esprit.Dependency.tpDependencyInjection.dto.ClientRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ClientResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.entities.Client;
import org.springframework.stereotype.Component;

/**
 * Mapper Client : conversion Entity <-> DTO.
 */
@Component
public class ClientMapper {

    public ClientResponseDTO toDto(Client e) {
        if (e == null) {
            return null;
        }
        return new ClientResponseDTO(
                e.getIdClient(),
                e.getNom(),
                e.getPrenom(),
                e.getEmail(),
                e.getTelephone(),
                e.getDateInscription()
        );
    }

    public Client toEntity(ClientRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Client client = new Client();
        updateEntity(client, dto);
        return client;
    }

    /** Recopie les champs simples du DTO dans une entité existante (mise à jour). */
    public void updateEntity(Client client, ClientRequestDTO dto) {
        client.setNom(dto.nom());
        client.setPrenom(dto.prenom());
        client.setEmail(dto.email());
        client.setTelephone(dto.telephone());
        client.setNumPermis(dto.numPermis());
        client.setDateInscription(dto.dateInscription());
    }
}
