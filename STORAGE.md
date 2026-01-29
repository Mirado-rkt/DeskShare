# 📁 Système de Stockage en Fichiers Texte

Ce projet n'utilise **PAS de base de données** ! Toutes les données sont stockées dans des **fichiers texte simples**.

## 📂 Structure des Fichiers de Données

```
data/
├── chat.txt      # Historique des messages de chat
├── logs.txt      # Logs des actions et connexions
└── users.txt     # Liste des utilisateurs (optionnel)
```

## 📝 Format des Données

### 1. **chat.txt** - Historique du chat
```
2026-01-27 10:15:32 | Alice : Bonjour !
2026-01-27 10:15:45 | Bob : Salut Alice !
2026-01-27 10:16:00 | Alice : Comment ça va ?
```

### 2. **logs.txt** - Logs des actions
```
[2026-01-27 10:15:00] Client connecté : 192.168.1.5
[2026-01-27 10:15:05] MOUSE_MOVE à 1024,768
[2026-01-27 10:15:10] LEFT_CLICK à 512,384
[2026-01-27 10:15:15] Client déconnecté
```

### 3. **users.txt** - Utilisateurs (future amélioration)
```
alice:7c4a8d09ca3762af61e59520943dc26494f8941b
bob:aec070645fe53ee3a57c03c6f29018b4cde9fa4e
```

## 🔧 Classes Utilitaires

### **FileStorage.java** - Gestion des fichiers

```java
// Sauvegarder un message de chat
FileStorage.saveChatMessage("Alice", "Bonjour !");

// Charger l'historique
List<String> messages = FileStorage.loadChatHistory();

// Enregistrer une action
FileStorage.saveLog("Utilisateur connecté");

// Gérer les utilisateurs
FileStorage.saveUser("alice", "password123");
boolean exists = FileStorage.userExists("alice");
boolean verified = FileStorage.verifyPassword("alice", "password123");
```

## 📊 Avantages du Système de Fichiers

✅ **Simple** - Pas besoin d'installation de base de données  
✅ **Portable** - Fonctionne sur tous les OS  
✅ **Lisible** - Les données sont en texte simple  
✅ **Léger** - Pas de surcharge mémoire  
✅ **Facile à déboguer** - Voir les données directement  

## 🚀 Utilisation dans le Projet

### Dans le Serveur (CommandReceiver.java)
```java
// Enregistrer chaque action
FileStorage.saveLog("MOUSE_MOVE à 1024,768");
FileStorage.saveLog("LEFT_CLICK à 512,384");
FileStorage.saveLog("TYPE_STRING : Bonjour");
```

### Dans le Chat (ChatHandler.java)
```java
// Sauvegarder les messages
FileStorage.saveChatMessage("Alice", "Bonjour !");
FileStorage.loadChatHistory(); // Charger l'historique
```

## 📈 Exemple d'Historique après Utilisation

**logs.txt :**
```
[2026-01-27 10:15:00] Serveur démarré sur port 5000
[2026-01-27 10:15:05] Client connecté : localhost
[2026-01-27 10:15:10] MOUSE_MOVE à 1920,1080
[2026-01-27 10:15:12] LEFT_CLICK à 950,540
[2026-01-27 10:15:15] TYPE_STRING : Coucou
[2026-01-27 10:15:20] PRESS_KEY : 13 (Entrée)
[2026-01-27 10:15:25] Client déconnecté
```

**chat.txt :**
```
2026-01-27 10:15:15 | Alice : Coucou !
2026-01-27 10:15:30 | Bob : Salut, ça va ?
2026-01-27 10:15:45 | Alice : Oui, tout va bien !
```

## 🔒 Sécurité

⚠️ **Note** : Le système de hash des mots de passe est simple (Java hashCode).  
Pour la **production**, utiliser :
- BCrypt
- PBKDF2
- Argon2

## 🧹 Nettoyer les Données

```java
// Supprimer tous les fichiers de données
FileStorage.clearData();
```

## 🎯 Future Évolution

Si besoin, on peut facilement migrer vers :
- JSON (Gson/Jackson)
- CSV
- SQLite
- MySQL

Car le code est modulaire !

---

**Le projet stocke ses données simplement en fichiers texte ! 📄**
