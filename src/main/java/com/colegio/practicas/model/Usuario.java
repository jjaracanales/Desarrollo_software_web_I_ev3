package com.colegio.practicas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad Usuario para autenticación y autorización
 */
@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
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
}
