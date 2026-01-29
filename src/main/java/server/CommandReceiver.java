package server;

import java.awt.AWTException;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;

import utils.RobotController;
import utils.FileStorage;

/**
 * Reçoit les commandes du client et les exécute avec Robot.
 */
public class CommandReceiver implements Runnable {
    private Socket clientSocket;
    private ClientHandler clientHandler;
    private RobotController robot;

    public CommandReceiver(Socket clientSocket, ClientHandler clientHandler) {
        this.clientSocket = clientSocket;
        this.clientHandler = clientHandler;
        try {
            this.robot = new RobotController();
        } catch (AWTException e) {
            System.err.println("Impossible d'initialiser Robot : " + e.getMessage());
        }
    }

    @Override
    public void run() {
        try {
            DataInputStream in = new DataInputStream(clientSocket.getInputStream());
            
            while (clientHandler.isRunning() && !clientSocket.isClosed()) {
                try {
                    // Lire le type de commande
                    String command = in.readUTF();
                    
                    executeCommand(command, in);
                    
                } catch (IOException e) {
                    System.err.println("Erreur lors de la réception d'une commande : " + e.getMessage());
                    clientHandler.closeConnection();
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur dans CommandReceiver : " + e.getMessage());
            clientHandler.closeConnection();
        }
    }

    /**
     * Exécute la commande reçue
     */
    private void executeCommand(String command, DataInputStream in) throws IOException {
        try {
            switch (command) {
                case "MOUSE_MOVE":
                    int x = in.readInt();
                    int y = in.readInt();
                    robot.moveMouse(x, y);
                    FileStorage.saveLog("MOUSE_MOVE à " + x + "," + y);
                    break;

                case "LEFT_CLICK":
                    int clickX = in.readInt();
                    int clickY = in.readInt();
                    robot.leftClick(clickX, clickY);
                    break;

                case "RIGHT_CLICK":
                    int rightX = in.readInt();
                    int rightY = in.readInt();
                    robot.rightClick(rightX, rightY);
                    break;

                case "DOUBLE_CLICK":
                    int doubleX = in.readInt();
                    int doubleY = in.readInt();
                    robot.doubleClick(doubleX, doubleY);
                    break;

                case "SCROLL":
                    int scrollX = in.readInt();
                    int scrollY = in.readInt();
                    int wheelAmt = in.readInt();
                    robot.scroll(scrollX, scrollY, wheelAmt);
                    break;

                case "TYPE_STRING":
                    String text = in.readUTF();
                    robot.typeString(text);
                    break;

                case "PRESS_KEY":
                    int keyCode = in.readInt();
                    robot.pressKey(keyCode);
                    break;

                case "DISCONNECT":
                    System.out.println("Client demande la déconnexion");
                    clientHandler.closeConnection();
                    break;

                default:
                    System.out.println("Commande inconnue : " + command);
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de l'exécution de la commande " + command + " : " + e.getMessage());
        }
    }
}
