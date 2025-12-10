package com.colegio.practicas.controller;

import com.colegio.practicas.model.ProfesorSupervisor;
import com.colegio.practicas.repository.ProfesorSupervisorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para Profesores Supervisores
 */
@RestController
@RequestMapping("/api/profesores")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProfesorSupervisorController {

    private final ProfesorSupervisorRepository profesorRepository;

    /**
     * Obtener todos los profesores supervisores
     */
    @GetMapping
    public ResponseEntity<List<ProfesorSupervisor>> obtenerProfesores() {
        List<ProfesorSupervisor> profesores = profesorRepository.findAll();
        return ResponseEntity.ok(profesores);
    }

    /**
     * Obtener profesor por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProfesorSupervisor> obtenerProfesorPorId(@PathVariable Long id) {
        return profesorRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
