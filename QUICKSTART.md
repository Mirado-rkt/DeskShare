# 🚀 Guide de Démarrage Rapide

## Sur Linux/macOS

### Terminal 1 - Démarrer le serveur
```bash
./start-server.sh
```

### Terminal 2 - Démarrer le client
```bash
./start-client.sh
```

## Sur Windows

### Invite de commandes 1 - Démarrer le serveur
```bash
start-server.bat
```

### Invite de commandes 2 - Démarrer le client
```bash
start-client.bat
```

## Étapes d'utilisation

1. **Démarrer le serveur** (Terminal 1)
   - Vous verrez : `Serveur démarré sur le port 5000`
   - Et : `En attente de connexions clients...`

2. **Démarrer le client** (Terminal 2)
   - L'interface graphique s'ouvre automatiquement

3. **Connecter le client au serveur**
   - Adresse : `localhost` (si sur la même machine)
   - Port : `5000` (défaut)
   - Cliquer sur "Connecter"

4. **Contrôler l'écran distant**
   - Déplacer la souris : La souris se déplace sur l'écran du serveur
   - Cliquer : Le clic est exécuté sur le serveur
   - Taper : Le texte est envoyé au serveur
   - Scroll : La roulette souris fonctionne

5. **Utiliser le chat** (optionnel)
   - Taper un message et appuyer sur Entrée

## Dépannage Rapide

| Problème | Solution |
|----------|----------|
| "Port déjà utilisé" | Fermer l'ancien serveur ou changer le port |
| "Connexion refusée" | Vérifier que le serveur est lancé |
| "L'écran est noir" | Vérifier que l'écran du serveur n'est pas verrouillé |
| "Souris lente" | Vérifier la connexion réseau |

## Troubleshooting Avancé

### Compiler manuellement
```bash
mkdir -p out
javac -d out src/main/java/**/*.java
```

### Lancer sans les scripts
```bash
# Serveur
java -cp out server.ServerMain

# Client
java -cp out client.ClientMain
```

### Voir les logs détaillés
Les deux applications affichent les logs en console.

---

✅ **Projet complètement fonctionnel !**

Pour plus d'informations, consulter [README.md](README.md)
