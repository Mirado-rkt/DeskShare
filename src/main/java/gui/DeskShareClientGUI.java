package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

/**
 * Interface graphique client DeskShare
 * Affiche l'écran distant et chat avec les autres clients
 */
public class DeskShareClientGUI extends JFrame implements GUIProvider {
    private JPanel mainPanel;
    private ScreenPanel screenPanel;
    private JPanel controlPanel;
    private JTextField serverHostField;
    private JSpinner serverPortSpinner;
    private JButton connectButton;
    private JButton disconnectButton;
    private JTextArea chatArea;
    private JTextField chatInputField;
    private JButton sendChatButton;
    private JLabel clientsCountLabel;
    private client.ClientConnection clientConnection;
    private String username = "Utilisateur";

    public DeskShareClientGUI() {
        setTitle("🖥️ DeskShare - Partage d'Écran Multi-PC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Plein écran
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(false);
        
        initComponents();
        
        // Minimiser la fenêtre pour éviter la boucle infinie de capture d'écran
        setState(JFrame.ICONIFIED);
    }

    /**
     * Initialise les composants
     */
    private void initComponents() {
        mainPanel = new JPanel(new BorderLayout());
        
        // === PANNEAU DE CONTRÔLE EN HAUT (compact) ===
        controlPanel = new JPanel();
        controlPanel.setBackground(new Color(45, 45, 45));
        controlPanel.setPreferredSize(new Dimension(0, 40));
        
        controlPanel.add(new JLabel("<html><font color='white'>📍 Serveur :</font></html>"));
        serverHostField = new JTextField("localhost", 12);
        controlPanel.add(serverHostField);
        
        controlPanel.add(new JLabel("<html><font color='white'>🔌 Port :</font></html>"));
        serverPortSpinner = new JSpinner(new SpinnerNumberModel(5000, 1024, 65535, 1));
        controlPanel.add(serverPortSpinner);
        
        controlPanel.add(new JLabel("<html><font color='white'>👤</font></html>"));
        JTextField usernameField = new JTextField("User", 8);
        usernameField.addActionListener(e -> username = usernameField.getText());
        controlPanel.add(usernameField);
        
        connectButton = new JButton("✅ Connecter");
        connectButton.setBackground(new Color(76, 175, 80));
        connectButton.setForeground(Color.WHITE);
        connectButton.addActionListener(e -> connectToServer());
        controlPanel.add(connectButton);
        
        disconnectButton = new JButton("❌");
        disconnectButton.setEnabled(false);
        disconnectButton.setBackground(new Color(244, 67, 54));
        disconnectButton.setForeground(Color.WHITE);
        disconnectButton.addActionListener(e -> disconnectFromServer());
        controlPanel.add(disconnectButton);
        
        clientsCountLabel = new JLabel("<html><font color='lime'>👥 0</font></html>");
        clientsCountLabel.setFont(new Font("Arial", Font.BOLD, 12));
        controlPanel.add(clientsCountLabel);
        
        mainPanel.add(controlPanel, BorderLayout.NORTH);
        
        // === PANNEAU CENTRAL AVEC ÉCRAN EN PLEIN ET CHAT EN OVERLAY ===
        JLayeredPane layeredPane = new JLayeredPane();
        
        // === ÉCRAN DISTANT (FULLSCREEN) ===
        screenPanel = new ScreenPanel();
        screenPanel.setBackground(Color.BLACK);
        screenPanel.setBounds(0, 0, 1920, 1080);
        layeredPane.add(screenPanel, JLayeredPane.DEFAULT_LAYER);
        
        // === PANNEAU CHAT (petit coin en bas à droite) ===
        JPanel chatPanel = new JPanel(new BorderLayout());
        chatPanel.setBackground(new Color(30, 30, 30, 220));
        chatPanel.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 1));
        chatPanel.setBounds(0, 0, 280, 200); // Position sera mise à jour
        chatPanel.setOpaque(true);
        
