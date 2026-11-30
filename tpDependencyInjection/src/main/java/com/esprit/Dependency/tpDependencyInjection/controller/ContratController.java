package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.dto.ContratRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.ContratResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.services.IContratService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoints REST de l'entité Contrat : toutes les réponses sont des DTO.
 */
@RestController
@RequestMapping("/api/contrats")
@Validated
public class ContratController {

    private final IContratService contratService;

    public ContratController(IContratService contratService) {
        this.contratService = contratService;
    }

    @GetMapping
    public ResponseEntity<List<ContratResponseDTO>> getAll() {
        return ResponseEntity.ok(contratService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContratResponseDTO> getById(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(contratService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ContratResponseDTO> create(@Valid @RequestBody ContratRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contratService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContratResponseDTO> update(@PathVariable @Positive Long id,
                                                 @Valid @RequestBody ContratRequestDTO dto) {
        return ResponseEntity.ok(contratService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        contratService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(contratService.count());
    }
}
