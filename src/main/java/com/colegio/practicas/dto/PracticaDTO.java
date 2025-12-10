package com.colegio.practicas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO para operaciones CRUD de Práctica
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PracticaDTO {

    private Long id;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de término es obligatoria")
    private LocalDate fechaTermino;

    @NotBlank(message = "La descripción de actividades es obligatoria")
    @Size(min = 50, max = 2000, message = "La descripción debe tener entre 50 y 2000 caracteres")
    private String descripcionActividades;

    private String estado;

    @Size(max = 1000, message = "Las observaciones no pueden exceder 1000 caracteres")
    private String observaciones;

    // IDs de las relaciones
    @NotNull(message = "El ID del estudiante es obligatorio")
    private Long estudianteId;

    @NotNull(message = "El ID del jefe directo es obligatorio")
    private Long jefeDirectoId;

    @NotNull(message = "El ID del profesor supervisor es obligatorio")
    private Long profesorSupervisorId;

    // Información adicional para mostrar en el frontend
    private String estudianteNombre;
    private String estudianteRut;
    private String estudianteCarrera;

    private String jefeDirectoNombre;
    private String jefeDirectoCargo;
    private String jefeDirectoEmail;
    private String jefeDirectoTelefono;

    private Long empresaId; // ID de la empresa para edición
    private String empresaNombre;
    private String empresaDireccion;
    private String empresaTelefono;

    private String profesorNombre;
    private String profesorEmail;
    private String profesorTelefono;
}
