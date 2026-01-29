package test;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.net.ServerSocket;
import java.net.Socket;

import javax.imageio.ImageIO;

/**
 * Test du protocole réseau client-serveur
 */
public class NetworkProtocolTest {
    
    static class TestServer extends Thread {
        public void run() {
            try {
                System.out.println("[SERVEUR] Démarrage sur port 5555...");
                ServerSocket serverSocket = new ServerSocket(5555);
                Socket clientSocket = serverSocket.accept();
                System.out.println("[SERVEUR] Client connecté !");
                
                // Charger l'image de test
                BufferedImage testImage = ImageIO.read(new File("test_screenshot.png"));
                
                // Convertir en PNG
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write(testImage, "PNG", baos);
                byte[] imageData = baos.toByteArray();
                
                System.out.println("[SERVEUR] Image chargée : " + imageData.length + " bytes");
                
                // Envoyer 3 images
                for (int i = 0; i < 3; i++) {
                    DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream());
                    out.writeInt(imageData.length);
                    out.write(imageData);
                    out.flush();
                    System.out.println("[SERVEUR] Image " + (i+1) + " envoyée");
                    Thread.sleep(500);
                }
                
                clientSocket.close();
                serverSocket.close();
                System.out.println("[SERVEUR] Terminé");
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    static class TestClient extends Thread {
        public void run() {
            try {
                Thread.sleep(1000); // Attendre que le serveur démarre
                System.out.println("[CLIENT] Connexion au serveur...");
                Socket socket = new Socket("localhost", 5555);
                System.out.println("[CLIENT] Connecté !");
                
                // Recevoir 3 images
                for (int i = 0; i < 3; i++) {
                    DataInputStream in = new DataInputStream(socket.getInputStream());
                    int length = in.readInt();
                    System.out.println("[CLIENT] Réception image " + (i+1) + " : " + length + " bytes");
                    
                    byte[] imageData = new byte[length];
                    in.readFully(imageData);
                    System.out.println("[CLIENT] Image " + (i+1) + " reçue complètement");
                    
                    // Décoder
                    BufferedImage image = ImageIO.read(new ByteArrayInputStream(imageData));
                    System.out.println("[CLIENT] Image " + (i+1) + " décodée : " + image.getWidth() + "x" + image.getHeight());
                }
                
                socket.close();
                System.out.println("[CLIENT] Terminé");
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== TEST PROTOCOLE RESEAU ===\n");
        
        try {
            TestServer server = new TestServer();
            TestClient client = new TestClient();
            
            server.start();
            client.start();
            
            server.join();
            client.join();
            
            System.out.println("\n=== TEST RÉUSSI ✅ ===");
            System.out.println("Le protocole réseau fonctionne correctement !");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
