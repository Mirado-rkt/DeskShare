@echo off
REM Script de lancement du serveur (Windows)

echo ================================
echo Serveur - Partage d'Ecran
echo ================================
echo.

cd /d "%~dp0"

REM Verifier si les fichiers compiles existent
if not exist "out" (
    echo Compilation des fichiers Java...
    mkdir out
    javac -d out src\main\java\**\*.java
    echo Compilation terminee !
    echo.
)

echo Demarrage du serveur sur le port 5000...
echo En attente de clients...
echo.

java -cp out server.ServerMain
pause
