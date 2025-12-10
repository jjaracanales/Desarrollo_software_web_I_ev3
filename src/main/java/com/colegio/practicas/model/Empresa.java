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
 * Entidad Empresa
 */
@Entity
@Table(name = "empresas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Size(max = 150, message = "El nombre no puede exceder 150 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre;

    @NotBlank(message = "La dirección es obligatoria")
    @Column(nullable = false, length = 500)
    private String direccion;

    @Pattern(regexp = "^\\+?[0-9]{8,15}$", message = "El teléfono debe ser válido")
    @Column(nullable = false)
    private String telefono;

    @Email(message = "El email debe ser válido")
    private String email;

    @Size(max = 100, message = "El rubro no puede exceder 100 caracteres")
    private String rubro;

    @Column(length = 1000)
    private String descripcion;

    // Relación con Jefes Directos
    @OneToMany(mappedBy = "empresa", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<JefeDirecto> jefesDirectos = new ArrayList<>();
}
