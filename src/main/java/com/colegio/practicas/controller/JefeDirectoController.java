package com.colegio.practicas.controller;

import com.colegio.practicas.model.Empresa;
import com.colegio.practicas.model.JefeDirecto;
import com.colegio.practicas.repository.EmpresaRepository;
import com.colegio.practicas.repository.JefeDirectoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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
    private final EmpresaRepository empresaRepository;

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

    /**
     * Crear nuevo jefe directo
     */
    @PostMapping
    public ResponseEntity<JefeDirecto> crearJefeDirecto(@Valid @RequestBody JefeDirecto jefeDirecto) {
        // Validar que la empresa existe
        if (jefeDirecto.getEmpresa() == null || jefeDirecto.getEmpresa().getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        
        Empresa empresa = empresaRepository.findById(jefeDirecto.getEmpresa().getId())
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada"));
        
        jefeDirecto.setEmpresa(empresa);
        JefeDirecto nuevoJefe = jefeDirectoRepository.save(jefeDirecto);
        return new ResponseEntity<>(nuevoJefe, HttpStatus.CREATED);
    }
}
