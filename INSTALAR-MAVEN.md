# 📦 Guía Rápida: Instalar Maven en Windows

## Opción 1: Instalación Manual (Recomendada)

### Paso 1: Descargar Maven
1. Ve a: https://maven.apache.org/download.cgi
2. Descarga: **apache-maven-3.9.5-bin.zip** (o la versión más reciente)
3. Extrae el ZIP a: `C:\Program Files\Apache\maven`

### Paso 2: Configurar Variables de Entorno

1. **Abrir Variables de Entorno:**
   - Presiona `Win + R`
   - Escribe: `sysdm.cpl`
   - Enter
   - Pestaña "Opciones avanzadas"
   - Click en "Variables de entorno"

2. **Agregar MAVEN_HOME:**
   - En "Variables del sistema", click "Nueva"
   - Nombre: `MAVEN_HOME`
   - Valor: `C:\Program Files\Apache\maven`
   - Click "Aceptar"

3. **Agregar al PATH:**
   - Selecciona la variable `Path` en "Variables del sistema"
   - Click "Editar"
   - Click "Nuevo"
   - Agrega: `%MAVEN_HOME%\bin`
   - Click "Aceptar" en todas las ventanas

### Paso 3: Verificar Instalación

Abre una **nueva** PowerShell o CMD y ejecuta:

```powershell
mvn -version
```

Deberías ver algo como:
```
Apache Maven 3.9.5
Maven home: C:\Program Files\Apache\maven
Java version: 21.0.9
```

## Opción 2: Usar Chocolatey (Más Rápido)

Si tienes Chocolatey instalado:

```powershell
choco install maven
```

## Opción 3: Usar Scoop

Si tienes Scoop instalado:

```powershell
scoop install maven
```

## ✅ Después de Instalar Maven

Una vez instalado Maven, ejecuta la aplicación con:

```powershell
mvn spring-boot:run
```

O desde la carpeta del proyecto:

```powershell
cd C:\Users\Francisco\Desktop\ev3web
mvn spring-boot:run
```

## 🔧 Si No Funciona

1. **Cierra y vuelve a abrir PowerShell/CMD** (importante para que cargue las variables)
2. Verifica con: `mvn -version`
3. Si aún no funciona, reinicia tu computadora

## 💡 Alternativa: Usar un IDE

Si prefieres no instalar Maven manualmente, puedes usar:

- **IntelliJ IDEA** (Community Edition es gratis)
- **Eclipse** (gratis)
- **VS Code** con extensión Java

Estos IDEs manejan Maven automáticamente.



