# Changelog

Todos los cambios notables en este proyecto serán documentados en este archivo.

## [1.0.0] - 2024-12-08

### ✨ Agregado
- Sistema completo de gestión de prácticas profesionales
- Autenticación JWT con Spring Security
- Control de acceso basado en roles (ESTUDIANTE/PROFESOR)
- Frontend moderno con diseño glassmorphism
- API REST completa con todos los endpoints
- Inicialización automática de datos mediante `DataInitializer`
- Maven Wrapper para ejecutar sin instalar Maven
- Script `iniciar-app.bat` para inicio rápido en Windows
- Auditoría automática de entidades (fechas creación/modificación)
- Manejo global de excepciones
- Validación de datos con Bean Validation

### 🔧 Cambiado
- Reemplazado `data.sql` por `DataInitializer.java` para crear usuarios con contraseñas hasheadas correctamente
- Configuración de inicialización de datos: `spring.sql.init.mode=never`

### 🐛 Corregido
- Error 401 "Credenciales inválidas" - Solucionado con DataInitializer que genera hashes BCrypt correctos
- Problemas con JAVA_HOME - Script de inicio detecta automáticamente la instalación de Java

### 🗑️ Eliminado
- `data.sql` - Reemplazado por DataInitializer
- `PasswordHashGenerator.java` - Utilidad temporal ya no necesaria
- Archivos de documentación duplicados consolidados en README.md

### 📝 Documentación
- README.md completamente actualizado
- CHANGELOG.md creado
- Documentación de API endpoints actualizada
- Instrucciones de instalación y ejecución mejoradas

## Estructura de Versiones

El formato está basado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.0.0/),
y este proyecto adhiere a [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

