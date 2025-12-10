# Informe Académico - Sistema de Gestión de Prácticas Profesionales

**Asignatura**: Programación de Aplicaciones Empresariales  
**Evaluación**: Sumativa Unidad Nº 3  
**Fecha**: Diciembre 2024

---

## 1. INTRODUCCIÓN

El presente informe documenta el desarrollo de un sistema integral de gestión de prácticas profesionales para un colegio técnico profesional. El sistema permite a estudiantes y profesores gestionar el registro de prácticas laborales de manera eficiente y segura, implementando operaciones CRUD diferenciadas según el perfil de usuario.

### 1.1 Contexto del Problema

El colegio técnico profesional enfrentaba dificultades para rastrear y administrar los datos de prácticas profesionales de sus estudiantes egresados de enseñanza media. Se requería un sistema que facilitara el seguimiento y gestión de estas prácticas, ofreciendo diferentes niveles de acceso según el perfil de usuario.

### 1.2 Objetivos del Sistema

- Permitir a estudiantes agregar y consultar sus prácticas profesionales
- Permitir a profesores gestionar completamente las prácticas (crear, leer, actualizar, eliminar)
- Garantizar la integridad y seguridad de los datos
- Facilitar el seguimiento de prácticas profesionales

---

## 2. DESARROLLO

### 2.1 Análisis de Sistemas de Gestión de Bases de Datos

#### Evaluación de Opciones

| SGBD | Ventajas | Desventajas | Decisión |
|------|----------|-------------|----------|
| **H2** | Embebido, sin instalación, ideal para desarrollo | No recomendado para producción | ✅ Desarrollo |
| **PostgreSQL** | Robusto, open source, excelente rendimiento | Requiere instalación y configuración | ✅ Producción |
| **MySQL** | Popular, bien documentado, amplio soporte | Menor rendimiento en consultas complejas | Alternativa |
| **MongoDB** | NoSQL, flexible | No relacional, no cumple requisitos | ❌ Descartado |

#### Decisión Final

Se seleccionó **H2 para desarrollo** por su facilidad de configuración y **PostgreSQL para producción** por su robustez y rendimiento. El sistema está diseñado para cambiar fácilmente entre ambos mediante configuración.

### 2.2 Configuración de Conexión a Base de Datos

La configuración se realizó en `application.properties`:

```properties
# Base de Datos H2
spring.datasource.url=jdbc:h2:file:./data/practicas_db
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
```

Esta configuración permite:
- Persistencia en archivo (no solo en memoria)
- Generación automática del esquema
- Logging de SQL para debugging

### 2.3 Diseño del Modelo de Datos

#### Diagrama de Entidades

```
Usuario (1) ──── (1) Estudiante
Usuario (1) ──── (1) ProfesorSupervisor

Estudiante (1) ──── (N) Practica
ProfesorSupervisor (1) ──── (N) Practica
JefeDirecto (1) ──── (N) Practica

Empresa (1) ──── (N) JefeDirecto
```

#### Entidades Implementadas

**1. Usuario** (Autenticación)
- Campos: id, username, password, rol, email, activo
- Validaciones: username único, password mínimo 6 caracteres
- Relaciones: OneToOne con Estudiante o ProfesorSupervisor

**2. Estudiante**
- Campos: id, nombreCompleto, rut, carrera, email, telefono, direccion
- Validaciones: RUT formato chileno, email válido
- Relaciones: OneToMany con Practica

**3. Empresa**
- Campos: id, nombre, direccion, telefono, email, rubro
- Validaciones: nombre único, teléfono válido
- Relaciones: OneToMany con JefeDirecto

**4. JefeDirecto**
- Campos: id, nombreCompleto, cargo, email, telefono
- Validaciones: email y teléfono válidos
- Relaciones: ManyToOne con Empresa, OneToMany con Practica

**5. ProfesorSupervisor**
- Campos: id, nombreCompleto, especialidad, email, telefono
- Validaciones: email único
- Relaciones: OneToMany con Practica

**6. Practica** (Entidad Principal)
- Campos: id, fechaInicio, fechaTermino, descripcionActividades, estado, observaciones
- Validaciones: fechaTermino > fechaInicio, descripción mínimo 50 caracteres
- Auditoría: fechaCreacion, fechaModificacion
- Relaciones: ManyToOne con Estudiante, JefeDirecto, ProfesorSupervisor

### 2.4 Validaciones e Integridad de Datos

