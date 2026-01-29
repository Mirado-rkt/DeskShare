package gui;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

/**
 * Interface graphique du serveur.
 */
public class ServerGUI extends JFrame {
    private JTextArea logArea;
    private JButton startButton;
    private JButton stopButton;
    private server.DeskShareServer server;

    public ServerGUI() {
        setTitle("Serveur - Partage d'Écran à Distance");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        
        initComponents();
    }

    /**
     * Initialise les composants de l'interface
     */
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // === PANNEAU DE CONTRÔLE ===
        JPanel controlPanel = new JPanel();
        
        startButton = new JButton("Démarrer le serveur");
        startButton.addActionListener(e -> startServer());
        controlPanel.add(startButton);
        
        stopButton = new JButton("Arrêter le serveur");
        stopButton.setEnabled(false);
        stopButton.addActionListener(e -> stopServer());
        controlPanel.add(stopButton);
        
        mainPanel.add(controlPanel, BorderLayout.NORTH);
        
        // === ZONE DE LOG ===
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Journal"));
        
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(mainPanel);
        
        addLog("[Système] : Interface serveur démarrée");
    }

    /**
     * Démarre le serveur
     */
    private void startServer() {
        try {
            server = new server.DeskShareServer();
            startButton.setEnabled(false);
            stopButton.setEnabled(true);
            
            // Lancer le serveur dans un thread
            Thread serverThread = new Thread(server::start);
            serverThread.setDaemon(false);
            serverThread.start();
            
            addLog("[Système] : Serveur démarré");
        } catch (Exception e) {
            addLog("[Erreur] : " + e.getMessage());
        }
    }

    /**
     * Arrête le serveur
     */
    private void stopServer() {
        if (server != null) {
            server.stop();
        }
        startButton.setEnabled(true);
        stopButton.setEnabled(false);
        addLog("[Système] : Serveur arrêté");
    }

    /**
     * Ajoute un message au log
     */
    public void addLog(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ServerGUI gui = new ServerGUI();
            gui.setVisible(true);
        });
    }
}
