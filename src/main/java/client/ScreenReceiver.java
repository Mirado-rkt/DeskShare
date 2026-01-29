package client;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.Socket;

import utils.NetworkUtils;
import utils.ScreenCapture;

/**
 * Reçoit et affiche l'écran du serveur.
 */
public class ScreenReceiver implements Runnable {
    private Socket socket;
    private ClientConnection clientConnection;
    private BufferedImage currentScreen;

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
                        System.err.println("Données d'image vides reçues");
                        continue;
                    }
                    
                    // Convertir en BufferedImage
                    try {
                        currentScreen = ScreenCapture.bytesToImage(imageData);
                        
                        // Notifier l'interface GUI pour mettre à jour
                        if (clientConnection.getScreenPanel() != null && currentScreen != null) {
                            clientConnection.getScreenPanel().updateScreen(currentScreen);
                        }
                    } catch (IOException e) {
                        System.err.println("Erreur lors du décodage PNG : " + e.getMessage());
                        e.printStackTrace();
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
