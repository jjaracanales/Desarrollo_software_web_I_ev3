package com.colegio.practicas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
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
@Data
@NoArgsConstructor
@AllArgsConstructor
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
