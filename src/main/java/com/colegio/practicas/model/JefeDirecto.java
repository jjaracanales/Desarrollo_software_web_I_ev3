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
 * Entidad Jefe Directo (supervisor en la empresa)
 */
@Entity
@Table(name = "jefes_directos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JefeDirecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre completo es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    @Column(nullable = false)
    private String nombreCompleto;

    @NotBlank(message = "El cargo es obligatorio")
    @Size(max = 100, message = "El cargo no puede exceder 100 caracteres")
    @Column(nullable = false)
    private String cargo;

    @Email(message = "El email debe ser válido")
    @Column(nullable = false)
    private String email;

    @Pattern(regexp = "^\\+?[0-9]{8,15}$", message = "El teléfono debe ser válido")
    @Column(nullable = false)
    private String telefono;

    // Relación con Empresa
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", nullable = false)
    @JsonIgnore
    private Empresa empresa;

    // Relación con Prácticas
    @OneToMany(mappedBy = "jefeDirecto", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Practica> practicas = new ArrayList<>();
}