#### Validaciones Implementadas

**A nivel de Base de Datos (JPA)**
```java
@NotBlank(message = "El nombre completo es obligatorio")
@Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
private String nombreCompleto;

@Pattern(regexp = "^[0-9]{7,8}-[0-9Kk]$", message = "RUT inválido")
private String rut;

@Email(message = "El email debe ser válido")
private String email;
```

**Validación Personalizada**
```java
@PrePersist
@PreUpdate
private void validarFechas() {
    if (fechaTermino.isBefore(fechaInicio)) {
        throw new IllegalArgumentException("Fecha de término debe ser posterior");
    }
}
```

#### Auditoría

Se implementó auditoría automática con Spring Data JPA:

```java
@EntityListeners(AuditingEntityListener.class)
public class Practica {
    @CreatedDate
    private LocalDateTime fechaCreacion;
    
    @LastModifiedDate
    private LocalDateTime fechaModificacion;
}
```

### 2.5 Implementación de Repositorios

Se crearon 6 repositorios JPA con queries personalizadas:

```java
@Repository
public interface PracticaRepository extends JpaRepository<Practica, Long> {
    List<Practica> findByEstudianteId(Long estudianteId);
    List<Practica> findByProfesorSupervisorId(Long profesorId);
    List<Practica> findByEstado(String estado);
    
    @Query("SELECT p FROM Practica p ORDER BY p.fechaCreacion DESC")
    List<Practica> findAllOrderByFechaCreacionDesc();
}
```

### 2.6 Servicios con Lógica de Negocio

#### Separación de Responsabilidades

**AuthService**: Autenticación y autorización
- Login con generación de JWT
- Obtención de usuario actual
- Verificación de roles

**PracticaService**: Lógica de negocio de prácticas
- Control de acceso basado en roles
- Validación de permisos
- Conversión DTO ↔ Entidad

#### Ejemplo de Control de Acceso

```java
@Transactional
public PracticaDTO crearPractica(PracticaDTO dto) {
    Usuario currentUser = authService.getCurrentUser();
    
    if ("ESTUDIANTE".equals(currentUser.getRol())) {
        Estudiante estudiante = estudianteRepository
            .findByUsuarioId(currentUser.getId())
            .orElseThrow();
        
        if (!estudiante.getId().equals(dto.getEstudianteId())) {
            throw new AccessDeniedException("Solo puede crear sus propias prácticas");
        }
    }
    
    return convertirEntidadaDTO(practicaRepository.save(practica));
}
```

### 2.7 Configuración de Transacciones

Las transacciones se configuraron con `@Transactional`:

```java
@Service
@RequiredArgsConstructor
public class PracticaService {
    
    @Transactional  // Lectura
    public List<PracticaDTO> obtenerPracticas() { ... }
    
    @Transactional  // Escritura
    public PracticaDTO crearPractica(PracticaDTO dto) { ... }
}
```

Esto garantiza:
- Atomicidad: Todo o nada
- Consistencia: Datos válidos
- Aislamiento: Transacciones independientes
- Durabilidad: Cambios persistentes

### 2.8 Seguridad con JWT

#### Flujo de Autenticación

1. Usuario envía credenciales
2. Backend valida con Spring Security
3. Se genera token JWT con rol
4. Cliente almacena token
5. Cada request incluye token en header
6. Backend valida token y autoriza

