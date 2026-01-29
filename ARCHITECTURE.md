# 🏗️ Architecture Détaillée du Projet

## Vue d'Ensemble

```
┌─────────────────────────────────────────────────────────────┐
│                    Partage d'Écran à Distance               │
│                      (ProG3Trinôme)                         │
└─────────────────────────────────────────────────────────────┘

┌──────────────────────┐              ┌──────────────────────┐
│   CLIENT             │              │   SERVEUR            │
│  (client package)    │◄────────────►│  (server package)    │
│                      │  Port 5000   │                      │
│  ClientMain          │              │  ServerMain          │
│  ClientGUI (Swing)   │              │  ClientHandler       │
│  ClientConnection    │              │  CommandReceiver     │
│  ScreenReceiver      │              │  ScreenSender        │
│  CommandSender       │              │                      │
└──────────────────────┘              └──────────────────────┘
        ▲                                      ▲
        │                                      │
        └──────────────────────────────────────┘
         
        ┌──────────────────────────────────────┐
        │    Shared Utilities (utils package) │
        │ NetworkUtils                         │
        │ ScreenCapture                        │
        │ RobotController                      │
        │ ChatHandler                          │
        └──────────────────────────────────────┘
        
        ┌──────────────────────────────────────┐
        │    GUI Components (gui package)      │
        │ ClientGUI                            │
        │ ServerGUI                            │
        │ ScreenPanel                          │
        └──────────────────────────────────────┘
```

## Flux de Données

### 1️⃣ Connexion Initiale

```
CLIENT                              SERVEUR
   │                                   │
   ├─── Socket (TCP) ──────────────────┤
   │                                   │
   └─── Attendre ◄────── Bienvenue ────┤
```

### 2️⃣ Flux Écran (Serveur → Client)

```
SERVEUR                             CLIENT
   │                                   │
   ├─ Capturer écran                   │
   ├─ Compresser PNG                   │
   └─ Envoyer ──────────────────────── ├─ Recevoir
                                       ├─ Convertir en image
                                       ├─ Afficher dans GUI
                                       └─ Repaint
   (Toutes les 100ms)
```

### 3️⃣ Flux Commandes (Client → Serveur)

```
CLIENT                              SERVEUR
   │                                   │
   ├─ Mouvement souris                 │
   ├─ Encoder commande                 │
   └─ Envoyer ─────────────────────────├─ Recevoir
                                       ├─ Parser
                                       ├─ Exécuter avec Robot
                                       └─ Appliquer action
```

## Architecture des Packages

### 📦 server/

**ServerMain.java**
- Point d'entrée principal
- Crée un ServerSocket sur le port 5000
- Accepte les connexions clients en boucle
- Lance un ClientHandler pour chaque client

```java
ServerSocket:5000
    ├─ Client 1 → ClientHandler (Thread 1)
    ├─ Client 2 → ClientHandler (Thread 2)
    └─ Client N → ClientHandler (Thread N)
```

**ClientHandler.java**
- Gère un client spécifique
- Orchestre ScreenSender et CommandReceiver
- Coordonne l'envoi/réception

```
ClientHandler
    ├─ ScreenSender (Thread)
    │   └─ Capture → Envoyer toutes les 100ms
    └─ CommandReceiver (Thread)
        └─ Écouter → Exécuter commandes
```

**ScreenSender.java**
- Boucle infinie de capture
- Utilise ScreenCapture pour capturer
- Utilise NetworkUtils pour envoyer

**CommandReceiver.java**
- Écoute les commandes du client
- Parse le type de commande
- Exécute avec RobotController

### 👤 client/

**ClientMain.java**
- Point d'entrée du client
- Lance ClientGUI dans le thread Swing

**ClientGUI.java**
- Interface Swing principale
- Panneau de contrôle (connexion)
- Écran distant (ScreenPanel)
- Zone de chat
- Listeners souris/clavier

**ClientConnection.java**
- Gère la connexion au serveur
- Crée le socket
- Lance ScreenReceiver
- Fournit CommandSender

**ScreenReceiver.java**
- Boucle d'écoute du flux vidéo
- Reçoit les images PNG
- Met à jour ScreenPanel

**CommandSender.java**
- Méthodes synchronisées pour chaque commande
- Envoie les commandes au serveur

### 🎨 gui/

**ClientGUI.java**
- Frame principal
- BorderLayout : haut (contrôle) + centre (écran + chat)
- JSplitPane : écran (gauche) + chat (droite)
- Listeners complètes

**ServerGUI.java**
- Frame pour le serveur
- Boutons start/stop
- Zone de logs

**ScreenPanel.java**
- JPanel spécialisé
- Affiche la BufferedImage
- Redimensionne automatiquement
- Double buffering intégré (Swing)

### 🛠️ utils/

**NetworkUtils.java**
- Méthodes statiques pour réseau
- sendBytes, receiveBytes
- sendMessage, receiveMessage
- sendImage, receiveImage

