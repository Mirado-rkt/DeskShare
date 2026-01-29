package server;

import java.io.IOException;
import java.net.Socket;

import utils.NetworkUtils;
import utils.FileStorage;

/**
 * Gère un client DeskShare connecté
 * Lance les threads pour envoyer l'écran et recevoir les commandes
 */
public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private String clientIP;
    private volatile boolean running = true;

    public ClientHandler(Socket clientSocket, String clientIP) {
        this.clientSocket = clientSocket;
        this.clientIP = clientIP;
    }

    @Override
    public void run() {
        try {
            // Envoyer le message de bienvenue
            NetworkUtils.sendMessage(clientSocket, "Bienvenue sur DeskShare");
            FileStorage.saveLog("Client connecté : " + clientIP);
            
            // Lancer le thread pour envoyer l'écran
            ScreenSender screenSender = new ScreenSender(clientSocket, this);
            Thread senderThread = new Thread(screenSender);
            senderThread.setDaemon(true);
            senderThread.start();
            
            // Lancer le thread pour recevoir les commandes
            CommandReceiver commandReceiver = new CommandReceiver(clientSocket, this);
            Thread receiverThread = new Thread(commandReceiver);
            receiverThread.setDaemon(true);
            receiverThread.start();
            
            // Attendre que les deux threads se terminent
            while (running) {
                Thread.sleep(100);
            }
            
        } catch (IOException e) {
            System.err.println("❌ Erreur de communication avec le client : " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            closeConnection();
        }
    }

    /**
     * Ferme la connexion avec le client
     */
    public void closeConnection() {
        running = false;
        try {
            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
                System.out.println("🔌 Connexion fermée avec " + clientIP);
                FileStorage.saveLog("Client déconnecté : " + clientIP);
            }
        } catch (IOException e) {
            System.err.println("❌ Erreur lors de la fermeture : " + e.getMessage());
        }
        
        // Retirer de la liste des clients
        DeskShareServer.removeClient(this);
        DeskShareServer.broadcastClientList();
    }

    /**
     * Envoyer un message de chat au client
     */
    public void sendChatMessage(String username, String message) throws IOException {
        NetworkUtils.sendMessage(clientSocket, "CHAT:" + username + ":" + message);
    }

    /**
     * Envoyer la liste des clients connectés
     */
    public void sendClientList(String clientList) throws IOException {
        NetworkUtils.sendMessage(clientSocket, clientList);
    }

    public boolean isRunning() {
        return running;
    }

    public Socket getSocket() {
        return clientSocket;
    }

    public String getClientIP() {
        return clientIP;
    }}