package com.colegio.practicas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * DTO para operaciones CRUD de Práctica
 */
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

    // Constructores
    public PracticaDTO() {
    }

    public PracticaDTO(Long id, LocalDate fechaInicio, LocalDate fechaTermino, String descripcionActividades,
            String estado, String observaciones, Long estudianteId, Long jefeDirectoId,
            Long profesorSupervisorId, String estudianteNombre, String estudianteRut, String estudianteCarrera,
            String jefeDirectoNombre, String jefeDirectoCargo, String jefeDirectoEmail, String jefeDirectoTelefono,
            Long empresaId, String empresaNombre, String empresaDireccion, String empresaTelefono,
            String profesorNombre, String profesorEmail, String profesorTelefono) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaTermino = fechaTermino;
        this.descripcionActividades = descripcionActividades;
        this.estado = estado;
        this.observaciones = observaciones;
        this.estudianteId = estudianteId;
        this.jefeDirectoId = jefeDirectoId;
        this.profesorSupervisorId = profesorSupervisorId;
        this.estudianteNombre = estudianteNombre;
        this.estudianteRut = estudianteRut;
        this.estudianteCarrera = estudianteCarrera;
        this.jefeDirectoNombre = jefeDirectoNombre;
        this.jefeDirectoCargo = jefeDirectoCargo;
        this.jefeDirectoEmail = jefeDirectoEmail;
        this.jefeDirectoTelefono = jefeDirectoTelefono;
        this.empresaId = empresaId;
        this.empresaNombre = empresaNombre;
        this.empresaDireccion = empresaDireccion;
        this.empresaTelefono = empresaTelefono;
        this.profesorNombre = profesorNombre;
        this.profesorEmail = profesorEmail;
        this.profesorTelefono = profesorTelefono;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaTermino() {
        return fechaTermino;
    }

    public void setFechaTermino(LocalDate fechaTermino) {
        this.fechaTermino = fechaTermino;
    }

    public String getDescripcionActividades() {
        return descripcionActividades;
    }

    public void setDescripcionActividades(String descripcionActividades) {
        this.descripcionActividades = descripcionActividades;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public Long getJefeDirectoId() {
        return jefeDirectoId;
    }

    public void setJefeDirectoId(Long jefeDirectoId) {
        this.jefeDirectoId = jefeDirectoId;
    }

    public Long getProfesorSupervisorId() {
        return profesorSupervisorId;
    }

    public void setProfesorSupervisorId(Long profesorSupervisorId) {
        this.profesorSupervisorId = profesorSupervisorId;
    }

    public String getEstudianteNombre() {
        return estudianteNombre;
    }

    public void setEstudianteNombre(String estudianteNombre) {
        this.estudianteNombre = estudianteNombre;
    }

    public String getEstudianteRut() {
        return estudianteRut;
    }

    public void setEstudianteRut(String estudianteRut) {
        this.estudianteRut = estudianteRut;
    }

    public String getEstudianteCarrera() {
        return estudianteCarrera;
    }

    public void setEstudianteCarrera(String estudianteCarrera) {
        this.estudianteCarrera = estudianteCarrera;
    }

    public String getJefeDirectoNombre() {
        return jefeDirectoNombre;
    }

    public void setJefeDirectoNombre(String jefeDirectoNombre) {
        this.jefeDirectoNombre = jefeDirectoNombre;
    }

    public String getJefeDirectoCargo() {
        return jefeDirectoCargo;
    }

    public void setJefeDirectoCargo(String jefeDirectoCargo) {
        this.jefeDirectoCargo = jefeDirectoCargo;
    }

    public String getJefeDirectoEmail() {
        return jefeDirectoEmail;
    }

    public void setJefeDirectoEmail(String jefeDirectoEmail) {
        this.jefeDirectoEmail = jefeDirectoEmail;
    }

    public String getJefeDirectoTelefono() {
        return jefeDirectoTelefono;
    }

    public void setJefeDirectoTelefono(String jefeDirectoTelefono) {
        this.jefeDirectoTelefono = jefeDirectoTelefono;
    }

    public Long getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(Long empresaId) {
        this.empresaId = empresaId;
    }

    public String getEmpresaNombre() {
        return empresaNombre;
    }

    public void setEmpresaNombre(String empresaNombre) {
        this.empresaNombre = empresaNombre;
    }

    public String getEmpresaDireccion() {
        return empresaDireccion;
    }

    public void setEmpresaDireccion(String empresaDireccion) {
        this.empresaDireccion = empresaDireccion;
    }

    public String getEmpresaTelefono() {
        return empresaTelefono;
    }

    public void setEmpresaTelefono(String empresaTelefono) {
        this.empresaTelefono = empresaTelefono;
    }

    public String getProfesorNombre() {
        return profesorNombre;
    }

    public void setProfesorNombre(String profesorNombre) {
        this.profesorNombre = profesorNombre;
    }

    public String getProfesorEmail() {
        return profesorEmail;
    }

    public void setProfesorEmail(String profesorEmail) {
        this.profesorEmail = profesorEmail;
    }

    public String getProfesorTelefono() {
        return profesorTelefono;
    }

    public void setProfesorTelefono(String profesorTelefono) {
        this.profesorTelefono = profesorTelefono;
    }
}
