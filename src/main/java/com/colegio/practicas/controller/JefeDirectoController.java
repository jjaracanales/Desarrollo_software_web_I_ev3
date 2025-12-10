package com.colegio.practicas.controller;

import com.colegio.practicas.model.JefeDirecto;
import com.colegio.practicas.repository.JefeDirectoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para Jefes Directos
 */
@RestController
@RequestMapping("/api/jefes-directos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class JefeDirectoController {

    private final JefeDirectoRepository jefeDirectoRepository;

    /**
     * Obtener todos los jefes directos
     */
    @GetMapping
    public ResponseEntity<List<JefeDirecto>> obtenerJefesDirectos() {
        List<JefeDirecto> jefes = jefeDirectoRepository.findAll();
        return ResponseEntity.ok(jefes);
    }

    /**
     * Obtener jefes directos por empresa
     */
    @GetMapping("/empresa/{empresaId}")
    public ResponseEntity<List<JefeDirecto>> obtenerJefesPorEmpresa(@PathVariable Long empresaId) {
        List<JefeDirecto> jefes = jefeDirectoRepository.findByEmpresaId(empresaId);
        return ResponseEntity.ok(jefes);
    }

    /**
     * Obtener jefe directo por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<JefeDirecto> obtenerJefePorId(@PathVariable Long id) {
        return jefeDirectoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
