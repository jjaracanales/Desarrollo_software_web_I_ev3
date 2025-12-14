# 📚 Sistema de Gestión de Prácticas Profesionales

> Sistema web desarrollado con Spring Boot para la gestión integral de prácticas profesionales de estudiantes de educación técnica.

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![H2 Database](https://img.shields.io/badge/H2-Database-blue.svg)](https://www.h2database.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

---

## 📋 Tabla de Contenidos

- [Descripción del Proyecto](#-descripción-del-proyecto)
- [Características Principales](#-características-principales)
- [Tecnologías Utilizadas](#-tecnologías-utilizadas)
- [Arquitectura del Sistema](#-arquitectura-del-sistema)
- [Modelo de Datos](#-modelo-de-datos)
- [Instalación y Configuración](#-instalación-y-configuración)
- [Uso del Sistema](#-uso-del-sistema)
- [API REST](#-api-rest)
- [Seguridad](#-seguridad)
- [Base de Datos H2](#-base-de-datos-h2)
- [Capturas de Pantalla](#-capturas-de-pantalla)
- [Documentación Adicional](#-documentación-adicional)

---

## 🎯 Descripción del Proyecto

El **Sistema de Gestión de Prácticas Profesionales** es una aplicación web full-stack diseñada para facilitar la administración, seguimiento y evaluación de prácticas profesionales realizadas por estudiantes de educación técnica en empresas colaboradoras.

### Problemática que Resuelve

- **Gestión manual ineficiente** de prácticas profesionales
- **Falta de trazabilidad** en el proceso de supervisión
- **Comunicación fragmentada** entre estudiantes, profesores y empresas
- **Dificultad para generar reportes** y estadísticas

### Solución Propuesta

Sistema centralizado que permite:
- Registro y seguimiento de prácticas en tiempo real
- Gestión de perfiles de estudiantes, profesores y empresas
- Control de acceso basado en roles (RBAC)
- Interfaz intuitiva con tema claro/oscuro
- API REST para futuras integraciones

---

## ✨ Características Principales

### 🔐 Autenticación y Autorización
- Sistema de login seguro con JWT (JSON Web Tokens)
- Roles diferenciados: **Estudiante** y **Profesor**
- Control de acceso basado en permisos

### 👥 Gestión de Usuarios
- **Estudiantes**: Perfil completo con RUT, carrera, contacto
- **Profesores**: Supervisión de prácticas, especialidad, departamento
- **Empresas**: Información corporativa, rubro, descripción
- **Jefes Directos**: Supervisores en empresas

### 📊 Gestión de Prácticas
- **CRUD completo** de prácticas profesionales
- Estados: Pendiente, En Curso, Finalizada, Cancelada
- Fechas de inicio y término
- Descripción detallada de actividades
- Observaciones del profesor supervisor

### 🎨 Interfaz de Usuario
- Diseño **minimalista estilo Claude** con paleta cálida
- Colores: Naranja/coral (#d4784c), beige/crema (#f5f3f0), gris carbón (#222222)
- **Iconos SVG** profesionales (sin emojis)
- **Tema claro/oscuro** con persistencia en localStorage
- Responsive design (móvil, tablet, desktop)
- Transiciones suaves y minimalistas

### ✏️ Edición Avanzada
- Edición de entidades desde el detalle de práctica
- Modales de edición para cada entidad
- Validación de formularios en tiempo real

---

## 🛠️ Tecnologías Utilizadas

### Backend
- **Spring Boot 3.2.0** - Framework principal
- **Spring Data JPA** - Persistencia de datos
- **Spring Security** - Autenticación y autorización
- **JWT (jjwt 0.12.3)** - Tokens de autenticación
- **H2 Database** - Base de datos embebida
- **Lombok** - Reducción de boilerplate
- **Jakarta Validation** - Validación de datos
- **Maven** - Gestión de dependencias

### Frontend
- **HTML5** - Estructura
- **CSS3** - Estilos (variables CSS, flexbox, grid)
- **JavaScript (ES6+)** - Lógica del cliente
- **Fetch API** - Comunicación con backend

### Herramientas de Desarrollo
- **Spring Boot DevTools** - Hot reload
- **H2 Console** - Administración de BD
- **SLF4J** - Logging

---

## 🏗️ Arquitectura del Sistema

### Arquitectura de 3 Capas

```
┌─────────────────────────────────────────────────────────┐
│           CAPA DE PRESENTACIÓN (Frontend)               │
│  ┌──────────────────────────────────────────────────┐   │
│  │  HTML5 + CSS3 + JavaScript                       │   │
│  │  • Interfaz Responsiva                           │   │
│  │  • Tema Light/Dark                               │   │
│  │  • Validación de Formularios                     │   │
│  └──────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────┘
                          ↓ HTTP/REST ↓
┌─────────────────────────────────────────────────────────┐
│         CAPA DE APLICACIÓN (Backend - Spring Boot)      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │ Controllers  │  │   Services   │  │   Security   │  │
│  │ • Auth       │  │ • Business   │  │ • JWT        │  │
│  │ • Practica   │  │   Logic      │  │ • Spring     │  │
│  │ • Estudiante │  │ • Validation │  │   Security   │  │
│  │ • Empresa    │  │ • Transform  │  │ • CORS       │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
└─────────────────────────────────────────────────────────┘
                          ↓ JPA/Hibernate ↓
┌─────────────────────────────────────────────────────────┐
│              CAPA DE DATOS (Persistencia)                │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │ Repositories │  │  Entities    │  │  H2 Database │  │
│  │ • JPA Repos  │  │ • Usuario    │  │ • File-based │  │
│  │ • Custom     │  │ • Estudiante │  │ • Console    │  │
│  │   Queries    │  │ • Practica   │  │   Web        │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
└─────────────────────────────────────────────────────────┘
```

### Patrón de Diseño

El sistema implementa el patrón **MVC (Model-View-Controller)** adaptado para aplicaciones web modernas:

- **Model**: Entidades JPA (`@Entity`)
- **View**: Frontend HTML/CSS/JS
- **Controller**: REST Controllers (`@RestController`)
- **Service**: Lógica de negocio (`@Service`)
- **Repository**: Acceso a datos (`@Repository`)

---

## 🗄️ Modelo de Datos

### Diagrama Entidad-Relación

```mermaid
erDiagram
    USUARIOS ||--o| ESTUDIANTES : "tiene"
    USUARIOS ||--o| PROFESORES_SUPERVISORES : "tiene"
    EMPRESAS ||--o{ JEFES_DIRECTOS : "emplea"
    ESTUDIANTES ||--o{ PRACTICAS : "realiza"
    JEFES_DIRECTOS ||--o{ PRACTICAS : "supervisa"
    PROFESORES_SUPERVISORES ||--o{ PRACTICAS : "supervisa"

    USUARIOS {
        bigint id PK
        string username UK
        string password
        string rol
        string email UK
        boolean activo
    }

    ESTUDIANTES {
        bigint id PK
        string nombre_completo
        string rut UK
        string carrera
        string email UK
        string telefono
        string direccion
        bigint usuario_id FK
    }

    PROFESORES_SUPERVISORES {
        bigint id PK
        string nombre_completo
        string especialidad
        string email UK
        string telefono
        string departamento
        bigint usuario_id FK
    }

    EMPRESAS {
        bigint id PK
        string nombre UK
        string direccion
        string telefono
        string email
        string rubro
        string descripcion
    }

    JEFES_DIRECTOS {
        bigint id PK
        string nombre_completo
        string cargo
        string email
        string telefono
        bigint empresa_id FK
    }

    PRACTICAS {
        bigint id PK
        date fecha_inicio
        date fecha_termino
        string descripcion_actividades
        string estado
        string observaciones
        bigint estudiante_id FK
        bigint jefe_directo_id FK
        bigint profesor_supervisor_id FK
        timestamp fecha_creacion
        timestamp fecha_modificacion
    }
```

### Descripción de Entidades

#### 👤 Usuario
Entidad base para autenticación y autorización.
- **Roles**: ESTUDIANTE, PROFESOR
- **Relación**: 1:1 con Estudiante o ProfesorSupervisor

#### 🎓 Estudiante
Perfil de estudiante que realiza prácticas.
- **Datos**: RUT, carrera, contacto
- **Relación**: N prácticas

#### 👨‍🏫 Profesor Supervisor
Profesor que supervisa prácticas.
- **Datos**: Especialidad, departamento
- **Relación**: N prácticas supervisadas

#### 🏢 Empresa
Organización que recibe estudiantes en práctica.
- **Datos**: Rubro, descripción corporativa
- **Relación**: N jefes directos

#### 👔 Jefe Directo
Supervisor en la empresa.
- **Datos**: Cargo, contacto
- **Relación**: Pertenece a 1 empresa, supervisa N prácticas

#### 📋 Práctica
Registro de práctica profesional.
- **Estados**: PENDIENTE, EN_CURSO, FINALIZADA, CANCELADA
- **Auditoría**: Fechas de creación y modificación automáticas

---

## 🚀 Instalación y Configuración

### Prerrequisitos

- **Java 17** o superior
- **Maven 3.8+**
- **Git** (opcional)

### Instalación Paso a Paso

#### 1. Clonar el Repositorio
```bash
git clone https://github.com/tu-usuario/ev3web.git
cd ev3web
```

#### 2. Configurar Base de Datos (Opcional)
El archivo `application.properties` ya está configurado para H2:
```properties
spring.datasource.url=jdbc:h2:file:./data/practicas_db
spring.h2.console.enabled=true
```

#### 3. Compilar el Proyecto
```bash
mvn clean install
```

#### 4. Ejecutar la Aplicación
```bash
mvn spring-boot:run
```

#### 5. Acceder a la Aplicación
- **Aplicación Web**: http://localhost:8080
- **Consola H2**: http://localhost:8080/h2-console

### Configuración de H2 Console

```
JDBC URL: jdbc:h2:file:./data/practicas_db
User Name: sa
Password: (dejar vacío)
```

---

## 💻 Uso del Sistema

### Usuarios de Prueba

El sistema incluye datos de prueba precargados:

| Usuario | Contraseña | Rol | Descripción |
|---------|------------|-----|-------------|
| `estudiante1` | `password123` | ESTUDIANTE | Juan Pérez González |
| `estudiante2` | `password123` | ESTUDIANTE | María López Silva |
| `profesor1` | `password123` | PROFESOR | Pedro Sánchez Muñoz |

### Flujo de Trabajo

#### Como Estudiante
1. **Login** con credenciales de estudiante
2. **Ver prácticas** propias en "📋 Mis Prácticas"
3. **Crear nueva práctica** en "➕ Nueva Práctica"
4. **Ver detalles** haciendo click en una tarjeta

#### Como Profesor
1. **Login** con credenciales de profesor
2. **Ver todas las prácticas** del sistema
3. **Crear prácticas** para cualquier estudiante
4. **Editar prácticas** existentes (botón ✏️)
5. **Editar entidades** desde el detalle (botones ✏️ en tarjetas)
6. **Eliminar prácticas** (botón 🗑️)

### Funcionalidades Especiales

#### Cambio de Tema
- Click en icono de luna/sol (SVG) en el header
- Alterna entre modo oscuro (gris carbón) y claro (beige/crema)
- Preferencia guardada en localStorage
- Diseño minimalista tipo Claude

#### Edición Rápida
- Desde el detalle de práctica, click en icono de edición (SVG) de cualquier tarjeta
- Edita Estudiante, Empresa, Jefe Directo o Profesor
- Cambios reflejados inmediatamente
- Iconos SVG minimalistas en todos los botones

---

## 🔌 API REST

### Endpoints Principales

#### Autenticación
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "profesor1",
  "password": "password123"
}

Response: {
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "username": "profesor1",
  "rol": "PROFESOR",
  "userId": 2,
  "email": "profesor1@colegio.cl"
}
```

#### Prácticas
```http
# Obtener todas las prácticas
GET /api/practicas
Authorization: Bearer {token}

# Crear práctica
POST /api/practicas
Authorization: Bearer {token}
Content-Type: application/json

# Actualizar práctica
PUT /api/practicas/{id}
Authorization: Bearer {token}

# Eliminar práctica
DELETE /api/practicas/{id}
Authorization: Bearer {token}
```

#### Estudiantes
```http
GET /api/estudiantes
POST /api/estudiantes
PUT /api/estudiantes/{id}
```

#### Empresas
```http
GET /api/empresas
POST /api/empresas
PUT /api/empresas/{id}
```

#### Profesores
```http
GET /api/profesores
POST /api/profesores
PUT /api/profesores/{id}
```

#### Jefes Directos
```http
GET /api/jefes-directos
GET /api/jefes-directos/empresa/{empresaId}
POST /api/jefes-directos
PUT /api/jefes-directos/{id}
```

### Formato de Respuesta

Todas las respuestas siguen el formato JSON estándar:

**Éxito (200/201)**:
```json
{
  "id": 1,
  "campo": "valor"
}
```

**Error (400/401/404)**:
```json
{
  "timestamp": "2025-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Descripción del error"
}
```

---

## 🔒 Seguridad

### Implementación de Seguridad

#### JWT (JSON Web Tokens)
- **Algoritmo**: HS256
- **Expiración**: 24 horas
- **Clave secreta**: Configurable en `application.properties`

#### Spring Security
```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    // Configuración de filtros JWT
    // Protección CSRF deshabilitada para API REST
    // CORS habilitado para desarrollo
}
```

#### Validaciones
- `@NotBlank`: Campos obligatorios
- `@Email`: Formato de email válido
- `@Size`: Longitud de campos
- `@Pattern`: Expresiones regulares (RUT, teléfono)

#### Control de Acceso

| Operación | Estudiante | Profesor |
|-----------|------------|----------|
| Ver prácticas propias | ✅ | ✅ |
| Ver todas las prácticas | ❌ | ✅ |
| Crear práctica | ✅ (solo propia) | ✅ (cualquiera) |
| Editar práctica | ❌ | ✅ |
| Eliminar práctica | ❌ | ✅ |
| Editar entidades | ❌ | ✅ |

---

## 💾 Base de Datos H2

### ¿Por qué H2?

#### Ventajas Técnicas
1. **Embebida**: No requiere instalación externa
2. **Ligera**: Tamaño mínimo (~2MB)
3. **Rápida**: Excelente rendimiento en memoria
4. **Compatible**: SQL estándar (ANSI SQL)
5. **Consola Web**: Interfaz gráfica integrada

#### Casos de Uso Ideales
- ✅ Desarrollo y pruebas
- ✅ Prototipos y demos
- ✅ Aplicaciones pequeñas/medianas
- ✅ Entornos educativos
- ✅ Testing automatizado

#### Modos de Operación

**Modo Archivo** (Actual):
```properties
spring.datasource.url=jdbc:h2:file:./data/practicas_db
```
- Datos persisten en disco
- Sobrevive a reinicios

**Modo Memoria**:
```properties
spring.datasource.url=jdbc:h2:mem:testdb
```
- Datos en RAM
- Se pierde al reiniciar

### Configuración de Persistencia

```properties
# create-drop: Borra y recrea al iniciar (desarrollo)
spring.jpa.hibernate.ddl-auto=create-drop

# update: Actualiza esquema sin borrar (producción)
spring.jpa.hibernate.ddl-auto=update
```

### Consola H2

Accede a la consola web en: http://localhost:8080/h2-console

**Consultas Útiles**:
```sql
-- Ver todas las prácticas con fechas 2025
SELECT * FROM practicas 
WHERE YEAR(fecha_inicio) = 2025;

-- Contar prácticas por estado
SELECT estado, COUNT(*) as total 
FROM practicas 
GROUP BY estado;

-- Estudiantes con más prácticas
SELECT e.nombre_completo, COUNT(p.id) as total_practicas
FROM estudiantes e
LEFT JOIN practicas p ON e.id = p.estudiante_id
GROUP BY e.nombre_completo
ORDER BY total_practicas DESC;
```

---

## 📸 Capturas de Pantalla

### Login
![Pantalla de Login](docs/screenshots/login.png)

### Dashboard - Tema Oscuro
![Dashboard Oscuro](docs/screenshots/dashboard-dark.png)

### Dashboard - Tema Claro
![Dashboard Claro](docs/screenshots/dashboard-light.png)

### Detalle de Práctica
![Detalle](docs/screenshots/detalle-practica.png)

### Formulario de Edición
![Edición](docs/screenshots/edicion-entidad.png)

---

## 📚 Documentación Adicional

- [Informe Técnico Completo](INFORME_TECNICO.md)
- [Guía de Desarrollo](docs/DESARROLLO.md)
- [API Documentation](docs/API.md)
- [Troubleshooting](docs/TROUBLESHOOTING.md)

---

## 👨‍💻 Autor

**Plutonia**
- Proyecto: Sistema de Gestión de Prácticas Profesionales
- Curso: Desarrollo de Software Web II
- Institución: IPSS
- Año: 2025

---



## 🙏 Agradecimientos

- Spring Boot Team por el excelente framework
- H2 Database por la base de datos embebida
- Comunidad de desarrolladores Java/Spring

---

**Versión**: 1.0.0  
**Última actualización**: Diciembre 2025
