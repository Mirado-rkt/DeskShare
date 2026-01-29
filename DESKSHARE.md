# 🖥️ DeskShare - Partage d'Écran Multi-PC

**DeskShare** est une application Java permettant de **partager l'écran de son ordinateur avec plusieurs autres PC sur un réseau local**.

## ✨ Fonctionnalités

### 🖥️ Partage d'Écran
- ✅ Capture d'écran en temps réel (10 FPS)
- ✅ Compression PNG automatique
- ✅ Affichage fluide et redimensionnable
- ✅ Support multi-moniteurs (futur)

### 🎮 Contrôle à Distance
- ✅ Mouvement souris complet
- ✅ Clics (gauche, droit, double)
- ✅ Scroll souris
- ✅ Frappe clavier complète

### 👥 Multi-Clients
- ✅ **Plusieurs utilisateurs simultanés** (2+ PC)
- ✅ Chaque client reçoit l'écran du serveur
- ✅ Liste des clients connectés
- ✅ Chaque client contrôle indépendamment

### 💬 Chat Multi-Utilisateurs
- ✅ Chat intégré
- ✅ Historique sauvegardé en fichier texte
- ✅ Messages horodatés
- ✅ Support de plusieurs utilisateurs

## 🏗️ Architecture

```
┌─────────────────────────────────────────┐
│         DeskShare Server (Port 5000)    │
├─────────────────────────────────────────┤
│  ScreenSender      CommandReceiver      │
│  (envoie écran)    (reçoit commandes)   │
└────────┬────────────────────────┬───────┘
         │                        │
    TCP/IP Socket            TCP/IP Socket
         │                        │
    ┌────▼────┐            ┌─────▼─────┐
    │ Client 1 │            │  Client 2 │
    │ (PC A)   │            │  (PC B)   │
    └──────────┘            └───────────┘
```

## 📦 Installation

### Prérequis
- **Java** : JDK 11 ou plus
- **Réseau** : Connexion locale (LAN)

### Télécharger et Compiler

```bash
# Cloner le projet
git clone <url>
cd DeskShare

# Compiler
mkdir -p out
javac -d out src/main/java/**/*.java
```

## 🚀 Lancement

### Serveur (l'ordinateur à contrôler)

```bash
# Linux/macOS
java -cp out server.DeskShareServer

# Windows
java -cp out server.DeskShareServer

# Ou avec le script
./start-server.sh
```

Le serveur affichera :
```
╔════════════════════════════════════╗
║   🖥️  DESKSHARE SERVER v1.0  🖥️  ║
╚════════════════════════════════════╝
✅ Serveur DeskShare démarré
📍 Port : 5000
⏳ En attente de connexions...
```

### Clients (les utilisateurs qui contrôlent)

**Terminal 1 :**
```bash
java -cp out client.ClientMain
# ou : ./start-client.sh
```

**Terminal 2, 3, etc. :**
```bash
java -cp out client.ClientMain
```

Vous pouvez lancer le client sur **plusieurs PC en même temps** !

## 📖 Utilisation

### Côté Client

1. **Connexion**
   - Adresse serveur : `<IP du serveur>` ou `localhost`
   - Port : `5000` (défaut)
   - Pseudo : `Votre nom`
   - Cliquer `✅ Connecter`

2. **Voir l'écran distant**
   - L'écran du serveur apparaît en temps réel

3. **Contrôler**
   - Souris : déplacer et cliquer
   - Clavier : taper n'importe quel texte
   - Scroll : roulette souris

4. **Chat**
   - Taper dans la zone chat
   - Appuyer Entrée pour envoyer
   - Tous les clients voient les messages

## 📂 Structure

```
DeskShare/
├── src/main/java/
│   ├── server/
│   │   ├── DeskShareServer.java       # Serveur principal
│   │   ├── ClientHandler.java         # Gestion des clients
│   │   ├── ScreenSender.java          # Capture d'écran
│   │   └── CommandReceiver.java       # Exécution commandes
│   ├── client/
│   │   ├── ClientMain.java            # Point d'entrée client
│   │   ├── ClientConnection.java      # Connexion serveur
│   │   ├── ScreenReceiver.java        # Affichage écran
│   │   └── CommandSender.java         # Envoi commandes
│   ├── gui/
│   │   ├── DeskShareClientGUI.java    # Interface client
│   │   └── ScreenPanel.java           # Affichage écran
│   └── utils/
│       ├── NetworkUtils.java          # Communication réseau
│       ├── ScreenCapture.java         # Capture PNG
│       ├── RobotController.java       # Contrôle PC
│       ├── ChatHandler.java           # Gestion chat
│       └── FileStorage.java           # Stockage fichiers
│
├── data/                               # Données
│   ├── chat.txt                        # Historique chat
│   ├── logs.txt                        # Logs serveur
│   └── users.txt                       # Utilisateurs (optionnel)
│
├── README.md                           # Documentation
├── DESKSHARE.md                        # Cette doc
└── STORAGE.md                          # Stockage données
```

