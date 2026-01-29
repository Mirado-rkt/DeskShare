@echo off
REM Script de lancement du client (Windows)

echo ================================
echo Client - Partage d'Ecran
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

echo Demarrage du client...
echo.

java -cp out client.ClientMain
pause
