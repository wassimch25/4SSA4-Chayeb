package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.dto.EquipementRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EquipementResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.services.IEquipementService;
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
 * Endpoints REST de l'entité Equipement : toutes les réponses sont des DTO.
 */
@RestController
@RequestMapping("/api/equipements")
@Validated
public class EquipementController {

    private final IEquipementService equipementService;

    public EquipementController(IEquipementService equipementService) {
        this.equipementService = equipementService;
    }

    @GetMapping
    public ResponseEntity<List<EquipementResponseDTO>> getAll() {
        return ResponseEntity.ok(equipementService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipementResponseDTO> getById(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(equipementService.findById(id));
    }

    @PostMapping
    public ResponseEntity<EquipementResponseDTO> create(@Valid @RequestBody EquipementRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipementService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipementResponseDTO> update(@PathVariable @Positive Long id,
                                                 @Valid @RequestBody EquipementRequestDTO dto) {
        return ResponseEntity.ok(equipementService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        equipementService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(equipementService.count());
    }
}
