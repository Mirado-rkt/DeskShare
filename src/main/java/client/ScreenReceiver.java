package client;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import utils.NetworkUtils;
import utils.ScreenCapture;

/**
 * Reçoit et affiche l'écran du serveur.
 */
public class ScreenReceiver implements Runnable {
    private Socket socket;
    private ClientConnection clientConnection;
    private BufferedImage currentScreen;
    private long frameCount = 0;
    private long totalBytesReceived = 0;
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    public ScreenReceiver(Socket socket, ClientConnection clientConnection) {
        this.socket = socket;
        this.clientConnection = clientConnection;
    }

    @Override
    public void run() {
        try {
            while (clientConnection.isConnected() && !socket.isClosed()) {
                try {
                    // Recevoir l'image
                    byte[] imageData = NetworkUtils.receiveImage(socket);
                    
                    if (imageData == null || imageData.length == 0) {
                        continue;
                    }
                    
                    // Compteurs pour statistiques
                    frameCount++;
                    totalBytesReceived += imageData.length;
                    
                    // Log toutes les 50 frames (environ 5 secondes)
                    if (frameCount % 50 == 0) {
                        double mbReceived = totalBytesReceived / (1024.0 * 1024.0);
                        System.out.println(String.format("[%s] 📥 %d images reçues, %.2f MB total",
                            LocalDateTime.now().format(TIME_FORMAT), frameCount, mbReceived));
                    }
                    
                    // Convertir en BufferedImage
                    try {
                        currentScreen = ScreenCapture.bytesToImage(imageData);
                        
                        // Notifier l'interface GUI pour mettre à jour
                        if (clientConnection.getScreenPanel() != null && currentScreen != null) {
                            clientConnection.getScreenPanel().updateScreen(currentScreen);
                        }
                    } catch (IOException e) {
                        // Ignorer les erreurs de décodage silencieusement
                    }
                    
                } catch (IOException e) {
                    System.err.println("Erreur lors de la réception de l'écran : " + e.getMessage());
                    clientConnection.disconnect();
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur dans ScreenReceiver : " + e.getMessage());
            clientConnection.disconnect();
        }
    }

    public BufferedImage getCurrentScreen() {
        return currentScreen;
    }
}
