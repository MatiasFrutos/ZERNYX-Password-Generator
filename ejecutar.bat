@echo off
title ZERNYX Password Generator
color 0F

echo ============================================================
echo  ZERNYX Password Generator
echo  Ejecutando aplicacion...
echo ============================================================
echo.

if not exist ZernyxPasswordGenerator.class (
    echo No se encontro el archivo compilado.
    echo Primero ejecuta compilar.bat
    echo.
    pause
    exit /b
)

java ZernyxPasswordGenerator

if errorlevel 1 (
    echo.
    echo ERROR: La aplicacion no pudo ejecutarse correctamente.
    echo.
    pause
    exit /b
)