**ScreenCapture.java**
- Capture d'écran avec Robot
- PNG compression/decompression
- Conversion BufferedImage ↔ byte[]

**RobotController.java**
- Wrapper autour de Robot
- Mouvement souris
- Clics (gauche, droit, double)
- Scroll
- Frappe de caractères

**ChatHandler.java**
- Messages de chat
- Diffusion (future)

## Modèle de Threads

### Côté Serveur

```
Main Thread
    └─ ServerSocket.accept()
       ├─ ClientHandler (Client 1)
       │   ├─ ScreenSender
       │   └─ CommandReceiver
       ├─ ClientHandler (Client 2)
       │   ├─ ScreenSender
       │   └─ CommandReceiver
       └─ ...
```

### Côté Client

```
Main Thread (Swing)
    ├─ ClientGUI (EDT)
    │   ├─ Listeners
    │   └─ Repaint
    └─ ScreenReceiver (Thread séparé)
        └─ Recevoir images
```

## Protocole Réseau

### Format des Messages

#### Images (Serveur → Client)
```
[INT: taille en bytes][BYTES: données PNG]

Exemple :
00 01 4C 89 [... 340073 bytes de PNG ...]
```

#### Commandes (Client → Serveur)
```
[UTF: type_commande][paramètres spécifiques]

Exemples :
MOUSE_MOVE [INT: x][INT: y]
LEFT_CLICK [INT: x][INT: y]
SCROLL [INT: x][INT: y][INT: amount]
TYPE_STRING [UTF: texte]
PRESS_KEY [INT: keyCode]
```

## Diagramme de Séquence

### Connexion et Premier Écran

```
Client                  Server
  │                        │
  ├─── Socket Connect ──────→
  │                        │
  │←── Bienvenue Message ───┤
  │                        │
  │                 ┌─ ScreenSender lance
  │                 │
  │← Image (PNG) ────────────┤
  │                        │
  │                 ┌─ Capture écran
  │                 │
  │← Image (PNG) ────────────┤
  │                        │
  │─── MOUSE_MOVE x,y ──────→
  │                 └─ Exécute
  │                        │
  │← Image (PNG) ────────────┤
```

## Synchronisation et Concurrence

### ClientHandler
```java
run() {
    ScreenSender sender = ...
    CommandReceiver receiver = ...
    
    Thread senderThread = new Thread(sender);
    Thread receiverThread = new Thread(receiver);
    
    senderThread.start();
    receiverThread.start();
    
    // Attendre l'arrêt
    while(running) { sleep(100); }
}
```

### CommandSender
```java
// Chaque méthode est synchronized pour éviter
// les data races sur le socket
public synchronized void sendMouseMove(int x, int y) {
    // Envoyer via le même socket
}
```

## Gestion des Erreurs

### Fermeture Propre

```
Erreur ──→ Fermer Socket
       ──→ Arrêter Threads
       ──→ Libérer Ressources
       ──→ Logger l'erreur
```

### Reconnexion

```
Déconnexion détectée
    ├─ Arrêter ScreenReceiver
    ├─ Fermer Socket
    ├─ Afficher erreur dans GUI
    └─ Permettre reconnexion
```

## Performance et Optimisations

### Compression Images
- PNG : ~100KB pour un écran full HD
- Ratio de compression : 95%
- Sans perte, idéal pour contrôle

### Refresh Rate
- 100ms = 10 FPS (configurable)
- Bon équilibre responsivité/bande passante
- Adapté aux réseaux locaux

### Threading
- Lecteur et écrivain séparés
- Pas de blocage mutuel
- Shutdown gracieux

### Mémoire
- Pas de memory leak
- Images libérées après affichage
- Fermeture propre des ressources

## Extension Future (Architecture)

### Chiffrement
```
Ajouter une couche entre Socket et NetworkUtils
    SSLSocket wrapper
    Encryption/Decryption
```

### Compression Vidéo
```
Remplacer PNG par H.264
    VideoEncoder
    VideoDecoder
```

### Multi-Résolution
```
Adapter la qualité au réseau
    Quality Monitor
    Dynamic Scaling
```

### Authentification
```
ClientHandler
    ├─ Authentifier client
    ├─ Générer token
    └─ Valider à chaque commande
```

---

## 📊 Récapitulatif des Responsabilités

| Classe | Responsabilité |
|--------|-----------------|
| **ServerMain** | Accepter connexions |
| **ClientHandler** | Gérer 1 client |
| **ScreenSender** | Envoyer écran |
| **CommandReceiver** | Recevoir commandes |
| **ClientMain** | Démarrer client |
| **ClientGUI** | Interface utilisateur |
| **ClientConnection** | Connexion serveur |
| **ScreenReceiver** | Recevoir écran |
| **CommandSender** | Envoyer commandes |
| **NetworkUtils** | Communication réseau |
| **ScreenCapture** | Capture d'écran |
| **RobotController** | Exécuter actions |
| **ChatHandler** | Chat (framework) |

---

**Cette architecture est scalable et extensible ! 🚀**
