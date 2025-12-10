# 🚀 Guía Rápida de Inicio

## Sistema de Gestión de Prácticas Profesionales

Esta guía te ayudará a poner en marcha el proyecto en **menos de 5 minutos**.

---

## ⚡ Inicio Rápido (3 pasos)

### 1️⃣ Verificar Prerrequisitos

Asegúrate de tener instalado:
- ✅ **Java 17 o superior**
- ✅ **Maven 3.8+**

Verificar versiones:
```bash
java -version
mvn -version
```

### 2️⃣ Ejecutar la Aplicación

```bash
cd ev3web
mvn spring-boot:run
```

### 3️⃣ Abrir en el Navegador

Abre: **http://localhost:8080**

---

## 👤 Usuarios de Prueba

| Usuario | Contraseña | Rol |
|---------|------------|-----|
| `estudiante1` | `password123` | Estudiante |
| `estudiante2` | `password123` | Estudiante |
| `profesor1` | `password123` | Profesor |

---

## 🎯 Funcionalidades Principales

### Como Estudiante
1. Ver tus prácticas
2. Crear nuevas prácticas
3. Ver detalles completos

### Como Profesor
1. Ver todas las prácticas
2. Crear prácticas para cualquier estudiante
3. **Editar** prácticas (botón ✏️)
4. **Eliminar** prácticas (botón 🗑️)
5. **Editar entidades** desde el detalle

---

## 🗄️ Acceder a la Base de Datos

### Consola H2

**URL**: http://localhost:8080/h2-console

**Configuración**:
```
JDBC URL: jdbc:h2:file:./data/practicas_db
User Name: sa
Password: (dejar vacío)
```

### Consultas Útiles

```sql
-- Ver todas las prácticas
SELECT * FROM practicas;

-- Ver estudiantes
SELECT * FROM estudiantes;

-- Prácticas por estado
SELECT estado, COUNT(*) as total 
FROM practicas 
GROUP BY estado;
```

---

## 🎨 Cambiar Tema

Click en el botón 🌙/☀️ en el header para alternar entre:
- 🌙 **Modo Oscuro** (por defecto)
- ☀️ **Modo Claro**

La preferencia se guarda automáticamente.

---

## 🔧 Solución de Problemas

### Error: Puerto 8080 en uso

```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -ti:8080 | xargs kill -9
```

### Error: Java no encontrado

Instala Java 17:
- **Windows**: https://adoptium.net/
- **Linux**: `sudo apt install openjdk-17-jdk`
- **Mac**: `brew install openjdk@17`

### Error: Maven no encontrado

Instala Maven:
- **Windows**: https://maven.apache.org/download.cgi
- **Linux**: `sudo apt install maven`
- **Mac**: `brew install maven`

---

## 📚 Documentación Completa

- [README.md](README.md) - Documentación completa
- [INFORME_TECNICO.md](INFORME_TECNICO.md) - Informe técnico detallado
- [JUSTIFICACION_H2.md](JUSTIFICACION_H2.md) - Justificación de H2 Database

---

## 🆘 Ayuda

Si tienes problemas:
1. Verifica que Java 17+ esté instalado
2. Asegúrate de estar en el directorio `ev3web`
3. Revisa que el puerto 8080 esté libre
4. Consulta la documentación completa

---

**¡Listo para usar!** 🎉
