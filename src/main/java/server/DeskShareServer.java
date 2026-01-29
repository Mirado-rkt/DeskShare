package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Serveur DeskShare - Partage d'écran pour plusieurs clients
 * Accepte les connexions de plusieurs PC et gère les clients
 */
public class DeskShareServer {
    private static final int PORT = 5000;
    private ServerSocket serverSocket;
    private volatile boolean running = true;
    
    // Liste de tous les clients connectés
    private static final List<ClientHandler> connectedClients = new CopyOnWriteArrayList<>();
    
    public DeskShareServer() throws IOException {
        this.serverSocket = new ServerSocket(PORT);
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║   🖥️  DESKSHARE SERVER v1.0  🖥️  ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("✅ Serveur DeskShare démarré");
        System.out.println("📍 Port : " + PORT);
        System.out.println("⏳ En attente de connexions...\n");
    }

    /**
     * Démarre le serveur et accepte les connexions
     */
    public void start() {
        System.out.println("═══════════════════════════════════════");
        System.out.println("Serveur prêt à accepter des clients !");
        System.out.println("═══════════════════════════════════════\n");
        
        while (running) {
            try {
                Socket clientSocket = serverSocket.accept();
                String clientIP = clientSocket.getInetAddress().getHostAddress();
                System.out.println("📱 Nouveau client connecté : " + clientIP);
                
                // Lancer un thread pour gérer ce client
                ClientHandler clientHandler = new ClientHandler(clientSocket, clientIP);
                connectedClients.add(clientHandler);
                
                Thread thread = new Thread(clientHandler);
                thread.setDaemon(false);
                thread.start();
                
                // Afficher nombre de clients
                System.out.println("👥 Clients connectés : " + connectedClients.size() + "\n");
                
            } catch (IOException e) {
                if (running) {
                    System.err.println("❌ Erreur lors de l'acceptation d'une connexion : " + e.getMessage());
                }
            }
        }
    }

    /**
     * Arrête le serveur
     */
    public void stop() {
        running = false;
        try {
            // Fermer tous les clients
            for (ClientHandler client : connectedClients) {
                client.closeConnection();
            }
            connectedClients.clear();
            
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
                System.out.println("✋ Serveur arrêté.");
            }
        } catch (IOException e) {
            System.err.println("❌ Erreur lors de l'arrêt du serveur : " + e.getMessage());
        }
    }

    /**
     * Obtenir la liste des clients connectés
     */
    public static List<ClientHandler> getConnectedClients() {
        return new ArrayList<>(connectedClients);
    }

    /**
     * Retirer un client de la liste
     */
    public static void removeClient(ClientHandler client) {
        connectedClients.remove(client);
        System.out.println("❌ Client déconnecté. Clients restants : " + connectedClients.size());
    }

    /**
     * Diffuser un message à tous les clients
     */
    public static void broadcastChatMessage(String username, String message) {
        for (ClientHandler client : connectedClients) {
            try {
                client.sendChatMessage(username, message);
            } catch (IOException e) {
                System.err.println("❌ Erreur diffusion message : " + e.getMessage());
            }
        }
    }

    /**
     * Envoyer la liste des clients connectés à tous les clients
     */
    public static void broadcastClientList() {
        String clientList = "CLIENTS:" + connectedClients.size();
        for (ClientHandler client : connectedClients) {
            clientList += "|" + client.getClientIP();
        }
        
        for (ClientHandler client : connectedClients) {
            try {
                client.sendClientList(clientList);
            } catch (IOException e) {
                System.err.println("❌ Erreur envoi liste clients : " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        try {
            DeskShareServer server = new DeskShareServer();
            
            // Ajouter un hook pour arrêter le serveur proprement
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("\n\n╔════════════════════════════════════╗");
                System.out.println("║     Arrêt du serveur DeskShare     ║");
                System.out.println("╚════════════════════════════════════╝");
                server.stop();
            }));
            
            server.start();
        } catch (IOException e) {
            System.err.println("❌ Impossible de démarrer le serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
