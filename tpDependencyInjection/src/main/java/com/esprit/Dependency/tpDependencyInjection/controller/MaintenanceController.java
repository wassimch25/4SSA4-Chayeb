package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.dto.MaintenanceRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.MaintenanceResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.services.IMaintenanceService;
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
 * Endpoints REST de l'entité Maintenance : toutes les réponses sont des DTO.
 */
@RestController
@RequestMapping("/api/maintenances")
@Validated
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    public MaintenanceController(IMaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @GetMapping
    public ResponseEntity<List<MaintenanceResponseDTO>> getAll() {
        return ResponseEntity.ok(maintenanceService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceResponseDTO> getById(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(maintenanceService.findById(id));
    }

    @PostMapping
    public ResponseEntity<MaintenanceResponseDTO> create(@Valid @RequestBody MaintenanceRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(maintenanceService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceResponseDTO> update(@PathVariable @Positive Long id,
                                                 @Valid @RequestBody MaintenanceRequestDTO dto) {
        return ResponseEntity.ok(maintenanceService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        maintenanceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(maintenanceService.count());
    }
}
