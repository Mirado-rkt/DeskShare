package client;

import java.io.IOException;
import java.net.Socket;

import utils.NetworkUtils;

/**
 * Gère la connexion avec le serveur.
 */
public class ClientConnection {
    private Socket socket;
    private String serverHost;
    private int serverPort;
    private volatile boolean connected = false;
    private CommandSender commandSender;
    private ScreenReceiver screenReceiver;
    private gui.ScreenPanel screenPanel;
    private gui.GUIProvider guiProvider;

    public ClientConnection(String serverHost, int serverPort, gui.GUIProvider guiProvider) {
        this.serverHost = serverHost;
        this.serverPort = serverPort;
        this.guiProvider = guiProvider;
    }

    /**
     * Se connecte au serveur
     */
    public boolean connect() {
        try {
            socket = new Socket(serverHost, serverPort);
            
            // Recevoir le message de bienvenue
            String welcomeMsg = NetworkUtils.receiveMessage(socket);
            System.out.println("Serveur : " + welcomeMsg);
            
            // Obtenir le ScreenPanel de la GUI
            screenPanel = guiProvider.getScreenPanel();
            if (screenPanel == null) {
                System.err.println("Erreur: ScreenPanel non disponible de la GUI");
                socket.close();
                return false;
            }
            
            // Initialiser les composants
            commandSender = new CommandSender(socket);
            screenReceiver = new ScreenReceiver(socket, this);
            
            // Lancer le thread de réception d'écran
            Thread receiverThread = new Thread(screenReceiver);
            receiverThread.setDaemon(true);
            receiverThread.start();
            
            connected = true;
            System.out.println("Connecté au serveur " + serverHost + ":" + serverPort);
            return true;
            
        } catch (IOException e) {
            System.err.println("Impossible de se connecter au serveur : " + e.getMessage());
            connected = false;
            return false;
        }
    }

    /**
     * Se déconnecte du serveur
     */
    public void disconnect() {
        if (commandSender != null) {
            commandSender.sendDisconnect();
        }
        connected = false;
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
                System.out.println("Déconnecté du serveur");
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la déconnexion : " + e.getMessage());
        }
    }

    public boolean isConnected() {
        return connected && socket != null && !socket.isClosed();
    }

    public CommandSender getCommandSender() {
        return commandSender;
    }

    public gui.ScreenPanel getScreenPanel() {
        return screenPanel;
    }

    public ScreenReceiver getScreenReceiver() {
        return screenReceiver;
    }
}
