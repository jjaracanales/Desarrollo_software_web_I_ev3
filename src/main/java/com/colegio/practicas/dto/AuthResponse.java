package com.colegio.practicas.dto;

/**
 * DTO para respuestas de autenticación
 */
public class AuthResponse {
    private String token;
    private String username;
    private String rol;
    private Long userId;
    private String email;

    public AuthResponse() {
    }

    public AuthResponse(String token, String username, String rol, Long userId, String email) {
        this.token = token;
        this.username = username;
        this.rol = rol;
        this.userId = userId;
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
