# Instructions de Compilation et Exécution

## 🔧 Prérequis

- **Java** : JDK 11+ (vérifier avec `java -version`)
- **Maven** : 3.6+ (optionnel, vérifier avec `mvn -version`)

## 📦 Compiler le Projet

### Option 1 : Avec javac (sans Maven)

```bash
# Créer le répertoire de sortie
mkdir -p out

# Compiler tous les fichiers Java
javac -d out src/main/java/**/*.java

# OU sur Windows (PowerShell)
javac -d out src\main\java\**\*.java
```

### Option 2 : Avec Maven

```bash
# Nettoyer et compiler
mvn clean compile

# Compiler uniquement
mvn compile
```

## 🚀 Exécuter le Projet

### Option 1 : Avec les scripts (recommandé)

**Linux/macOS :**
```bash
# Terminal 1 - Serveur
./start-server.sh

# Terminal 2 - Client
./start-client.sh
```

**Windows :**
```bash
# Terminal 1 - Serveur
start-server.bat

# Terminal 2 - Client
start-client.bat
```

### Option 2 : Avec Java directement

```bash
# Serveur
java -cp out server.ServerMain

# Client
java -cp out client.ClientMain
```

### Option 3 : Avec Maven

```bash
# Serveur (Terminal 1)
mvn exec:java -Dexec.mainClass="server.ServerMain"

# Client (Terminal 2)
mvn exec:java -Dexec.mainClass="client.ClientMain"
```

## 🐛 Dépannage de Compilation

### Erreur : "Cannot find symbol"

```
Solution : Vérifier les chemins des fichiers Java
- Windows : Utiliser \ au lieu de /
- Linux/macOS : Utiliser / correctement
```

### Erreur : "javac not found"

```
Solution : 
1. Installer le JDK (pas JRE)
2. Ajouter Java au PATH système
3. Redémarrer le terminal
```

### Erreur : "Port already in use"

```
Solution :
1. Fermer l'ancien serveur (Ctrl+C)
2. Attendre 30 secondes avant de redémarrer
3. OU changer le port dans ServerMain.java (ligne 11)
```

## 📊 Vérifier la Compilation

Après compilation, vérifier que le répertoire `out` contient :

```
out/
├── server/
│   ├── ServerMain.class
│   ├── ClientHandler.class
│   ├── ScreenSender.class
│   └── CommandReceiver.class
├── client/
│   ├── ClientMain.class
│   ├── ClientConnection.class
│   ├── ScreenReceiver.class
│   └── CommandSender.class
├── gui/
│   ├── ClientGUI.class
│   ├── ServerGUI.class
│   └── ScreenPanel.class
└── utils/
    ├── NetworkUtils.class
    ├── ScreenCapture.class
    ├── RobotController.class
    └── ChatHandler.class
```

## 🔍 Vérifier l'Installation Java

```bash
# Vérifier la version
java -version

# Vérifier le chemin
which java          # Linux/macOS
where java          # Windows (PowerShell)

# Vérifier le compilateur
javac -version
```

## 📝 Versions Testées

| Composant | Version | Statut |
|-----------|---------|--------|
| Java JDK | 11+ | ✅ Testé |
| Maven | 3.6+ | ✅ Optionnel |
| OS | Linux/Windows/macOS | ✅ Supporté |

## 💾 Clean Build (si problèmes)

```bash
# Supprimer les fichiers compilés
rm -rf out        # Linux/macOS
rmdir /s out      # Windows

# Recompiler
mkdir -p out
javac -d out src/main/java/**/*.java
```

## 🎯 Commandes Rapides

```bash
# Compiler + Serveur (1 commande)
mkdir -p out && javac -d out src/main/java/**/*.java && java -cp out server.ServerMain

# Compiler + Client (1 commande)
mkdir -p out && javac -d out src/main/java/**/*.java && java -cp out client.ClientMain
```

## 📚 Documentation Supplémentaire

- [README.md](README.md) - Documentation complète
- [QUICKSTART.md](QUICKSTART.md) - Démarrage rapide
- [PRESENTATION.md](PRESENTATION.md) - Guide de présentation

---

**Prêt à lancer ? Consultez [QUICKSTART.md](QUICKSTART.md) 🚀**
