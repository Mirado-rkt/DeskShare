package server;

import java.io.IOException;
import java.net.Socket;

import utils.NetworkUtils;
import utils.ScreenCapture;

/**
 * Envoie régulièrement l'écran au client.
 */
public class ScreenSender implements Runnable {
    private Socket clientSocket;
    private ClientHandler clientHandler;
    private static final int REFRESH_RATE = 100; // millisecondes entre les captures

    public ScreenSender(Socket clientSocket, ClientHandler clientHandler) {
        this.clientSocket = clientSocket;
        this.clientHandler = clientHandler;
    }

    @Override
    public void run() {
        try {
            ScreenCapture capture = new ScreenCapture();
            
            while (clientHandler.isRunning() && !clientSocket.isClosed()) {
                try {
                    // Capturer l'écran
                    byte[] screenData = capture.captureScreenAsPNG();
                    
                    if (screenData == null || screenData.length == 0) {
                        System.err.println("Capture d'écran vide");
                        Thread.sleep(REFRESH_RATE);
                        continue;
                    }
                    
                    // Envoyer l'écran au client
                    System.out.println("Envoi écran : " + screenData.length + " bytes");
                    NetworkUtils.sendImage(clientSocket, screenData);
                    
                    // Attendre avant la prochaine capture
                    Thread.sleep(REFRESH_RATE);
                    
                } catch (IOException e) {
                    System.err.println("Erreur lors de l'envoi de l'écran : " + e.getMessage());
                    clientHandler.closeConnection();
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur dans ScreenSender : " + e.getMessage());
            clientHandler.closeConnection();
        }
    }
}
