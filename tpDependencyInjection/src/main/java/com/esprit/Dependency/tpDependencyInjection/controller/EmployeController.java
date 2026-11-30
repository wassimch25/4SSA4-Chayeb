package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.dto.EmployeRequestDTO;
import com.esprit.Dependency.tpDependencyInjection.dto.EmployeResponseDTO;
import com.esprit.Dependency.tpDependencyInjection.services.IEmployeService;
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
 * Endpoints REST de l'entité Employe : toutes les réponses sont des DTO.
 */
@RestController
@RequestMapping("/api/employes")
@Validated
public class EmployeController {

    private final IEmployeService employeService;

    public EmployeController(IEmployeService employeService) {
        this.employeService = employeService;
    }

    @GetMapping
    public ResponseEntity<List<EmployeResponseDTO>> getAll() {
        return ResponseEntity.ok(employeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeResponseDTO> getById(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(employeService.findById(id));
    }

    @PostMapping
    public ResponseEntity<EmployeResponseDTO> create(@Valid @RequestBody EmployeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeResponseDTO> update(@PathVariable @Positive Long id,
                                                 @Valid @RequestBody EmployeRequestDTO dto) {
        return ResponseEntity.ok(employeService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        employeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(employeService.count());
    }
}
