@echo off
title ZERNYX Password Generator - Compilador
color 0F

echo ============================================================
echo  ZERNYX Password Generator
echo  Compilador Java
echo ============================================================
echo.

echo Verificando Java...
java -version
if errorlevel 1 (
    echo.
    echo ERROR: Java no esta instalado o no esta agregado al PATH.
    echo Instala Java JDK y volve a ejecutar este archivo.
    echo.
    pause
    exit /b
)

echo.
echo Verificando compilador javac...
javac -version
if errorlevel 1 (
    echo.
    echo ERROR: javac no esta disponible.
    echo Necesitas instalar JDK, no solo JRE.
    echo.
    pause
    exit /b
)

echo.
echo Limpiando compilaciones anteriores...
if exist *.class del *.class

echo.
echo Compilando ZernyxPasswordGenerator.java...
javac ZernyxPasswordGenerator.java

if errorlevel 1 (
    echo.
    echo ERROR: No se pudo compilar el proyecto.
    echo Revisa el archivo Java.
    echo.
    pause
    exit /b
)

echo.
echo ============================================================
echo  Compilacion finalizada correctamente.
echo ============================================================
echo.
echo Para ejecutar la aplicacion usa:
echo ejecutar.bat
echo.
pause