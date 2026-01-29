package utils;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

/**
 * Classe utilitaire pour la gestion du réseau.
 * Fournit des méthodes pour envoyer et recevoir des données.
 */
public class NetworkUtils {

    /**
     * Envoie un tableau de bytes via un socket
     */
    public static void sendBytes(Socket socket, byte[] data) throws IOException {
        OutputStream out = socket.getOutputStream();
        out.write(data);
        out.flush();
    }

    /**
     * Reçoit un tableau de bytes du socket
     */
    public static byte[] receiveBytes(Socket socket, int length) throws IOException {
        DataInputStream in = new DataInputStream(socket.getInputStream());
        byte[] data = new byte[length];
        in.readFully(data);
        return data;
    }

    /**
     * Envoie une chaîne de caractères
     */
    public static void sendMessage(Socket socket, String message) throws IOException {
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeUTF(message);
        out.flush();
    }

    /**
     * Reçoit une chaîne de caractères
     */
    public static String receiveMessage(Socket socket) throws IOException {
        DataInputStream in = new DataInputStream(socket.getInputStream());
        return in.readUTF();
    }

    /**
     * Envoie une image (byte array)
     */
    public static void sendImage(Socket socket, byte[] imageData) throws IOException {
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeInt(imageData.length);
        out.write(imageData);
        out.flush();
    }

    /**
     * Reçoit une image (byte array)
     */
    public static byte[] receiveImage(Socket socket) throws IOException {
        DataInputStream in = new DataInputStream(socket.getInputStream());
        int length = in.readInt();
        byte[] imageData = new byte[length];
        in.readFully(imageData);
        return imageData;
    }
}
