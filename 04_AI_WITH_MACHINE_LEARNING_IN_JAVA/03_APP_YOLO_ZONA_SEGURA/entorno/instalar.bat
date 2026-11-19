@echo off
title Instalador - Vision Artificial (Zona Segura)

echo ==========================================
echo        ENTORNO DE VISION ARTIFICIAL
echo              Python 3.12
echo ==========================================
echo.

py -3.12 --version >nul 2>&1
if errorlevel 1 (
    echo ERROR: No se encontro Python 3.12.
    echo Instala Python 3.12 de 64 bits y vuelve a ejecutar este archivo.
    echo Descarga: https://www.python.org/downloads/
    pause
    exit /b 1
)

echo Python 3.12 encontrado.
echo Configurando el entorno...
echo.

py -3.12 "%~dp0configurar.py"

if errorlevel 1 (
    echo.
    echo Ocurrio un error durante la instalacion.
) else (
    echo.
    echo Instalacion finalizada correctamente.
)

pause
