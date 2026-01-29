#!/bin/bash

# Script de lancement du client

echo "================================"
echo "Client - Partage d'Écran"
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

echo "Démarrage du client..."
echo ""

java -cp out client.ClientMain
