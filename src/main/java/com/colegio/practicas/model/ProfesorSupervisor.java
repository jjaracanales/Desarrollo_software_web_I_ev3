package com.colegio.practicas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Profesor Supervisor
 */
@Entity
@Table(name = "profesores_supervisores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfesorSupervisor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre completo es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    @Column(nullable = false)
    private String nombreCompleto;

    @Size(max = 100, message = "La especialidad no puede exceder 100 caracteres")
    private String especialidad;

    @Email(message = "El email debe ser válido")
    @Column(nullable = false, unique = true)
    private String email;

    @Pattern(regexp = "^\\+?[0-9]{8,15}$", message = "El teléfono debe ser válido")
    private String telefono;

    @Size(max = 100, message = "El departamento no puede exceder 100 caracteres")
    private String departamento;

    // Relación con Usuario
    @OneToOne
    @JoinColumn(name = "usuario_id")
    @JsonIgnore
    private Usuario usuario;

    // Relación con Prácticas
    @OneToMany(mappedBy = "profesorSupervisor", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Practica> practicas = new ArrayList<>();
}
