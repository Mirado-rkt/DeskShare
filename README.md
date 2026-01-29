# Partage d'Écran à Distance - ProG3Trinôme

Une application Java complète pour le partage d'écran en temps réel avec contrôle de la souris et du clavier à distance, incluant un système de chat intégré.

## 📋 Table des Matières

- [Caractéristiques](#caractéristiques)
- [Architecture](#architecture)
- [Prérequis](#prérequis)
- [Installation](#installation)
- [Utilisation](#utilisation)
- [Structure du Projet](#structure-du-projet)
- [Composants Principaux](#composants-principaux)
- [Documentation Technique](#documentation-technique)

## ✨ Caractéristiques

### Serveur
- ✅ Accepte les connexions clients
- ✅ Capture l'écran en temps réel (PNG compressé)
- ✅ Envoie l'écran au client 10 fois par seconde
- ✅ Reçoit et exécute les commandes du client
- ✅ Gestion des threads pour plusieurs clients
- ✅ Contrôle de la souris et du clavier via Robot

### Client
- ✅ Connexion au serveur avec interface simple
- ✅ Affichage de l'écran distant en temps réel
- ✅ Envoi des mouvements de souris
- ✅ Clics gauche et droit
- ✅ Scroll de la souris
- ✅ Frappe de touches au clavier
- ✅ Interface Swing fluide et réactive
- ✅ Chat intégré

### Interface Graphique
- ✅ Interface Swing moderne et intuitive
- ✅ Panneau de contrôle pour la connexion
- ✅ Affichage redimensionnable de l'écran distant
- ✅ Zone de chat intégrée
- ✅ Gestion propre de la déconnexion

## 🏗️ Architecture

### Modèle Client-Serveur

```
┌─────────────┐                    ┌─────────────┐
│   CLIENT    │ ◄────────────────► │   SERVEUR   │
│             │   Commandes        │             │
│ ClientGUI   │────────────────────► CommandRcv  │
│  - Capture  │   Écran            │  - Robot    │
│  - Envoi    │ ◄──────────────────  ScreenSend  │
└─────────────┘                    └─────────────┘
```

### Flux de Données

1. **Serveur → Client** : Flux vidéo (PNG compressés)
2. **Client → Serveur** : Commandes de contrôle (mouvement souris, clics, etc.)

## 📦 Prérequis

- **Java** : JDK 11 ou supérieur
- **Maven** : 3.6 ou supérieur (optionnel, le projet peut s'exécuter sans)
- **Système d'exploitation** : Windows, macOS, Linux
- **Permissions** : Accès à l'écran et aux entrées de la souris/clavier

## 🚀 Installation

### 1. Cloner le projet
```bash
git clone <url-du-repo>
cd ProG3trinome
```

### 2. Compiler avec Maven (optionnel)
```bash
mvn clean compile
```

### 3. Compiler avec javac
```bash
# Créer le répertoire de sortie
mkdir -p out

# Compiler tous les fichiers
javac -d out src/main/java/**/*.java
```

## 💻 Utilisation

### Démarrer le Serveur

```bash
java -cp out server.ServerMain
```

**Ou avec Maven :**
```bash
mvn exec:java -Dexec.mainClass="server.ServerMain"
```

Le serveur s'exécute sur le **port 5000** par défaut et attend les connexions clients.

### Démarrer le Client

```bash
java -cp out client.ClientMain
```

**Ou avec Maven :**
```bash
mvn exec:java -Dexec.mainClass="client.ClientMain"
```

### Utiliser l'Interface Client

1. **Connexion** :
   - Entrer l'adresse du serveur (ex : `localhost` ou une adresse IP)
   - Entrer le port (par défaut : `5000`)
   - Cliquer sur "Connecter"

2. **Contrôle à Distance** :
   - **Mouvement souris** : Déplacer la souris sur l'écran distant
   - **Clic gauche** : Clic simple
   - **Clic droit** : Clic droit
   - **Double-clic** : Double-clic rapide
   - **Scroll** : Roulette souris
   - **Frappe** : Tous les caractères du clavier sont envoyés au serveur

3. **Chat** :
   - Taper un message dans la zone de chat
   - Appuyer sur Entrée ou cliquer sur "Envoyer"

4. **Déconnexion** :
   - Cliquer sur "Déconnecter"

## 📁 Structure du Projet

```
ProG3trinome/
├── pom.xml                          # Configuration Maven
├── README.md                        # Cette documentation
└── src/main/java/
    ├── server/                      # Code du serveur
    │   ├── ServerMain.java         # Point d'entrée du serveur
    │   ├── ClientHandler.java      # Gestion d'un client
    │   ├── ScreenSender.java       # Envoi de l'écran
    │   └── CommandReceiver.java    # Réception des commandes
    ├── client/                      # Code du client
    │   ├── ClientMain.java         # Point d'entrée du client
    │   ├── ClientConnection.java   # Connexion au serveur
    │   ├── ScreenReceiver.java     # Réception de l'écran
    │   └── CommandSender.java      # Envoi des commandes
    ├── gui/                         # Interface graphique
    │   ├── ClientGUI.java          # Interface client
    │   ├── ServerGUI.java          # Interface serveur
    │   └── ScreenPanel.java        # Panneau d'affichage
    └── utils/                       # Utilitaires
        ├── NetworkUtils.java       # Réseau (envoi/réception)
        ├── ScreenCapture.java      # Capture d'écran
        ├── RobotController.java    # Contrôle de la souris/clavier
        └── ChatHandler.java        # Gestion du chat
```

## 🔧 Composants Principaux

### Côté Serveur

#### **ServerMain.java**
- Point d'entrée du serveur
- Accepte les connexions entrantes
- Lance un thread pour chaque client
- Gère l'arrêt propre du serveur

#### **ClientHandler.java**
- Gère la communication avec un client
- Lance les threads ScreenSender et CommandReceiver
- Coordonne l'envoi de l'écran et la réception des commandes

#### **ScreenSender.java**
- Capture l'écran toutes les 100ms
- Compresse l'image en PNG
- Envoie au client via le réseau

#### **CommandReceiver.java**
- Reçoit les commandes du client
- Interprète le type de commande
- Exécute l'action via RobotController

### Côté Client

#### **ClientMain.java**
- Point d'entrée du client
- Lance l'interface graphique

#### **ClientGUI.java**
- Interface Swing complète
- Gestion de la connexion
- Affichage de l'écran distant
- Zone de chat intégrée
- Listeners pour la souris et le clavier

#### **ClientConnection.java**
- Gère la connexion au serveur
- Lance ScreenReceiver et CommandSender
- Fournit l'accès aux composants de communication

#### **ScreenReceiver.java**
- Reçoit les images PNG du serveur
- Convertit les données en BufferedImage
- Notifie l'interface GUI pour la mise à jour

#### **CommandSender.java**
- Envoie les commandes souris et clavier
- Synchronisé pour éviter les conditions de course
- Supporte tous les types de commandes

### Utilitaires

#### **NetworkUtils.java**
- Envoi/réception de bytes
- Envoi/réception de messages
- Envoi/réception d'images

#### **ScreenCapture.java**
- Capture l'écran entier ou partiel
- Compression PNG
- Conversion image ↔ bytes

#### **RobotController.java**
- Mouvement de la souris
- Clics (gauche, droit, double)
- Scroll
- Frappe de caractères

#### **ChatHandler.java**
- Envoi de messages de chat
- Réception de messages
- Diffusion à plusieurs clients (futur)

## 📊 Protocole Réseau

### Format des Commandes

Toutes les commandes suivent le format :
```
[TYPE_COMMANDE] [PARAMÈTRES]
```

### Types de Commandes

| Commande | Paramètres | Description |
|----------|-----------|-------------|
| `MOUSE_MOVE` | `x, y` | Déplacer la souris |
| `LEFT_CLICK` | `x, y` | Clic gauche |
| `RIGHT_CLICK` | `x, y` | Clic droit |
| `DOUBLE_CLICK` | `x, y` | Double-clic |
| `SCROLL` | `x, y, amount` | Scroll vertical |
| `TYPE_STRING` | `text` | Taper du texte |
| `PRESS_KEY` | `keyCode` | Appuyer sur une touche |
| `DISCONNECT` | - | Demander la déconnexion |
| `CHAT` | `message` | Message de chat |

### Flux Vidéo

```
Server → Client : [IMAGE_LENGTH(4 bytes)][IMAGE_DATA(PNG)]
```

## 🎯 Fonctionnalités Principales

### ✅ Implémentées

- Capture et transmission d'écran en temps réel
- Contrôle complet de la souris et du clavier
- Interface graphique Swing intuitive
- Gestion des connexions multiples (serveur)
- Chat intégré (framework)
- Compressage PNG automatique
- Gestion des erreurs réseau

### 🔄 Futures Améliorations

- [ ] Compression vidéo avancée (codec H.264)
- [ ] Support du son
- [ ] Authentification et chiffrement
- [ ] Support du multi-moniteurs
- [ ] Enregistrement de session
- [ ] Notifications système
- [ ] Support des tablettes/téléphones
- [ ] Interface web

## 📝 Notes Importantes

### Sécurité
- ⚠️ Cette application n'a **pas de chiffrement** - à utiliser uniquement sur un réseau sûr
- ⚠️ Aucune authentification - n'importe qui peut se connecter au serveur

### Performance
- Refresh rate : 10 FPS (configurable dans ScreenSender.java)
- Compression PNG sans perte
- Adapté aux réseaux locaux

### Compatibilité
- Fonctionne sur Windows, macOS, Linux
- Peut nécessiter des permissions élevées pour Robot

## 🐛 Dépannage

### Le client ne peut pas se connecter
```
1. Vérifier que le serveur est en cours d'exécution
2. Vérifier l'adresse IP/hostname
3. Vérifier le port (5000 par défaut)
4. Vérifier le firewall
```

### L'écran distant est noir
```
1. Vérifier que l'écran du serveur n'est pas verrouillé
2. Relancer la connexion
3. Vérifier les logs du serveur pour les erreurs
```

### Souris lente ou décalée
```
1. Vérifier la qualité de la connexion réseau
2. Réduire le taux de rafraîchissement si nécessaire
3. Fermer les applications consommatrices de ressources
```

## 👥 Équipe

Projet réalisé par un trinôme pour le cours de Programmation 3.

## 📄 Licence

Ce projet est fourni à titre éducatif.

## 📧 Support

Pour toute question ou problème, veuillez consulter la documentation en ligne ou contacter les auteurs.

---

**Version** : 1.0.0  
**Date** : 26 janvier 2026  
**Langage** : Java 11+