        JLabel chatLabel = new JLabel(" 💬 Chat");
        chatLabel.setForeground(Color.WHITE);
        chatLabel.setFont(new Font("Arial", Font.BOLD, 11));
        chatLabel.setBackground(new Color(50, 50, 50));
        chatLabel.setOpaque(true);
        chatPanel.add(chatLabel, BorderLayout.NORTH);
        
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 10));
        chatArea.setBackground(new Color(40, 40, 40));
        chatArea.setForeground(Color.WHITE);
        JScrollPane chatScroll = new JScrollPane(chatArea);
        chatScroll.setBorder(null);
        chatPanel.add(chatScroll, BorderLayout.CENTER);
        
        JPanel chatInputPanel = new JPanel(new BorderLayout());
        chatInputPanel.setBackground(new Color(50, 50, 50));
        chatInputField = new JTextField();
        chatInputField.setBackground(new Color(60, 60, 60));
        chatInputField.setForeground(Color.WHITE);
        chatInputField.setCaretColor(Color.WHITE);
        chatInputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    sendChatMessage();
                }
            }
        });
        chatInputPanel.add(chatInputField, BorderLayout.CENTER);
        
        sendChatButton = new JButton("📤");
        sendChatButton.setEnabled(false);
        sendChatButton.setBackground(new Color(33, 150, 243));
        sendChatButton.setForeground(Color.WHITE);
        sendChatButton.addActionListener(e -> sendChatMessage());
        chatInputPanel.add(sendChatButton, BorderLayout.EAST);
        
        chatPanel.add(chatInputPanel, BorderLayout.SOUTH);
        layeredPane.add(chatPanel, JLayeredPane.PALETTE_LAYER);
        
        // Adapter la taille au redimensionnement
        mainPanel.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                int w = mainPanel.getWidth();
                int h = mainPanel.getHeight() - controlPanel.getHeight();
                screenPanel.setBounds(0, 0, w, h);
                // Chat en bas à droite
                chatPanel.setBounds(w - 290, h - 210, 280, 200);
            }
        });
        
        mainPanel.add(layeredPane, BorderLayout.CENTER);
        
        add(mainPanel);
        
        // Ajouter les listeners
        addMouseListeners();
    }

    /**
     * Ajoute les listeners souris et clavier
     */
    private void addMouseListeners() {
        // Rendre le screenPanel focusable pour recevoir les événements
        screenPanel.setFocusable(true);
        screenPanel.requestFocusInWindow();
        
        // Demander le focus quand on clique sur l'écran
        screenPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                screenPanel.requestFocusInWindow();
            }
            
            @Override
            public void mousePressed(MouseEvent e) {
                screenPanel.requestFocusInWindow();
                if (clientConnection != null && clientConnection.isConnected()) {
                    // Convertir les coordonnées vers l'écran du serveur
                    java.awt.Point serverCoords = screenPanel.convertToServerCoordinates(e.getX(), e.getY());
                    System.out.println("Clic à : " + serverCoords.x + ", " + serverCoords.y);
                    if (e.getButton() == MouseEvent.BUTTON1) {
                        clientConnection.getCommandSender().sendLeftClick(serverCoords.x, serverCoords.y);
                    } else if (e.getButton() == MouseEvent.BUTTON3) {
                        clientConnection.getCommandSender().sendRightClick(serverCoords.x, serverCoords.y);
                    }
                }
            }
        });
        
        // Listener séparé pour la molette
        screenPanel.addMouseWheelListener(e -> {
            if (clientConnection != null && clientConnection.isConnected()) {
                java.awt.Point serverCoords = screenPanel.convertToServerCoordinates(e.getX(), e.getY());
                clientConnection.getCommandSender().sendScroll(serverCoords.x, serverCoords.y, -e.getWheelRotation());
            }
        });

        screenPanel.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (clientConnection != null && clientConnection.isConnected()) {
                    // Convertir les coordonnées vers l'écran du serveur
                    java.awt.Point serverCoords = screenPanel.convertToServerCoordinates(e.getX(), e.getY());
                    clientConnection.getCommandSender().sendMouseMove(serverCoords.x, serverCoords.y);
                }
            }
            
            @Override
            public void mouseDragged(MouseEvent e) {
                if (clientConnection != null && clientConnection.isConnected()) {
                    java.awt.Point serverCoords = screenPanel.convertToServerCoordinates(e.getX(), e.getY());
                    clientConnection.getCommandSender().sendMouseMove(serverCoords.x, serverCoords.y);
                }
            }
        });

        screenPanel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (clientConnection != null && clientConnection.isConnected()) {
                    clientConnection.getCommandSender().sendPressKey(e.getKeyCode());
                }
            }
        });
    }

    /**
     * Se connecte au serveur
     */
    private void connectToServer() {
        String host = serverHostField.getText();
        int port = (Integer) serverPortSpinner.getValue();
        
        clientConnection = new client.ClientConnection(host, port, this);
        if (clientConnection.connect()) {
            connectButton.setEnabled(false);
            disconnectButton.setEnabled(true);
            sendChatButton.setEnabled(true);
            serverHostField.setEnabled(false);
            serverPortSpinner.setEnabled(false);
            
            screenPanel.setFocusable(true);
            screenPanel.requestFocusInWindow();
            
            appendChatMessage("[🟢 Système] : Connecté au serveur DeskShare");
        } else {
            appendChatMessage("[🔴 Erreur] : Impossible de se connecter au serveur");
            JOptionPane.showMessageDialog(this, "❌ Impossible de se connecter au serveur", 
                "Erreur Connexion", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Se déconnecte du serveur
     */
    private void disconnectFromServer() {
        if (clientConnection != null) {
            clientConnection.disconnect();
        }
        connectButton.setEnabled(true);
        disconnectButton.setEnabled(false);
        sendChatButton.setEnabled(false);
        serverHostField.setEnabled(true);
        serverPortSpinner.setEnabled(true);
        appendChatMessage("[🟡 Système] : Déconnecté du serveur");
    }

    /**
     * Envoie un message dans le chat
     */
    private void sendChatMessage() {
        String message = chatInputField.getText();
        if (!message.isEmpty() && clientConnection != null && clientConnection.isConnected()) {
            appendChatMessage("Vous : " + message);
            chatInputField.setText("");
            clientConnection.getCommandSender().sendChatMessage(username, message);
        }
    }

    /**
     * Ajoute un message au chat
     */
    public void appendChatMessage(String message) {
        chatArea.append(message + "\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    /**
     * Met à jour le nombre de clients connectés
     */
    public void updateClientsCount(int count) {
        clientsCountLabel.setText("👥 Clients : " + count);
    }

    /**
     * Retourne le ScreenPanel pour l'utiliser par ClientConnection
     */
    public ScreenPanel getScreenPanel() {
        return screenPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DeskShareClientGUI gui = new DeskShareClientGUI();
            gui.setVisible(true);
        });
    }
}
