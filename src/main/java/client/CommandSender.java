package client;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

/**
 * Envoie les commandes du client au serveur.
 */
public class CommandSender {
    private Socket socket;

    public CommandSender(Socket socket) {
        this.socket = socket;
    }

    /**
     * Envoie un mouvement souris
     */
    public synchronized void sendMouseMove(int x, int y) {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF("MOUSE_MOVE");
            out.writeInt(x);
            out.writeInt(y);
            out.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'envoi du mouvement souris : " + e.getMessage());
        }
    }

    /**
     * Envoie un clic gauche
     */
    public synchronized void sendLeftClick(int x, int y) {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF("LEFT_CLICK");
            out.writeInt(x);
            out.writeInt(y);
            out.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'envoi du clic gauche : " + e.getMessage());
        }
    }

    /**
     * Envoie un clic droit
     */
    public synchronized void sendRightClick(int x, int y) {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF("RIGHT_CLICK");
            out.writeInt(x);
            out.writeInt(y);
            out.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'envoi du clic droit : " + e.getMessage());
        }
    }

    /**
     * Envoie un double-clic
     */
    public synchronized void sendDoubleClick(int x, int y) {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF("DOUBLE_CLICK");
            out.writeInt(x);
            out.writeInt(y);
            out.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'envoi du double-clic : " + e.getMessage());
        }
    }

    /**
     * Envoie un scroll
     */
    public synchronized void sendScroll(int x, int y, int wheelAmount) {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF("SCROLL");
            out.writeInt(x);
            out.writeInt(y);
            out.writeInt(wheelAmount);
            out.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'envoi du scroll : " + e.getMessage());
        }
    }

    /**
     * Envoie une chaîne de caractères
     */
    public synchronized void sendTypeString(String text) {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF("TYPE_STRING");
            out.writeUTF(text);
            out.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'envoi du texte : " + e.getMessage());
        }
    }

    /**
     * Envoie l'appui d'une touche
     */
    public synchronized void sendPressKey(int keyCode) {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF("PRESS_KEY");
            out.writeInt(keyCode);
            out.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'envoi de la touche : " + e.getMessage());
        }
    }

    /**
     * Envoie une demande de déconnexion
     */
    public synchronized void sendDisconnect() {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF("DISCONNECT");
            out.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'envoi de la déconnexion : " + e.getMessage());
        }
    }

    /**
     * Envoie un message de chat
     */
    public synchronized void sendChatMessage(String username, String message) {
        try {
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF("CHAT");
            out.writeUTF(username);
            out.writeUTF(message);
            out.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'envoi du message : " + e.getMessage());
        }
    }
}

