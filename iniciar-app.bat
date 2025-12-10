    @echo off
chcp 65001 >nul
echo ========================================
echo Sistema de Prácticas Profesionales
echo ========================================
echo.

REM Configurar JAVA_HOME automáticamente
for /f "tokens=*" %%i in ('where java 2^>nul') do (
    set JAVA_PATH=%%i
    goto :found
)
:found
if defined JAVA_PATH (
    for %%i in ("%JAVA_PATH%") do set JAVA_HOME=%%~dpi..
    set JAVA_HOME=%JAVA_HOME:\bin=%
    echo JAVA_HOME detectado: %JAVA_HOME%
) else (
    echo ERROR: Java no encontrado en el PATH
    pause
    exit /b 1
)

echo.
echo Iniciando aplicación...
echo Esto puede tardar varios minutos la primera vez (descargando dependencias)
echo.
echo Presiona Ctrl+C para detener la aplicación
echo.

REM Ejecutar con Maven Wrapper
call mvnw.cmd spring-boot:run

pause

