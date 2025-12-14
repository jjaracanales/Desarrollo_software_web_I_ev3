package com.colegio.practicas.controller;

import com.colegio.practicas.dto.PracticaDTO;
import com.colegio.practicas.service.PracticaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para Prácticas
 */
@RestController
@RequestMapping("/api/practicas")
@CrossOrigin(origins = "*")
public class PracticaController {

    private final PracticaService practicaService;

    public PracticaController(PracticaService practicaService) {
        this.practicaService = practicaService;
    }

    /**
     * Crear nueva práctica
     */
    @PostMapping
    public ResponseEntity<PracticaDTO> crearPractica(@Valid @RequestBody PracticaDTO dto) {
        PracticaDTO nuevaPractica = practicaService.crearPractica(dto);
        return new ResponseEntity<>(nuevaPractica, HttpStatus.CREATED);
    }

    /**
     * Obtener todas las prácticas (filtradas por rol)
     */
    @GetMapping
    public ResponseEntity<List<PracticaDTO>> obtenerPracticas() {
        List<PracticaDTO> practicas = practicaService.obtenerPracticas();
        return ResponseEntity.ok(practicas);
    }

    /**
     * Obtener práctica por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<PracticaDTO> obtenerPracticaPorId(@PathVariable Long id) {
        PracticaDTO practica = practicaService.obtenerPracticaPorId(id);
        return ResponseEntity.ok(practica);
    }

    /**
     * Actualizar práctica (solo profesores)
     */
    @PutMapping("/{id}")
    public ResponseEntity<PracticaDTO> actualizarPractica(
            @PathVariable Long id,
            @Valid @RequestBody PracticaDTO dto) {
        PracticaDTO practicaActualizada = practicaService.actualizarPractica(id, dto);
        return ResponseEntity.ok(practicaActualizada);
    }

    /**
     * Eliminar práctica (solo profesores)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPractica(@PathVariable Long id) {
        practicaService.eliminarPractica(id);
        return ResponseEntity.noContent().build();
    }
}
