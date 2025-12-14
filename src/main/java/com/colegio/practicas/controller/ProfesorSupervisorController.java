package com.colegio.practicas.controller;

import com.colegio.practicas.model.ProfesorSupervisor;
import com.colegio.practicas.model.Usuario;
import com.colegio.practicas.repository.ProfesorSupervisorRepository;
import com.colegio.practicas.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para Profesores Supervisores
 */
@RestController
@RequestMapping("/api/profesores")
@CrossOrigin(origins = "*")
public class ProfesorSupervisorController {

    private final ProfesorSupervisorRepository profesorRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfesorSupervisorController(ProfesorSupervisorRepository profesorRepository,
            UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.profesorRepository = profesorRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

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

    /**
     * Crear nuevo profesor supervisor
     */
    @PostMapping
    public ResponseEntity<ProfesorSupervisor> crearProfesor(@Valid @RequestBody ProfesorSupervisor profesor) {
        // Crear usuario asociado si no existe
        if (profesor.getUsuario() == null || profesor.getUsuario().getId() == null) {
            Usuario usuario = new Usuario();
            String derivedUsername = profesor.getEmail().split("@")[0];
            if (derivedUsername.length() < 3) {
                derivedUsername = derivedUsername + "user";
            }
            usuario.setUsername(derivedUsername); // Username basado en email
            usuario.setPassword(passwordEncoder.encode("password123")); // Contraseña por defecto
            usuario.setRol("PROFESOR");
            usuario.setEmail(profesor.getEmail());
            usuario.setActivo(true);
            usuario = usuarioRepository.save(usuario);
            profesor.setUsuario(usuario);
        }

        ProfesorSupervisor nuevoProfesor = profesorRepository.save(profesor);
        return new ResponseEntity<>(nuevoProfesor, HttpStatus.CREATED);
    }

    /**
     * Actualizar profesor supervisor existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProfesorSupervisor> actualizarProfesor(@PathVariable Long id,
            @Valid @RequestBody ProfesorSupervisor profesor) {
        return profesorRepository.findById(id)
                .map(profesorExistente -> {
                    profesorExistente.setNombreCompleto(profesor.getNombreCompleto());
                    profesorExistente.setEspecialidad(profesor.getEspecialidad());
                    profesorExistente.setEmail(profesor.getEmail());
                    profesorExistente.setTelefono(profesor.getTelefono());
                    profesorExistente.setDepartamento(profesor.getDepartamento());

                    ProfesorSupervisor actualizado = profesorRepository.save(profesorExistente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
