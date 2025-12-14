package com.colegio.practicas.controller;

import com.colegio.practicas.model.Estudiante;
import com.colegio.practicas.model.Usuario;
import com.colegio.practicas.repository.EstudianteRepository;
import com.colegio.practicas.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para Estudiantes
 */
@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin(origins = "*")
public class EstudianteController {

    private final EstudianteRepository estudianteRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public EstudianteController(EstudianteRepository estudianteRepository, UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {
        this.estudianteRepository = estudianteRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Obtener todos los estudiantes
     */
    @GetMapping
    public ResponseEntity<List<Estudiante>> obtenerEstudiantes() {
        List<Estudiante> estudiantes = estudianteRepository.findAll();
        return ResponseEntity.ok(estudiantes);
    }

    /**
     * Obtener estudiante por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerEstudiantePorId(@PathVariable Long id) {
        return estudianteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crear nuevo estudiante
     */
    @PostMapping
    public ResponseEntity<Estudiante> crearEstudiante(@Valid @RequestBody Estudiante estudiante) {
        // Crear usuario asociado si no existe
        if (estudiante.getUsuario() == null || estudiante.getUsuario().getId() == null) {
            Usuario usuario = new Usuario();
            String derivedUsername = estudiante.getEmail().split("@")[0];
            if (derivedUsername.length() < 3) {
                derivedUsername = derivedUsername + "user";
            }
            usuario.setUsername(derivedUsername); // Username basado en email
            usuario.setPassword(passwordEncoder.encode("password123")); // Contraseña por defecto
            usuario.setRol("ESTUDIANTE");
            usuario.setEmail(estudiante.getEmail());
            usuario.setActivo(true);
            usuario = usuarioRepository.save(usuario);
            estudiante.setUsuario(usuario);
        }

        Estudiante nuevoEstudiante = estudianteRepository.save(estudiante);
        return new ResponseEntity<>(nuevoEstudiante, HttpStatus.CREATED);
    }

    /**
     * Actualizar estudiante existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarEstudiante(@PathVariable Long id,
            @Valid @RequestBody Estudiante estudiante) {
        return estudianteRepository.findById(id)
                .map(estudianteExistente -> {
                    estudianteExistente.setNombreCompleto(estudiante.getNombreCompleto());
                    estudianteExistente.setRut(estudiante.getRut());
                    estudianteExistente.setCarrera(estudiante.getCarrera());
                    estudianteExistente.setEmail(estudiante.getEmail());
                    estudianteExistente.setTelefono(estudiante.getTelefono());
                    estudianteExistente.setDireccion(estudiante.getDireccion());

                    Estudiante actualizado = estudianteRepository.save(estudianteExistente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
