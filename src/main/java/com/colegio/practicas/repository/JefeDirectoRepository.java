package com.colegio.practicas.repository;

import com.colegio.practicas.model.JefeDirecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad JefeDirecto
 */
@Repository
public interface JefeDirectoRepository extends JpaRepository<JefeDirecto, Long> {

    List<JefeDirecto> findByEmpresaId(Long empresaId);

    Boolean existsByEmail(String email);
}