#### Componentes de Seguridad

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        return http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
            .build();
    }
}
```

### 2.9 Frontend Profesional

#### Características Implementadas

**Diseño Moderno**
- Glassmorphism con `backdrop-filter`
- Gradientes vibrantes
- Animaciones suaves
- Responsive design

**Funcionalidades**
- Login con JWT
- Dashboard con tabs
- Lista de prácticas en grid
- Formulario de creación
- Modal de detalles
- Toast notifications

**Control de Permisos en UI**
```javascript
if (state.currentUser.rol === 'PROFESOR') {
    actions.innerHTML = `
        <button onclick="eliminarPractica()">Eliminar</button>
    `;
} else {
    actions.innerHTML = `
        <button onclick="cerrar()">Cerrar</button>
    `;
}
```

---

## 3. RESULTADOS

### 3.1 Cumplimiento de Requisitos

#### Resultados de Aprendizaje 1

| Criterio | Implementación | Estado |
|----------|----------------|--------|
| 1.1 Análisis de SGBD | H2/PostgreSQL evaluados y seleccionados | ✅ Completo |
| 1.2 Configuración de conexión | application.properties configurado | ✅ Completo |
| 1.3 Diseño de modelo de datos | 6 entidades con relaciones JPA | ✅ Completo |
| 1.4 Validaciones y auditoría | Bean Validation + @CreatedDate/@LastModifiedDate | ✅ Completo |

#### Resultados de Aprendizaje 2

| Criterio | Implementación | Estado |
|----------|----------------|--------|
| 2.1 Repositorios CRUD | 6 repositorios con queries personalizadas | ✅ Completo |
| 2.2 Servicios con lógica de negocio | AuthService y PracticaService | ✅ Completo |
| 2.3 Transacciones | @Transactional en todos los servicios | ✅ Completo |

### 3.2 Funcionalidades por Rol

#### Estudiante
- ✅ Agregar prácticas para sí mismo
- ✅ Leer sus propias prácticas
- ❌ No puede editar prácticas
- ❌ No puede eliminar prácticas
- ❌ No puede ver prácticas de otros

#### Profesor
- ✅ Agregar prácticas para cualquier estudiante
- ✅ Leer todas las prácticas
- ✅ Actualizar cualquier práctica
- ✅ Eliminar prácticas
- ✅ Supervisar todas las prácticas

### 3.3 Tecnologías Utilizadas

**Backend**
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- JWT (JSON Web Tokens)
- H2 Database
- Bean Validation

**Frontend**
- HTML5 semántico
- CSS3 con variables
- JavaScript ES6+
- Fetch API

---

## 4. CONCLUSIONES

### 4.1 Logros Alcanzados

1. **Sistema Completo y Funcional**: Se desarrolló exitosamente un sistema full-stack que cumple con todos los requisitos académicos y funcionales.

2. **Arquitectura Profesional**: Se implementó una arquitectura en capas clara y mantenible, siguiendo las mejores prácticas de Spring Boot.

3. **Seguridad Robusta**: Se implementó autenticación JWT y control de acceso basado en roles, garantizando la seguridad de los datos.

4. **Validaciones Exhaustivas**: Se implementaron validaciones a nivel de base de datos, backend y frontend, asegurando la integridad de los datos.

5. **Interfaz Moderna**: Se creó una interfaz de usuario profesional y atractiva, con excelente experiencia de usuario.

### 4.2 Aprendizajes Clave

- Dominio de Spring Boot y su ecosistema (JPA, Security, Validation)
- Implementación de autenticación JWT
- Diseño de modelos de datos relacionales complejos
- Separación de responsabilidades en arquitectura en capas
- Desarrollo full-stack con integración backend-frontend

### 4.3 Posibles Mejoras Futuras

- Exportación de prácticas a PDF
- Notificaciones por email
- Dashboard con estadísticas y gráficos
- Filtros avanzados de búsqueda
- Carga masiva de datos
- Tests unitarios y de integración

---

## 5. BIBLIOGRAFÍA

1. Spring Framework Documentation. (2024). Spring Boot Reference Documentation. https://docs.spring.io/spring-boot/docs/current/reference/html/

2. Baeldung. (2024). Spring Security with JWT. https://www.baeldung.com/spring-security-jwt

3. Oracle. (2024). Java Persistence API (JPA) Specification. https://jakarta.ee/specifications/persistence/

4. Hibernate ORM Documentation. (2024). https://hibernate.org/orm/documentation/

5. Mozilla Developer Network. (2024). Web APIs - Fetch API. https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API

---

## ANEXOS

### Anexo A: Estructura del Proyecto

```
ev3web/
├── src/main/java/com/colegio/practicas/
│   ├── config/
│   ├── controller/
│   ├── dto/
│   ├── exception/
│   ├── model/
│   ├── repository/
│   ├── security/
│   └── service/
├── src/main/resources/
│   ├── static/
│   │   ├── css/
│   │   ├── js/
│   │   └── index.html
│   ├── application.properties
│   └── data.sql
└── pom.xml
```

### Anexo B: Comandos de Ejecución

```bash
# Compilar
mvn clean install

# Ejecutar
mvn spring-boot:run

# Acceder
http://localhost:8080
```

### Anexo C: Usuarios de Prueba

| Usuario | Contraseña | Rol |
|---------|------------|-----|
| estudiante1 | password123 | ESTUDIANTE |
| profesor1 | password123 | PROFESOR |

---

**Fin del Informe**
