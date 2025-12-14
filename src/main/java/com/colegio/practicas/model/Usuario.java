package com.colegio.practicas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Entidad Usuario para autenticación y autorización
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre de usuario debe tener entre 3 y 50 caracteres")
    @Column(unique = true, nullable = false)
    private String username;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    @Column(nullable = false)
    private String password;

    @NotBlank(message = "El rol es obligatorio")
    @Column(nullable = false)
    private String rol; // ESTUDIANTE o PROFESOR

    @Email(message = "El email debe ser válido")
    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private Boolean activo = true;

    // Relación con Estudiante (si el rol es ESTUDIANTE)
    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Estudiante estudiante;

    // Relación con ProfesorSupervisor (si el rol es PROFESOR)
    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    private ProfesorSupervisor profesorSupervisor;

    // Constructores
    public Usuario() {
    }

    public Usuario(Long id, String username, String password, String rol, String email, Boolean activo,
            Estudiante estudiante, ProfesorSupervisor profesorSupervisor) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.email = email;
        this.activo = activo;
        this.estudiante = estudiante;
        this.profesorSupervisor = profesorSupervisor;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public ProfesorSupervisor getProfesorSupervisor() {
        return profesorSupervisor;
    }

    public void setProfesorSupervisor(ProfesorSupervisor profesorSupervisor) {
        this.profesorSupervisor = profesorSupervisor;
    }
}
