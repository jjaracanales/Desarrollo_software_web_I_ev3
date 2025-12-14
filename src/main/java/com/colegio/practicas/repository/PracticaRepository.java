package com.colegio.practicas.repository;

import com.colegio.practicas.model.Practica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Practica
 */
@Repository
public interface PracticaRepository extends JpaRepository<Practica, Long> {

    List<Practica> findByEstudianteId(Long estudianteId);

    List<Practica> findByProfesorSupervisorId(Long profesorId);

    List<Practica> findByEstado(String estado);

    @Query("SELECT p FROM Practica p WHERE p.estudiante.id = :estudianteId ORDER BY p.fechaCreacion DESC")
    List<Practica> findByEstudianteIdOrderByFechaCreacionDesc(Long estudianteId);

    @Query("SELECT p FROM Practica p ORDER BY p.fechaCreacion DESC")
    List<Practica> findAllOrderByFechaCreacionDesc();
}
