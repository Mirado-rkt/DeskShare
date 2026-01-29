package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseWheelEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

/**
 * Interface graphique du client pour le partage d'écran.
 */
public class ClientGUI extends JFrame implements GUIProvider {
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
    private client.ClientConnection clientConnection;

    public ClientGUI() {
        setTitle("Client - Partage d'Écran à Distance");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        initComponents();
        
        // Minimiser la fenêtre pour éviter la boucle infinie de capture d'écran
        setState(JFrame.ICONIFIED);
    }

    /**
     * Initialise les composants de l'interface
     */
    private void initComponents() {
        mainPanel = new JPanel(new BorderLayout());
        
        // === PANNEAU DE CONTRÔLE EN HAUT ===
        controlPanel = new JPanel();
        controlPanel.setBorder(BorderFactory.createTitledBorder("Connexion"));
        
        controlPanel.add(new JLabel("Serveur :"));
        serverHostField = new JTextField("localhost", 15);
        controlPanel.add(serverHostField);
        
        controlPanel.add(new JLabel("Port :"));
        serverPortSpinner = new JSpinner(new SpinnerNumberModel(5000, 1024, 65535, 1));
        controlPanel.add(serverPortSpinner);
        
        connectButton = new JButton("Connecter");
        connectButton.addActionListener(e -> connectToServer());
        controlPanel.add(connectButton);
        
        disconnectButton = new JButton("Déconnecter");
        disconnectButton.setEnabled(false);
        disconnectButton.addActionListener(e -> disconnectFromServer());
        controlPanel.add(disconnectButton);
        
        mainPanel.add(controlPanel, BorderLayout.NORTH);
        
        // === PANNEAU CENTRAL AVEC ÉCRAN ET CHAT ===
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        
        // Écran - SANS JScrollPane, directement
        screenPanel = new ScreenPanel();
        screenPanel.setBorder(BorderFactory.createTitledBorder("Écran Distant"));
        screenPanel.setPreferredSize(new Dimension(800, 500));
        splitPane.setLeftComponent(screenPanel);
        
        // Chat
        JPanel chatPanel = new JPanel(new BorderLayout());
        chatPanel.setBorder(BorderFactory.createTitledBorder("Chat"));
        
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        JScrollPane chatScroll = new JScrollPane(chatArea);
        chatPanel.add(chatScroll, BorderLayout.CENTER);
        
        JPanel chatInputPanel = new JPanel(new BorderLayout());
        chatInputField = new JTextField();
        chatInputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    sendChatMessage();
                }
            }
        });
        chatInputPanel.add(chatInputField, BorderLayout.CENTER);
        
        sendChatButton = new JButton("Envoyer");
        sendChatButton.setEnabled(false);
        sendChatButton.addActionListener(e -> sendChatMessage());
        chatInputPanel.add(sendChatButton, BorderLayout.EAST);
        
        chatPanel.add(chatInputPanel, BorderLayout.SOUTH);
        splitPane.setRightComponent(chatPanel);
        splitPane.setDividerLocation(800);
        
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        add(mainPanel);
        
        // Ajouter les listeners de souris et clavier
        addMouseListeners();
    }

    /**
     * Ajoute les listeners de souris et clavier
     */
    private void addMouseListeners() {
        screenPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (clientConnection != null && clientConnection.isConnected()) {
                    if (e.getButton() == MouseEvent.BUTTON1) {
                        clientConnection.getCommandSender().sendLeftClick(e.getX(), e.getY());
                    } else if (e.getButton() == MouseEvent.BUTTON3) {
                        clientConnection.getCommandSender().sendRightClick(e.getX(), e.getY());
                    }
                }
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                if (clientConnection != null && clientConnection.isConnected()) {
                    int wheelAmt = e.getWheelRotation();
                    clientConnection.getCommandSender().sendScroll(e.getX(), e.getY(), -wheelAmt);
                }
            }
        });

        screenPanel.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (clientConnection != null && clientConnection.isConnected()) {
                    clientConnection.getCommandSender().sendMouseMove(e.getX(), e.getY());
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
            
            appendChatMessage("[Système] : Connecté au serveur");
        } else {
            appendChatMessage("[Erreur] : Impossible de se connecter au serveur");
            JOptionPane.showMessageDialog(this, "Impossible de se connecter au serveur", "Erreur", JOptionPane.ERROR_MESSAGE);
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
        appendChatMessage("[Système] : Déconnecté du serveur");
    }

    /**
     * Envoie un message dans le chat
     */
    private void sendChatMessage() {
        String message = chatInputField.getText();
        if (!message.isEmpty()) {
            appendChatMessage("Vous : " + message);
            chatInputField.setText("");
            // TODO: Envoyer le message au serveur
        }
    }

    /**
     * Ajoute un message au chat
     */
    private void appendChatMessage(String message) {
        chatArea.append(message + "\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    /**
     * Retourne le ScreenPanel pour l'utiliser par ClientConnection
     */
    public ScreenPanel getScreenPanel() {
        return screenPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ClientGUI gui = new ClientGUI();
            gui.setVisible(true);
        });
    }
}
