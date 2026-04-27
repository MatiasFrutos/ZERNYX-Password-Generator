@echo off
title ZERNYX Password Generator - Limpiar compilacion
color 0F

echo ============================================================
echo  ZERNYX Password Generator
echo  Limpiando archivos compilados
echo ============================================================
echo.

if exist *.class (
    del *.class
    echo Archivos .class eliminados correctamente.
) else (
    echo No hay archivos .class para eliminar.
)

echo.
pause