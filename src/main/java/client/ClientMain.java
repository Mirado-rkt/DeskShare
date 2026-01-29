package client;

import gui.DeskShareClientGUI;

/**
 * Point d'entrée du client DeskShare
 */
public class ClientMain {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║  🖥️  DESKSHARE CLIENT v1.0  🖥️   ║");
        System.out.println("╚════════════════════════════════════╝\n");
        
        // Lancer l'interface graphique
        javax.swing.SwingUtilities.invokeLater(() -> {
            DeskShareClientGUI gui = new DeskShareClientGUI();
            gui.setVisible(true);
        });
    }
}

