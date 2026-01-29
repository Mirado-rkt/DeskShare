package gui;

import java.awt.image.BufferedImage;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Composant pour afficher l'écran distant.
 */
public class ScreenPanel extends JPanel {
    private BufferedImage screenImage;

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
            double scale = Math.min(scaleX, scaleY);
            
            int scaledWidth = (int) (imgWidth * scale);
            int scaledHeight = (int) (imgHeight * scale);
            
            int x = (panelWidth - scaledWidth) / 2;
            int y = (panelHeight - scaledHeight) / 2;
            
            java.awt.Graphics2D g2d = (java.awt.Graphics2D) g;
            g2d.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION, java.awt.RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2d.drawImage(screenImage, x, y, scaledWidth, scaledHeight, this);
        }
    }
}
