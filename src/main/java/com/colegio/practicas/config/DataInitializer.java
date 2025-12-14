package com.colegio.practicas.config;

import com.colegio.practicas.model.Empresa;
import com.colegio.practicas.model.Estudiante;
import com.colegio.practicas.model.JefeDirecto;
import com.colegio.practicas.model.Practica;
import com.colegio.practicas.model.ProfesorSupervisor;
import com.colegio.practicas.model.Usuario;
import com.colegio.practicas.repository.EmpresaRepository;
import com.colegio.practicas.repository.EstudianteRepository;
import com.colegio.practicas.repository.JefeDirectoRepository;
import com.colegio.practicas.repository.PracticaRepository;
import com.colegio.practicas.repository.ProfesorSupervisorRepository;
import com.colegio.practicas.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Inicializador de datos - Crea usuarios y datos de prueba
 * Se ejecuta automáticamente al iniciar la aplicación
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final EstudianteRepository estudianteRepository;
    private final ProfesorSupervisorRepository profesorRepository;
    private final EmpresaRepository empresaRepository;
    private final JefeDirectoRepository jefeDirectoRepository;
    private final PracticaRepository practicaRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, EstudianteRepository estudianteRepository,
            ProfesorSupervisorRepository profesorRepository, EmpresaRepository empresaRepository,
            JefeDirectoRepository jefeDirectoRepository, PracticaRepository practicaRepository,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.estudianteRepository = estudianteRepository;
        this.profesorRepository = profesorRepository;
        this.empresaRepository = empresaRepository;
        this.jefeDirectoRepository = jefeDirectoRepository;
        this.practicaRepository = practicaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Solo inicializar si no hay usuarios
        if (usuarioRepository.count() == 0) {
            System.out.println("Inicializando datos de prueba...");
            initializeData();
            System.out.println("Datos de prueba inicializados correctamente");
        } else {
            System.out.println("Los datos ya existen, omitiendo inicialización");
        }
    }

    private void initializeData() {
        // Crear usuarios con contraseñas hasheadas correctamente
        Usuario usuario1 = new Usuario();
        usuario1.setUsername("estudiante1");
        usuario1.setPassword(passwordEncoder.encode("password123"));
        usuario1.setRol("ESTUDIANTE");
        usuario1.setEmail("estudiante1@colegio.cl");
        usuario1.setActivo(true);
        usuario1 = usuarioRepository.save(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setUsername("profesor1");
        usuario2.setPassword(passwordEncoder.encode("password123"));
        usuario2.setRol("PROFESOR");
        usuario2.setEmail("profesor1@colegio.cl");
        usuario2.setActivo(true);
        usuario2 = usuarioRepository.save(usuario2);

        Usuario usuario3 = new Usuario();
        usuario3.setUsername("estudiante2");
        usuario3.setPassword(passwordEncoder.encode("password123"));
        usuario3.setRol("ESTUDIANTE");
        usuario3.setEmail("estudiante2@colegio.cl");
        usuario3.setActivo(true);
        usuario3 = usuarioRepository.save(usuario3);

        // Crear estudiantes
        Estudiante estudiante1 = new Estudiante();
        estudiante1.setNombreCompleto("Juan Pérez González");
        estudiante1.setRut("12345678-9");
        estudiante1.setCarrera("Técnico en Informática");
        estudiante1.setEmail("juan.perez@email.cl");
        estudiante1.setTelefono("+56912345678");
        estudiante1.setDireccion("Av. Principal 123, Santiago");
        estudiante1.setUsuario(usuario1);
        estudiante1 = estudianteRepository.save(estudiante1);

        Estudiante estudiante2 = new Estudiante();
        estudiante2.setNombreCompleto("María López Silva");
        estudiante2.setRut("98765432-1");
        estudiante2.setCarrera("Técnico en Administración");
        estudiante2.setEmail("maria.lopez@email.cl");
        estudiante2.setTelefono("+56987654321");
        estudiante2.setDireccion("Calle Secundaria 456, Santiago");
        estudiante2.setUsuario(usuario3);
        estudiante2 = estudianteRepository.save(estudiante2);

        // Crear profesor
        ProfesorSupervisor profesor1 = new ProfesorSupervisor();
        profesor1.setNombreCompleto("Pedro Sánchez Muñoz");
        profesor1.setEspecialidad("Informática");
        profesor1.setEmail("pedro.sanchez@colegio.cl");
        profesor1.setTelefono("+56956781234");
        profesor1.setDepartamento("Departamento de Informática");
        profesor1.setUsuario(usuario2);
        profesor1 = profesorRepository.save(profesor1);

        // Crear empresas
        Empresa empresa1 = new Empresa();
        empresa1.setNombre("TechSolutions SpA");
        empresa1.setDireccion("Av. Apoquindo 3000, Las Condes");
        empresa1.setTelefono("+56223456789");
        empresa1.setEmail("contacto@techsolutions.cl");
        empresa1.setRubro("Tecnología");
        empresa1.setDescripcion("Empresa de desarrollo de software");
        empresa1 = empresaRepository.save(empresa1);

        Empresa empresa2 = new Empresa();
        empresa2.setNombre("Comercial del Sur Ltda");
        empresa2.setDireccion("Av. Libertador 1500, Providencia");
        empresa2.setTelefono("+56229876543");
        empresa2.setEmail("info@comercialsur.cl");
        empresa2.setRubro("Comercio");
        empresa2.setDescripcion("Empresa de comercio y distribución");
        empresa2 = empresaRepository.save(empresa2);

        Empresa empresa3 = new Empresa();
        empresa3.setNombre("Innovación Digital SA");
        empresa3.setDireccion("Av. Vitacura 2500, Vitacura");
        empresa3.setTelefono("+56225551234");
        empresa3.setEmail("contacto@innovadigital.cl");
        empresa3.setRubro("Tecnología");
        empresa3.setDescripcion("Consultoría en transformación digital");
        empresa3 = empresaRepository.save(empresa3);

        // Crear jefes directos
        JefeDirecto jefe1 = new JefeDirecto();
        jefe1.setNombreCompleto("Carlos Ramírez Soto");
        jefe1.setCargo("Jefe de Desarrollo");
        jefe1.setEmail("carlos.ramirez@techsolutions.cl");
        jefe1.setTelefono("+56912341111");
        jefe1.setEmpresa(empresa1);
        jefe1 = jefeDirectoRepository.save(jefe1);

        JefeDirecto jefe2 = new JefeDirecto();
        jefe2.setNombreCompleto("Ana Martínez Torres");
        jefe2.setCargo("Gerente de Operaciones");
        jefe2.setEmail("ana.martinez@comercialsur.cl");
        jefe2.setTelefono("+56987652222");
        jefe2.setEmpresa(empresa2);
        jefe2 = jefeDirectoRepository.save(jefe2);

        JefeDirecto jefe3 = new JefeDirecto();
        jefe3.setNombreCompleto("Roberto Fernández Cruz");
        jefe3.setCargo("Director de Proyectos");
        jefe3.setEmail("roberto.fernandez@innovadigital.cl");
        jefe3.setTelefono("+56923453333");
        jefe3.setEmpresa(empresa3);
        jefe3 = jefeDirectoRepository.save(jefe3);

        // Crear prácticas
        Practica practica1 = new Practica();
        practica1.setFechaInicio(LocalDate.of(2025, 1, 15));
        practica1.setFechaTermino(LocalDate.of(2025, 3, 15));
        practica1.setDescripcionActividades(
                "Desarrollo de aplicaciones web utilizando tecnologías modernas como React y Node.js. Participación en reuniones de equipo y colaboración en proyectos de clientes. Aprendizaje de metodologías ágiles y buenas prácticas de programación.");
        practica1.setEstado("FINALIZADA");
        practica1.setObservaciones("Excelente desempeño durante la práctica");
        practica1.setEstudiante(estudiante1);
        practica1.setJefeDirecto(jefe1);
        practica1.setProfesorSupervisor(profesor1);
        practicaRepository.save(practica1);

        Practica practica2 = new Practica();
        practica2.setFechaInicio(LocalDate.of(2025, 2, 1));
        practica2.setFechaTermino(LocalDate.of(2025, 4, 30));
        practica2.setDescripcionActividades(
                "Apoyo en la gestión administrativa de la empresa, incluyendo manejo de documentación, atención a clientes y coordinación de reuniones. Uso de sistemas de gestión empresarial y herramientas de office avanzadas.");
        practica2.setEstado("EN_CURSO");
        practica2.setObservaciones("Estudiante muestra gran compromiso");
        practica2.setEstudiante(estudiante2);
        practica2.setJefeDirecto(jefe2);
        practica2.setProfesorSupervisor(profesor1);
        practicaRepository.save(practica2);

        Practica practica3 = new Practica();
        practica3.setFechaInicio(LocalDate.of(2025, 3, 1));
        practica3.setFechaTermino(LocalDate.of(2025, 5, 31));
        practica3.setDescripcionActividades(
                "Participación en proyectos de consultoría digital, análisis de procesos empresariales y propuesta de soluciones tecnológicas. Trabajo en equipo con consultores senior y aprendizaje de herramientas de análisis de datos.");
        practica3.setEstado("PENDIENTE");
        practica3.setObservaciones("Inicio programado para marzo");
        practica3.setEstudiante(estudiante1);
        practica3.setJefeDirecto(jefe3);
        practica3.setProfesorSupervisor(profesor1);
        practicaRepository.save(practica3);
    }
}
