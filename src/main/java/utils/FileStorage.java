package utils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestion du stockage des données en fichiers texte (pas de base de données)
 */
public class FileStorage {
    private static final String DATA_DIR = "data";
    private static final String CHAT_FILE = "data/chat.txt";
    private static final String LOGS_FILE = "data/logs.txt";
    private static final String USERS_FILE = "data/users.txt";
    
    static {
        // Créer le dossier data s'il n'existe pas
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            System.err.println("Erreur création dossier data : " + e.getMessage());
        }
    }
    
    /**
     * Enregistrer un message de chat
     */
    public static void saveChatMessage(String username, String message) {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String line = timestamp + " | " + username + " : " + message + "\n";
            Files.write(Paths.get(CHAT_FILE), line.getBytes(StandardCharsets.UTF_8), 
                java.nio.file.StandardOpenOption.CREATE, 
                java.nio.file.StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde chat : " + e.getMessage());
        }
    }
    
    /**
     * Charger l'historique du chat
     */
    public static List<String> loadChatHistory() {
        List<String> messages = new ArrayList<>();
        try {
            if (Files.exists(Paths.get(CHAT_FILE))) {
                messages = Files.readAllLines(Paths.get(CHAT_FILE), StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
            System.err.println("Erreur lecture chat : " + e.getMessage());
        }
        return messages;
    }
    
    /**
     * Enregistrer un log de connexion
     */
    public static void saveLog(String logMessage) {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String line = "[" + timestamp + "] " + logMessage + "\n";
            Files.write(Paths.get(LOGS_FILE), line.getBytes(StandardCharsets.UTF_8),
                java.nio.file.StandardOpenOption.CREATE,
                java.nio.file.StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde log : " + e.getMessage());
        }
    }
    
    /**
     * Enregistrer un nouvel utilisateur
     */
    public static void saveUser(String username, String password) {
        try {
            String line = username + ":" + hashPassword(password) + "\n";
            Files.write(Paths.get(USERS_FILE), line.getBytes(StandardCharsets.UTF_8),
                java.nio.file.StandardOpenOption.CREATE,
                java.nio.file.StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde utilisateur : " + e.getMessage());
        }
    }
    
    /**
     * Vérifier si un utilisateur existe
     */
    public static boolean userExists(String username) {
        try {
            if (Files.exists(Paths.get(USERS_FILE))) {
                List<String> lines = Files.readAllLines(Paths.get(USERS_FILE), StandardCharsets.UTF_8);
                for (String line : lines) {
                    if (line.startsWith(username + ":")) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lecture utilisateurs : " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Vérifier le mot de passe d'un utilisateur
     */
    public static boolean verifyPassword(String username, String password) {
        try {
            if (Files.exists(Paths.get(USERS_FILE))) {
                List<String> lines = Files.readAllLines(Paths.get(USERS_FILE), StandardCharsets.UTF_8);
                String hashedPassword = hashPassword(password);
                for (String line : lines) {
                    if (line.equals(username + ":" + hashedPassword)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur vérification mot de passe : " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Hash simple du mot de passe (à améliorer en production)
     */
    private static String hashPassword(String password) {
        return Integer.toHexString(password.hashCode());
    }
    
    /**
     * Nettoyer les fichiers de données
     */
    public static void clearData() {
        try {
            Files.deleteIfExists(Paths.get(CHAT_FILE));
            Files.deleteIfExists(Paths.get(LOGS_FILE));
            Files.deleteIfExists(Paths.get(USERS_FILE));
            System.out.println("Données nettoyées");
        } catch (IOException e) {
            System.err.println("Erreur nettoyage : " + e.getMessage());
        }
    }
}
