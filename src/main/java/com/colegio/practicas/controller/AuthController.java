package com.colegio.practicas.controller;

import com.colegio.practicas.dto.AuthResponse;
import com.colegio.practicas.dto.LoginRequest;
import com.colegio.practicas.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para autenticación
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Endpoint de login
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    /**
     * Endpoint para obtener información del usuario actual
     */
    @GetMapping("/me")
    public ResponseEntity<AuthResponse> getCurrentUser() {
        var usuario = authService.getCurrentUser();
        AuthResponse response = new AuthResponse(
                null, // No devolvemos el token aquí
                usuario.getUsername(),
                usuario.getRol(),
                usuario.getId(),
                usuario.getEmail());
        return ResponseEntity.ok(response);
    }
}
