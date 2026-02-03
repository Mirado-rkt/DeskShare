package utils;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Système de logging pour DeskShare
 * Écrit les logs dans un fichier au lieu du terminal
 */
public class Logger {
    private static final String LOG_DIR = "logs";
    private static final String LOG_FILE = LOG_DIR + "/deskshare.log";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    static {
        try {
            Files.createDirectories(Paths.get(LOG_DIR));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Log d'information
     */
    public static void info(String message) {
        log("INFO", message);
    }
    
    /**
     * Log d'erreur
     */
    public static void error(String message) {
        log("ERROR", message);
    }
    
    /**
     * Log de serveur
     */
    public static void server(String message) {
        log("SERVER", message);
    }
    
    /**
     * Log de client
     */
    public static void client(String message) {
        log("CLIENT", message);
    }
    
    /**
     * Log de réseau
     */
    public static void network(String message) {
        log("NETWORK", message);
    }
    
    /**
     * Log d'écran
     */
    public static void screen(String message) {
        log("SCREEN", message);
    }
    
    /**
     * Log de chat
     */
    public static void chat(String message) {
        log("CHAT", message);
    }
    
    /**
     * Écrit un log dans le fichier
     */
    private static void log(String level, String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String logEntry = String.format("[%s] %s | %s", timestamp, level, message);
        
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write(logEntry + "\n");
            writer.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du log: " + e.getMessage());
        }
    }
    
    /**
     * Vide le fichier de log
     */
    public static void clear() {
        try {
            Files.deleteIfExists(Paths.get(LOG_FILE));
        } catch (IOException e) {
            System.err.println("Erreur lors de la suppression du log: " + e.getMessage());
        }
    }
}
