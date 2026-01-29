# 📊 Guide de Présentation Orale

## Structure de la Présentation (15-20 minutes)

### 1. **Introduction** (2 minutes)
- Contexte : Partage d'écran à distance
- Objectif : Application fonctionnelle et complète
- Équipe : Trinôme ProG3

### 2. **Démonstration en direct** (5-7 minutes)
- Lancer le serveur
- Lancer le client
- Montrer la capture d'écran en temps réel
- Tester les contrôles souris et clavier
- Montrer le chat intégré

### 3. **Architecture Technique** (4 minutes)

#### Modèle Client-Serveur
```
Serveur                           Client
├── Accepte connexions            ├── Connexion
├── Capture écran (PNG)           ├── Affiche écran
├── Reçoit commandes              └── Envoie commandes
└── Exécute via Robot
```

#### Composants Principaux
- **Réseau** : TCP/IP avec Java Sockets
- **Vidéo** : Capture d'écran + compression PNG
- **Contrôle** : Robot pour souris/clavier
- **GUI** : Swing pour interface fluide

### 4. **Points Forts** (3 minutes)

#### ✅ Fonctionnalités Complètes
- [x] Capture d'écran en temps réel (10 FPS)
- [x] Contrôle souris complet (mouvement, clics, scroll)
- [x] Contrôle clavier (frappe et touches spéciales)
- [x] Chat intégré
- [x] Interface Swing propre
- [x] Gestion des connexions multiples (côté serveur)

#### ✅ Qualité du Code
- Bien structuré et organisé
- Documenté (Javadoc)
- Gestion des erreurs propre
- Threads bien gérés
- Facile à maintenir et étendre

#### ✅ Performance
- Compression PNG automatique
- Refresh rate configurable
- Réseau optimisé
- Pas de lag notable sur LAN

### 5. **Détails Techniques** (3-4 minutes)

#### Protocole Réseau
```
CLIENT → SERVEUR
[COMMANDE_TYPE] [PARAMÈTRES]

Exemples :
MOUSE_MOVE 100 200
LEFT_CLICK 500 300
PRESS_KEY 65 (A)

SERVER → CLIENT
[TAILLE_IMAGE][DONNÉES_PNG]
```

#### Classe d'architecture importante
- **ScreenCapture.java** : Capture et compression
- **RobotController.java** : Exécution des commandes
- **NetworkUtils.java** : Communication réseau
- **ClientHandler.java** : Gestion multi-clients

### 6. **Cas d'Usage** (2 minutes)

#### Utilisation Pratique
1. **Support IT à distance**
   - Technicien prend le contrôle du poste utilisateur
   - Diagnostic et résolution de problèmes

2. **Formation en ligne**
   - Formateur montre son écran
   - Stagiaire peut interagir directement

3. **Collaboration**
   - Partage d'écran pour discutir
   - Chat intégré pour communication
   - Prise de contrôle pour démonstration

### 7. **Améliorations Futures** (1-2 minutes)

#### Court terme
- Amélioration du chat (historique, utilisateurs)
- Chiffrement SSL/TLS
- Authentification

#### Long terme
- Compression vidéo H.264
- Son
- Multi-moniteurs
- Applications mobiles

## 🎬 Script de Démonstration

### Avant la présentation
```bash
# Terminal 1 : Préparer le serveur
./start-server.sh
# [Laisser tourner]

# Terminal 2 : Préparer le client
./start-client.sh
# [Attendre l'interface]
```

### Pendant la présentation

1. **Montrer le démarrage** (30 sec)
   - Logs du serveur qui démarre
   - Interface cliente qui apparaît

2. **Effectuer la connexion** (30 sec)
   - Cliquer sur "Connecter"
   - Montrer le message "Connecté au serveur"

3. **Contrôles souris** (1 min)
   - Déplacer la souris → montrer le déplacement
   - Cliquer sur des éléments → montrer l'exécution
   - Scroll → montrer l'effet

4. **Contrôles clavier** (30 sec)
   - Taper du texte quelque part
   - Montrer que ça s'affiche côté serveur

5. **Chat** (30 sec)
   - Envoyer un message
   - Montrer l'interface

6. **Fermeture** (30 sec)
   - Déconnecter le client
   - Montrer l'arrêt gracieux

## 💡 Points à Souligner

### Ce qui marche bien
- ✅ Communication réseau fluide
- ✅ Latence acceptable (< 200ms)
- ✅ Interface intuitive
- ✅ Gestion des erreurs
- ✅ Code documenté et propre

### Défis relevés
- 🔧 Synchronisation des threads
- 🔧 Compression des images
- 🔧 Gestion des pixels
- 🔧 Architecture multi-clients

## 📋 Questions Possibles

### "Pourquoi PNG et pas H.264 ?"
- PNG : Sans perte, simple, portable
- H.264 : Compression meilleure mais complexe, nécessite codec
- PNG suffisant pour démonstration, H.264 pour production

### "Comment ça marche sur des réseaux lents ?"
- Compression PNG réduit la bande passante
- Refresh rate configurable
- Peut adapter la qualité dynamiquement (futur)

### "Et la sécurité ?"
- ⚠️ Actuellement : aucune
- Futur : SSL/TLS + authentification
- À base de réseau privé pour l'instant

### "Pourquoi Java et pas Python/Node.js ?"
- Exigence du cours (Java)
- Robot accessible
- GUI native avec Swing
- Performance adéquate

### "Ça marche sur quels OS ?"
- Windows ✅
- macOS ✅
- Linux ✅
- Robot et Swing = cross-platform

## 🎯 Moments Clés à Mettre en Avant

1. **Au début** : Montrer que c'est complètement fonctionnel
2. **Au milieu** : Expliquer l'architecture
3. **À la fin** : Montrer la qualité du code

## ⏱️ Timing Optimal

| Phase | Durée |
|-------|--------|
| Intro | 2 min |
| Démo | 6 min |
| Archi | 4 min |
| Code | 3 min |
| Q&A | 4-5 min |
| **Total** | **20 min** |

---

## 🎥 Recommandations Techniques

### Pour la démonstration
- Utiliser 2 machines si possible (plus impressionnant)
- Ou 2 fenêtres sur la même machine
- Avoir un backup (vidéo pré-enregistrée)
- Tester la démo avant

### Équipement
- Projecteur/Écran
- Son (optionnel)
- Souris/Clavier (obligatoire)

### Timing
- Laisser le serveur démarrer en premier
- Laisser quelques secondes avant chaque action
- Parler pendant les chargements

---

**Bonne présentation ! 🚀**
