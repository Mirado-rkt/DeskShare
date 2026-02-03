package server;

import java.io.IOException;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import utils.FileStorage;
import utils.NetworkUtils;
import utils.ScreenCapture;

/**
 * Envoie régulièrement l'écran au client.
 */
public class ScreenSender implements Runnable {
    private Socket clientSocket;
    private ClientHandler clientHandler;
    private static final int REFRESH_RATE = 33; // ~30 FPS (millisecondes entre les captures)
    private long frameCount = 0;
    private long totalBytesSent = 0;
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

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
                    // Capturer l'écran (JPEG = plus rapide que PNG)
                    byte[] screenData = capture.captureScreenAsJPEG(0.7f);
                    
                    if (screenData == null || screenData.length == 0) {
                        System.err.println("Capture d'écran vide");
                        Thread.sleep(REFRESH_RATE);
                        continue;
                    }
                    
                    // Envoyer l'écran au client
                    NetworkUtils.sendImage(clientSocket, screenData);
                    
                    // Compteurs pour statistiques
                    frameCount++;
                    totalBytesSent += screenData.length;
                    
                    // Log toutes les 50 frames (environ 5 secondes)
                    if (frameCount % 50 == 0) {
                        String clientIP = clientSocket.getInetAddress().getHostAddress();
                        double mbSent = totalBytesSent / (1024.0 * 1024.0);
                        String logMsg = String.format("[%s] 📤 Client %s : %d frames envoyées, %.2f MB total",
                            LocalDateTime.now().format(TIME_FORMAT), clientIP, frameCount, mbSent);
                        System.out.println(logMsg);
                        FileStorage.saveLog(logMsg);
                    }
                    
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
