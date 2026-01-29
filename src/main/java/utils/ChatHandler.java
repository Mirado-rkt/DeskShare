package utils;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

/**
 * Gestionnaire du chat pour les messages entre client et serveur.
 */
public class ChatHandler {
    private Socket socket;
    private String username;

    public ChatHandler(Socket socket, String username) {
        this.socket = socket;
        this.username = username;
    }

    /**
     * Envoie un message de chat
     */
    public void sendMessage(String message) throws IOException {
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeUTF("CHAT");
        out.writeUTF(username + " : " + message);
        out.flush();
        
        // Sauvegarder le message dans un fichier texte
        FileStorage.saveChatMessage(username, message);
    }

    /**
     * Reçoit un message de chat
     */
    public String receiveMessage() throws IOException {
        DataInputStream in = new DataInputStream(socket.getInputStream());
        String command = in.readUTF();
        if ("CHAT".equals(command)) {
            String message = in.readUTF();
            // Sauvegarder le message reçu
            FileStorage.saveChatMessage("Serveur", message);
            return message;
        }
        return null;
    }

    /**
     * Diffuse un message à tous les clients
     */
    public static void broadcastMessage(java.util.List<Socket> clients, String message) {
        for (Socket client : clients) {
            try {
                DataOutputStream out = new DataOutputStream(client.getOutputStream());
                out.writeUTF("CHAT");
                out.writeUTF(message);
                out.flush();
                
                // Sauvegarder le message
                FileStorage.saveChatMessage("Serveur", message);
            } catch (IOException e) {
                System.err.println("Erreur lors de l'envoi du message : " + e.getMessage());
            }
        }
    }
}

