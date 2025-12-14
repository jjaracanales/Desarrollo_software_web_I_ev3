package com.colegio.practicas.controller;

import com.colegio.practicas.model.Empresa;
import com.colegio.practicas.repository.EmpresaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para Empresas
 */
@RestController
@RequestMapping("/api/empresas")
@CrossOrigin(origins = "*")
public class EmpresaController {

    private final EmpresaRepository empresaRepository;

    public EmpresaController(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    /**
     * Obtener todas las empresas
     */
    @GetMapping
    public ResponseEntity<List<Empresa>> obtenerEmpresas() {
        List<Empresa> empresas = empresaRepository.findAll();
        return ResponseEntity.ok(empresas);
    }

    /**
     * Obtener empresa por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Empresa> obtenerEmpresaPorId(@PathVariable Long id) {
        return empresaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crear nueva empresa
     */
    @PostMapping
    public ResponseEntity<Empresa> crearEmpresa(@Valid @RequestBody Empresa empresa) {
        Empresa nuevaEmpresa = empresaRepository.save(empresa);
        return new ResponseEntity<>(nuevaEmpresa, HttpStatus.CREATED);
    }

    /**
     * Actualizar empresa existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<Empresa> actualizarEmpresa(@PathVariable Long id, @Valid @RequestBody Empresa empresa) {
        return empresaRepository.findById(id)
                .map(empresaExistente -> {
                    empresaExistente.setNombre(empresa.getNombre());
                    empresaExistente.setDireccion(empresa.getDireccion());
                    empresaExistente.setTelefono(empresa.getTelefono());
                    empresaExistente.setEmail(empresa.getEmail());
                    empresaExistente.setRubro(empresa.getRubro());
                    empresaExistente.setDescripcion(empresa.getDescripcion());

                    Empresa actualizada = empresaRepository.save(empresaExistente);
                    return ResponseEntity.ok(actualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
