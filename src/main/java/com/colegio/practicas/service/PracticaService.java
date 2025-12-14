package com.colegio.practicas.service;

import com.colegio.practicas.dto.PracticaDTO;
import com.colegio.practicas.exception.ResourceNotFoundException;
import com.colegio.practicas.model.*;
import com.colegio.practicas.repository.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de lógica de negocio para Prácticas
 */
@Service
public class PracticaService {

    private final PracticaRepository practicaRepository;
    private final EstudianteRepository estudianteRepository;
    private final JefeDirectoRepository jefeDirectoRepository;
    private final ProfesorSupervisorRepository profesorSupervisorRepository;
    private final AuthService authService;

    public PracticaService(PracticaRepository practicaRepository, EstudianteRepository estudianteRepository,
            JefeDirectoRepository jefeDirectoRepository, ProfesorSupervisorRepository profesorSupervisorRepository,
            AuthService authService) {
        this.practicaRepository = practicaRepository;
        this.estudianteRepository = estudianteRepository;
        this.jefeDirectoRepository = jefeDirectoRepository;
        this.profesorSupervisorRepository = profesorSupervisorRepository;
        this.authService = authService;
    }

    /**
     * Crear nueva práctica
     * Estudiantes y profesores pueden crear
     */
    @Transactional
    public PracticaDTO crearPractica(PracticaDTO dto) {
        Usuario currentUser = authService.getCurrentUser();

        // Validar que si es estudiante, solo pueda crear su propia práctica
        if ("ESTUDIANTE".equals(currentUser.getRol())) {
            Estudiante estudiante = estudianteRepository.findByUsuarioId(currentUser.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado"));

            if (!estudiante.getId().equals(dto.getEstudianteId())) {
                throw new AccessDeniedException("Solo puede crear prácticas para usted mismo");
            }
        }

        Practica practica = convertirDTOaEntidad(dto);
        practica = practicaRepository.save(practica);

        return convertirEntidadaDTO(practica);
    }

    /**
     * Obtener todas las prácticas según el rol del usuario
     * Estudiantes ven solo las suyas, profesores ven todas
     */
    @Transactional(readOnly = true)
    public List<PracticaDTO> obtenerPracticas() {
        Usuario currentUser = authService.getCurrentUser();
        List<Practica> practicas;

        if ("ESTUDIANTE".equals(currentUser.getRol())) {
            // Estudiante solo ve sus prácticas
            Estudiante estudiante = estudianteRepository.findByUsuarioId(currentUser.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado"));
            practicas = practicaRepository.findByEstudianteIdOrderByFechaCreacionDesc(estudiante.getId());
        } else {
            // Profesor ve todas las prácticas
            practicas = practicaRepository.findAllOrderByFechaCreacionDesc();
        }

        return practicas.stream()
                .map(this::convertirEntidadaDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtener práctica por ID
     */
    @Transactional(readOnly = true)
    public PracticaDTO obtenerPracticaPorId(Long id) {
        Practica practica = practicaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Práctica", "id", id));

        Usuario currentUser = authService.getCurrentUser();

        // Validar permisos: estudiante solo puede ver sus prácticas
        if ("ESTUDIANTE".equals(currentUser.getRol())) {
            Estudiante estudiante = estudianteRepository.findByUsuarioId(currentUser.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado"));

            if (!practica.getEstudiante().getId().equals(estudiante.getId())) {
                throw new AccessDeniedException("No tiene permisos para ver esta práctica");
            }
        }

        return convertirEntidadaDTO(practica);
    }

    /**
     * Actualizar práctica (solo profesores)
     */
    @Transactional
    public PracticaDTO actualizarPractica(Long id, PracticaDTO dto) {
        Usuario currentUser = authService.getCurrentUser();

        // Solo profesores pueden actualizar
        if (!"PROFESOR".equals(currentUser.getRol())) {
            throw new AccessDeniedException("Solo los profesores pueden actualizar prácticas");
        }

        Practica practica = practicaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Práctica", "id", id));

        // Actualizar campos
        practica.setFechaInicio(dto.getFechaInicio());
        practica.setFechaTermino(dto.getFechaTermino());
        practica.setDescripcionActividades(dto.getDescripcionActividades());
        practica.setEstado(dto.getEstado() != null ? dto.getEstado() : "PENDIENTE");
        practica.setObservaciones(dto.getObservaciones());

        // Actualizar relaciones si cambiaron
        if (!practica.getEstudiante().getId().equals(dto.getEstudianteId())) {
            Estudiante estudiante = estudianteRepository.findById(dto.getEstudianteId())
                    .orElseThrow(() -> new ResourceNotFoundException("Estudiante", "id", dto.getEstudianteId()));
            practica.setEstudiante(estudiante);
        }

        if (!practica.getJefeDirecto().getId().equals(dto.getJefeDirectoId())) {
            JefeDirecto jefeDirecto = jefeDirectoRepository.findById(dto.getJefeDirectoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Jefe Directo", "id", dto.getJefeDirectoId()));
            practica.setJefeDirecto(jefeDirecto);
        }

        if (!practica.getProfesorSupervisor().getId().equals(dto.getProfesorSupervisorId())) {
            ProfesorSupervisor profesor = profesorSupervisorRepository.findById(dto.getProfesorSupervisorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Profesor Supervisor", "id",
                            dto.getProfesorSupervisorId()));
            practica.setProfesorSupervisor(profesor);
        }

        practica = practicaRepository.save(practica);
        return convertirEntidadaDTO(practica);
    }

    /**
     * Eliminar práctica (solo profesores)
     */
    @Transactional
    public void eliminarPractica(Long id) {
        Usuario currentUser = authService.getCurrentUser();

        // Solo profesores pueden eliminar
        if (!"PROFESOR".equals(currentUser.getRol())) {
            throw new AccessDeniedException("Solo los profesores pueden eliminar prácticas");
        }

        Practica practica = practicaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Práctica", "id", id));

        practicaRepository.delete(practica);
    }

    /**
     * Convertir entidad a DTO
     */
    private PracticaDTO convertirEntidadaDTO(Practica practica) {
        PracticaDTO dto = new PracticaDTO();
        dto.setId(practica.getId());
        dto.setFechaInicio(practica.getFechaInicio());
        dto.setFechaTermino(practica.getFechaTermino());
        dto.setDescripcionActividades(practica.getDescripcionActividades());
        dto.setEstado(practica.getEstado());
        dto.setObservaciones(practica.getObservaciones());

        // IDs
        dto.setEstudianteId(practica.getEstudiante().getId());
        dto.setJefeDirectoId(practica.getJefeDirecto().getId());
        dto.setProfesorSupervisorId(practica.getProfesorSupervisor().getId());

        // Información del estudiante
        dto.setEstudianteNombre(practica.getEstudiante().getNombreCompleto());
        dto.setEstudianteRut(practica.getEstudiante().getRut());
        dto.setEstudianteCarrera(practica.getEstudiante().getCarrera());

        // Información del jefe directo
        dto.setJefeDirectoNombre(practica.getJefeDirecto().getNombreCompleto());
        dto.setJefeDirectoCargo(practica.getJefeDirecto().getCargo());
        dto.setJefeDirectoEmail(practica.getJefeDirecto().getEmail());
        dto.setJefeDirectoTelefono(practica.getJefeDirecto().getTelefono());

        // Información de la empresa
        dto.setEmpresaId(practica.getJefeDirecto().getEmpresa().getId());
        dto.setEmpresaNombre(practica.getJefeDirecto().getEmpresa().getNombre());
        dto.setEmpresaDireccion(practica.getJefeDirecto().getEmpresa().getDireccion());
        dto.setEmpresaTelefono(practica.getJefeDirecto().getEmpresa().getTelefono());

        // Información del profesor
        dto.setProfesorNombre(practica.getProfesorSupervisor().getNombreCompleto());
        dto.setProfesorEmail(practica.getProfesorSupervisor().getEmail());
        dto.setProfesorTelefono(practica.getProfesorSupervisor().getTelefono());

        return dto;
    }

    /**
     * Convertir DTO a entidad
     */
    private Practica convertirDTOaEntidad(PracticaDTO dto) {
        Practica practica = new Practica();

        practica.setFechaInicio(dto.getFechaInicio());
        practica.setFechaTermino(dto.getFechaTermino());
        practica.setDescripcionActividades(dto.getDescripcionActividades());
        practica.setEstado(dto.getEstado() != null ? dto.getEstado() : "PENDIENTE");
        practica.setObservaciones(dto.getObservaciones());

        // Cargar relaciones
        Estudiante estudiante = estudianteRepository.findById(dto.getEstudianteId())
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante", "id", dto.getEstudianteId()));
        practica.setEstudiante(estudiante);

        JefeDirecto jefeDirecto = jefeDirectoRepository.findById(dto.getJefeDirectoId())
                .orElseThrow(() -> new ResourceNotFoundException("Jefe Directo", "id", dto.getJefeDirectoId()));
        practica.setJefeDirecto(jefeDirecto);

        ProfesorSupervisor profesor = profesorSupervisorRepository.findById(dto.getProfesorSupervisorId())
                .orElseThrow(() -> new ResourceNotFoundException("Profesor Supervisor", "id",
                        dto.getProfesorSupervisorId()));
        practica.setProfesorSupervisor(profesor);

        return practica;
    }
}