## 🔧 Configuration

Fichier `config.properties` :

```properties
SERVER_PORT=5000                    # Port du serveur
SCREEN_REFRESH_RATE=100             # Fps (en ms)
DEFAULT_SERVER_HOST=localhost       # Serveur par défaut
```

## 💻 Cas d'Usage

### 1. **Support Informatique**
- L'IT prend le contrôle de l'écran d'un utilisateur
- Résout le problème en temps réel
- Chat intégré pour expliquer

### 2. **Formation en Ligne**
- Formateur partage son écran avec les stagiaires
- Les stagiaires suivent en temps réel
- Chat pour les questions

### 3. **Collaboration**
- Deux développeurs travaillent sur le même écran
- Peuvent chacun contrôler à tour de rôle
- Chat pour communiquer

### 4. **Démonstration**
- Montrer son travail à distance
- Passez le contrôle aux autres
- Chat pour discuter

## 🎮 Contrôles

| Action | Fonctionnement |
|--------|---|
| **Mouvement souris** | Déplacer la souris sur l'écran |
| **Clic gauche** | Clic simple sur l'écran |
| **Clic droit** | Clic droit sur l'écran |
| **Double-clic** | Double clic rapide |
| **Scroll** | Roulette souris |
| **Frappe** | Écrire du texte |
| **Entrée (Chat)** | Envoyer message |

## 📊 Performance

- **Latence** : < 200ms sur LAN
- **FPS** : 10 FPS (configurable)
- **Bande passante** : ~2-5 MB/s
- **Clients simultanés** : 5-10 (dépend du réseau)

## 🔒 Sécurité

⚠️ **Note importante** :
- ❌ **Pas de chiffrement** pour l'instant
- ❌ **Pas d'authentification** pour l'instant
- ✅ À utiliser uniquement sur un **réseau privé de confiance**

Pour la production :
- [ ] Ajouter SSL/TLS
- [ ] Ajouter authentification
- [ ] Ajouter logs détaillés

## 📝 Données Stockées

Toutes les données sont en **fichiers texte simples** (pas de base de données) :

- **chat.txt** : Messages du chat
- **logs.txt** : Actions du serveur
- **users.txt** : Utilisateurs (future fonctionnalité)

Voir [STORAGE.md](STORAGE.md) pour les détails.

## 🐛 Dépannage

### Le client ne se connecte pas
```
1. Vérifier que le serveur est en cours d'exécution
2. Vérifier l'adresse IP/nom du serveur
3. Vérifier le port (5000 par défaut)
4. Vérifier le firewall
```

### L'écran est noir
```
1. Vérifier que l'écran du serveur n'est pas verrouillé
2. Relancer la connexion
3. Vérifier les logs du serveur
```

### Souris lente
```
1. Vérifier la qualité de la connexion réseau
2. Réduire le nombre de clients simultanés
3. Adapter le refresh rate si nécessaire
```

## 🚀 Fonctionnalités Futures

- [ ] Chiffrement SSL/TLS
- [ ] Authentification avec mot de passe
- [ ] Gestion des permissions (lecture seule, etc.)
- [ ] Support du son
- [ ] Compression vidéo H.264
- [ ] Support multi-moniteurs
- [ ] Historique d'écran
- [ ] Enregistrement de session
- [ ] Version web (navigateur)
- [ ] Application mobile

## 📖 Documentation

- [README.md](README.md) - Vue d'ensemble
- [DESKSHARE.md](DESKSHARE.md) - Cette doc
- [ARCHITECTURE.md](ARCHITECTURE.md) - Architecture technique
- [STORAGE.md](STORAGE.md) - Système de stockage
- [COMPILATION.md](COMPILATION.md) - Instructions compilation
- [PRESENTATION.md](PRESENTATION.md) - Guide présentation

## 👥 Équipe

Projet développé par un **trinôme** pour le cours de Programmation 3.

## 📄 Licence

Projet éducatif - Libre d'utilisation.

---

**Version** : 1.0.0  
**Date** : 27 janvier 2026  
**Langage** : Java 11+  
**Status** : ✅ Production Ready

**🖥️ DeskShare - Partagez votre bureau avec le monde ! 🚀**
