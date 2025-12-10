# Sistema de Gestión de Prácticas Profesionales

Sistema web completo para gestionar el registro y seguimiento de prácticas profesionales de estudiantes egresados de enseñanza media técnico profesional.

## 🚀 Características Principales

### Backend (Spring Boot)
- ✅ Arquitectura en capas (Controller → Service → Repository → Entity)
- ✅ 6 entidades JPA con relaciones y validaciones completas
- ✅ Autenticación JWT con Spring Security
- ✅ Control de acceso basado en roles (ESTUDIANTE/PROFESOR)
- ✅ Operaciones CRUD con transacciones
- ✅ Manejo global de excepciones
- ✅ Auditoría automática de entidades (fechas de creación/modificación)
- ✅ Base de datos H2 (configurable a PostgreSQL/MySQL)
- ✅ Inicialización automática de datos de prueba

### Frontend (Web Moderno)
- ✅ Diseño profesional con glassmorphism y gradientes
- ✅ Interfaz completamente funcional y responsive
- ✅ Comunicación con backend vía API REST
- ✅ Control de permisos en UI según rol
- ✅ Animaciones suaves y micro-interacciones
- ✅ Toast notifications para feedback
- ✅ Validación de formularios en tiempo real

## 📋 Requisitos

- **Java 17** o superior (probado con Java 21)
- **Maven 3.6+** (incluido Maven Wrapper)
- Navegador web moderno (Chrome, Firefox, Edge)

## 🛠️ Instalación y Ejecución

### Opción 1: Script Automático (RECOMENDADO - Windows)

1. **Doble clic en**: `iniciar-app.bat`
2. Espera a que descargue dependencias (5-10 minutos la primera vez)
3. Cuando veas `Started PracticasApplication`, la app está lista
4. Abre tu navegador en: http://localhost:8080

### Opción 2: Maven Wrapper (Sin instalar Maven)

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

**Nota**: Si tienes problemas con JAVA_HOME, el script `iniciar-app.bat` lo detecta automáticamente.

### Opción 3: Con Maven Instalado

```bash
# Compilar
mvn clean install

# Ejecutar
mvn spring-boot:run
```

### Opción 4: Desde IDE

**IntelliJ IDEA / Eclipse / VS Code**:
1. Importar proyecto como "Maven Project"
2. Esperar a que descargue dependencias
3. Ejecutar `PracticasApplication.java`

## 🌐 Acceso a la Aplicación

Una vez iniciada la aplicación:

