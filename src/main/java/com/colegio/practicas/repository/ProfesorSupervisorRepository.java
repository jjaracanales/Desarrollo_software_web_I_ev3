package com.colegio.practicas.repository;

import com.colegio.practicas.model.ProfesorSupervisor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad ProfesorSupervisor
 */
@Repository
public interface ProfesorSupervisorRepository extends JpaRepository<ProfesorSupervisor, Long> {

    Optional<ProfesorSupervisor> findByUsuarioId(Long usuarioId);

    Optional<ProfesorSupervisor> findByEmail(String email);

    Boolean existsByEmail(String email);
}
