package com.colegio.practicas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad principal Practica Profesional
 */
@Entity
@Table(name = "practicas")
@EntityListeners(AuditingEntityListener.class)
public class Practica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha de inicio es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de término es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaTermino;

    @NotBlank(message = "La descripción de actividades es obligatoria")
    @Size(min = 50, max = 2000, message = "La descripción debe tener entre 50 y 2000 caracteres")
    @Column(nullable = false, length = 2000)
    private String descripcionActividades;

    @Column(nullable = false)
    private String estado = "PENDIENTE"; // PENDIENTE, EN_CURSO, FINALIZADA, CANCELADA

    @Column(length = 1000)
    private String observaciones;

    // Relación con Estudiante
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    // Relación con Jefe Directo
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jefe_directo_id", nullable = false)
    private JefeDirecto jefeDirecto;

    // Relación con Profesor Supervisor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profesor_supervisor_id", nullable = false)
    private ProfesorSupervisor profesorSupervisor;

    // Auditoría
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime fechaModificacion;

    // Constructores
    public Practica() {
    }

    public Practica(Long id, LocalDate fechaInicio, LocalDate fechaTermino, String descripcionActividades,
            String estado, String observaciones, Estudiante estudiante, JefeDirecto jefeDirecto,
            ProfesorSupervisor profesorSupervisor, LocalDateTime fechaCreacion, LocalDateTime fechaModificacion) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaTermino = fechaTermino;
        this.descripcionActividades = descripcionActividades;
        this.estado = estado;
        this.observaciones = observaciones;
        this.estudiante = estudiante;
        this.jefeDirecto = jefeDirecto;
        this.profesorSupervisor = profesorSupervisor;
        this.fechaCreacion = fechaCreacion;
        this.fechaModificacion = fechaModificacion;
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

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public JefeDirecto getJefeDirecto() {
        return jefeDirecto;
    }

    public void setJefeDirecto(JefeDirecto jefeDirecto) {
        this.jefeDirecto = jefeDirecto;
    }

    public ProfesorSupervisor getProfesorSupervisor() {
        return profesorSupervisor;
    }

    public void setProfesorSupervisor(ProfesorSupervisor profesorSupervisor) {
        this.profesorSupervisor = profesorSupervisor;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(LocalDateTime fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    // Validación personalizada
    @PrePersist
    @PreUpdate
    private void validarFechas() {
        if (fechaInicio != null && fechaTermino != null) {
            if (fechaTermino.isBefore(fechaInicio)) {
                throw new IllegalArgumentException("La fecha de término debe ser posterior a la fecha de inicio");
            }
        }
    }
}