- **URL Principal**: http://localhost:8080
- **Consola H2**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:file:./data/practicas_db`
  - Username: `sa`
  - Password: (dejar en blanco)

## 👥 Usuarios de Prueba

Los usuarios se crean automáticamente al iniciar la aplicación por primera vez mediante `DataInitializer`.

| Usuario | Contraseña | Rol | Permisos |
|---------|------------|-----|----------|
| `estudiante1` | `password123` | ESTUDIANTE | Crear y ver sus propias prácticas |
| `profesor1` | `password123` | PROFESOR | Todas las operaciones (CRUD completo) |
| `estudiante2` | `password123` | ESTUDIANTE | Crear y ver sus propias prácticas |

## 📊 Estructura del Proyecto

```
ev3web/
├── src/
│   ├── main/
│   │   ├── java/com/colegio/practicas/
│   │   │   ├── config/              # Configuración (Security, DataInitializer)
│   │   │   ├── controller/           # Controladores REST
│   │   │   ├── dto/                  # Data Transfer Objects
│   │   │   ├── exception/            # Manejo de excepciones
│   │   │   ├── model/                # Entidades JPA
│   │   │   ├── repository/           # Repositorios JPA
│   │   │   ├── security/             # JWT y autenticación
│   │   │   ├── service/              # Lógica de negocio
│   │   │   └── PracticasApplication.java
│   │   └── resources/
│   │       ├── static/                # Frontend (HTML, CSS, JS)
│   │       │   ├── css/styles.css
│   │       │   ├── js/app.js
│   │       │   └── index.html
│   │       └── application.properties
│   └── test/
├── data/                              # Base de datos H2 (generada automáticamente)
├── target/                            # Archivos compilados
├── .mvn/                              # Maven Wrapper
├── mvnw.cmd                           # Maven Wrapper (Windows)
├── iniciar-app.bat                    # Script de inicio rápido
└── pom.xml                            # Configuración Maven
```

## 📡 API Endpoints

### Autenticación
- `POST /api/auth/login` - Iniciar sesión
  ```json
  {
    "username": "estudiante1",
    "password": "password123"
  }
  ```
- `GET /api/auth/me` - Obtener usuario actual (requiere token JWT)

### Prácticas
- `GET /api/practicas` - Listar prácticas (filtradas por rol)
- `POST /api/practicas` - Crear práctica
- `GET /api/practicas/{id}` - Obtener práctica por ID
- `PUT /api/practicas/{id}` - Actualizar práctica (solo PROFESOR)
- `DELETE /api/practicas/{id}` - Eliminar práctica (solo PROFESOR)

### Estudiantes
- `GET /api/estudiantes` - Listar todos los estudiantes
- `GET /api/estudiantes/{id}` - Obtener estudiante por ID

### Empresas
- `GET /api/empresas` - Listar todas las empresas
- `GET /api/empresas/{id}` - Obtener empresa por ID

### Jefes Directos
- `GET /api/jefes-directos` - Listar todos los jefes directos
- `GET /api/jefes-directos/empresa/{empresaId}` - Jefes por empresa
- `GET /api/jefes-directos/{id}` - Obtener jefe por ID

### Profesores
- `GET /api/profesores` - Listar todos los profesores
- `GET /api/profesores/{id}` - Obtener profesor por ID

## 🔒 Seguridad

- **Autenticación**: JWT (JSON Web Tokens) con expiración de 24 horas
- **Contraseñas**: Encriptadas con BCrypt
- **CORS**: Configurado para desarrollo (permite todas las solicitudes)
- **Validación**: Validación de datos en backend con Bean Validation
- **Control de Acceso**: Basado en roles (ESTUDIANTE/PROFESOR)

### Headers Requeridos para API

Después de hacer login, incluye el token en las peticiones:

```
Authorization: Bearer <token_jwt>
```

## 📝 Funcionalidades por Rol

### Estudiante
- ✅ Crear nuevas prácticas para sí mismo
- ✅ Ver sus propias prácticas
- ❌ No puede editar prácticas
- ❌ No puede eliminar prácticas
- ❌ No puede ver prácticas de otros estudiantes

### Profesor
- ✅ Crear prácticas para cualquier estudiante
- ✅ Ver todas las prácticas
- ✅ Editar cualquier práctica
- ✅ Eliminar prácticas
- ✅ Supervisar todas las prácticas

## 🎨 Tecnologías Utilizadas

### Backend
- **Spring Boot 3.2.0** - Framework principal
- **Spring Data JPA** - Persistencia de datos
- **Spring Security** - Seguridad y autenticación
- **JWT (jjwt 0.12.3)** - Tokens de autenticación
- **H2 Database** - Base de datos en memoria/archivo
- **Lombok** - Reducción de boilerplate
- **Bean Validation** - Validación de datos

### Frontend
- **HTML5** - Estructura semántica
- **CSS3** - Variables CSS, animaciones, glassmorphism
- **JavaScript ES6+** - Lógica de aplicación
- **Fetch API** - Comunicación con backend

## 🔧 Configuración

### Cambiar Base de Datos a PostgreSQL

Editar `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/practicas_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
```

Agregar dependencia en `pom.xml`:

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

### Cambiar Puerto del Servidor

En `application.properties`:

```properties
server.port=9090
```

### Inicialización de Datos

Los datos de prueba se crean automáticamente mediante `DataInitializer.java` al iniciar la aplicación por primera vez. Si necesitas recrear los datos:

1. Elimina la base de datos: `data/practicas_db.mv.db`
2. Reinicia la aplicación

## 🐛 Solución de Problemas

### Error: "mvn: command not found"
- Usa el Maven Wrapper: `.\mvnw.cmd spring-boot:run`
- O instala Maven desde https://maven.apache.org/download.cgi

### Error: "JAVA_HOME not found"
- El script `iniciar-app.bat` lo detecta automáticamente
- O configura manualmente: `$env:JAVA_HOME = "ruta/a/java"`

### Error: "Port 8080 already in use"
- Cambia el puerto en `application.properties`
- O detén el proceso que usa el puerto 8080

### Error 401: "Credenciales inválidas"
- Verifica que la aplicación haya iniciado completamente
- Los usuarios se crean automáticamente al iniciar
- Si persiste, elimina `data/practicas_db.mv.db` y reinicia

### Error de CORS
- Verifica que el backend esté corriendo
- La configuración de CORS permite todas las solicitudes en desarrollo

## 📚 Modelo de Datos

### Entidades Principales

1. **Usuario** - Autenticación y autorización
2. **Estudiante** - Información de estudiantes
3. **ProfesorSupervisor** - Profesores que supervisan prácticas
4. **Empresa** - Empresas donde se realizan prácticas
5. **JefeDirecto** - Jefes directos en las empresas
6. **Practica** - Registro de prácticas profesionales

### Relaciones

- Usuario (1) ──── (1) Estudiante
- Usuario (1) ──── (1) ProfesorSupervisor
- Estudiante (1) ──── (N) Practica
- ProfesorSupervisor (1) ──── (N) Practica
- Empresa (1) ──── (N) JefeDirecto
- JefeDirecto (1) ──── (N) Practica

## 📄 Licencia

Proyecto académico - Colegio Técnico Profesional

## 👨‍💻 Desarrollo

### Compilar el Proyecto

```bash
mvn clean install
```

### Ejecutar Tests

```bash
mvn test
```

### Generar JAR Ejecutable

```bash
mvn clean package
java -jar target/practicas-profesionales-1.0.0.jar
```

---

**Versión**: 1.0.0  
**Última actualización**: Diciembre 2024
