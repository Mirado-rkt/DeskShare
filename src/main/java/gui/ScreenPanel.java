package gui;

import java.awt.Point;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Composant pour afficher l'écran distant.
 */
public class ScreenPanel extends JPanel {
    private BufferedImage screenImage;
    private double currentScale = 1.0;
    private int offsetX = 0;
    private int offsetY = 0;

    public ScreenPanel() {
        setBackground(java.awt.Color.BLACK);
    }

    /**
     * Met à jour l'écran affiché
     */
    public void updateScreen(BufferedImage image) {
        this.screenImage = image;
        // Mettre à jour dans le thread Swing (EDT)
        SwingUtilities.invokeLater(() -> this.repaint());
    }

    /**
     * Convertit les coordonnées du panneau vers les coordonnées réelles de l'écran serveur
     */
    public Point convertToServerCoordinates(int panelX, int panelY) {
        if (screenImage == null) {
            return new Point(panelX, panelY);
        }
        
        // Calculer les coordonnées réelles sur l'écran du serveur
        int serverX = (int) ((panelX - offsetX) / currentScale);
        int serverY = (int) ((panelY - offsetY) / currentScale);
        
        // S'assurer que les coordonnées sont dans les limites
        serverX = Math.max(0, Math.min(serverX, screenImage.getWidth() - 1));
        serverY = Math.max(0, Math.min(serverY, screenImage.getHeight() - 1));
        
        return new Point(serverX, serverY);
    }

    @Override
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
        
        if (screenImage != null) {
            // Calculer les dimensions pour adapter l'image au panneau
            int panelWidth = getWidth();
            int panelHeight = getHeight();
            int imgWidth = screenImage.getWidth();
            int imgHeight = screenImage.getHeight();
            
            // Calculer l'échelle pour adapter l'image
            double scaleX = (double) panelWidth / imgWidth;
            double scaleY = (double) panelHeight / imgHeight;
            currentScale = Math.min(scaleX, scaleY);
            
            int scaledWidth = (int) (imgWidth * currentScale);
            int scaledHeight = (int) (imgHeight * currentScale);
            
            offsetX = (panelWidth - scaledWidth) / 2;
            offsetY = (panelHeight - scaledHeight) / 2;
            
            java.awt.Graphics2D g2d = (java.awt.Graphics2D) g;
            g2d.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION, java.awt.RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2d.drawImage(screenImage, offsetX, offsetY, scaledWidth, scaledHeight, this);
        }
    }
}
