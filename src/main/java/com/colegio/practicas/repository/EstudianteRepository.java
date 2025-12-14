package com.colegio.practicas.repository;

import com.colegio.practicas.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad Estudiante
 */
@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    
    Optional<Estudiante> findByRut(String rut);
    
    Optional<Estudiante> findByUsuarioId(Long usuarioId);
    
    Boolean existsByRut(String rut);
    
    Boolean existsByEmail(String email);
}
