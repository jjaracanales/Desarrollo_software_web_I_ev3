package com.colegio.practicas.repository;

import com.colegio.practicas.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Empresa
 */
@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {

    List<Empresa> findByNombreContainingIgnoreCase(String nombre);

    Optional<Empresa> findByNombre(String nombre);

    Boolean existsByNombre(String nombre);
}
