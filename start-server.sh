#!/bin/bash

# Script de lancement du serveur

echo "================================"
echo "Serveur - Partage d'Écran"
echo "================================"
echo ""

cd "$(dirname "$0")"

# Vérifier si les fichiers compilés existent
if [ ! -d "out" ]; then
    echo "Compilation des fichiers Java..."
    mkdir -p out
    javac -d out src/main/java/**/*.java
    echo "Compilation terminée !"
    echo ""
fi

echo "Démarrage du serveur sur le port 5000..."
echo "En attente de clients..."
echo ""

java -cp out server.ServerMain
