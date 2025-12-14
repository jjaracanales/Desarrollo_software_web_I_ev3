package com.colegio.practicas.service;

import com.colegio.practicas.dto.AuthResponse;
import com.colegio.practicas.dto.LoginRequest;
import com.colegio.practicas.model.Usuario;
import com.colegio.practicas.repository.UsuarioRepository;
import com.colegio.practicas.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio de autenticación
 */
@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthService(UsuarioRepository usuarioRepository, AuthenticationManager authenticationManager,
            JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Autenticar usuario y generar token JWT
     */
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        // Autenticar con Spring Security
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Obtener usuario de la base de datos
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Generar token JWT
        String token = jwtUtil.generateToken(usuario.getUsername(), usuario.getRol());

        return new AuthResponse(
                token,
                usuario.getUsername(),
                usuario.getRol(),
                usuario.getId(),
                usuario.getEmail());
    }

    /**
     * Obtener usuario actual del contexto de seguridad
     */
    public Usuario getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        return usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    /**
     * Verificar si el usuario actual tiene un rol específico
     */
    public boolean hasRole(String rol) {
        Usuario usuario = getCurrentUser();
        return usuario.getRol().equals(rol);
    }
}
