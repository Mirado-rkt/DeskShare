package utils;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import javax.imageio.ImageIO;

/**
 * Classe pour capturer l'écran et le compresser en PNG.
 */
public class ScreenCapture {
    private Robot robot;

    public ScreenCapture() throws AWTException {
        this.robot = new Robot();
    }

    /**
     * Capture l'écran entier et le retourne sous forme de BufferedImage
     */
    public BufferedImage captureScreen() {
        Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
        return robot.createScreenCapture(screenRect);
    }

    /**
     * Capture l'écran et le compresse en PNG (byte array)
     */
    public byte[] captureScreenAsPNG() throws IOException {
        BufferedImage image = captureScreen();
        return imageToBytes(image);
    }

    /**
     * Capture une région spécifique de l'écran
     */
    public BufferedImage captureRegion(int x, int y, int width, int height) {
        Rectangle region = new Rectangle(x, y, width, height);
        return robot.createScreenCapture(region);
    }

    /**
     * Convertit une image en byte array PNG
     */
    public static byte[] imageToBytes(BufferedImage image) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "PNG", baos);
        return baos.toByteArray();
    }

    /**
     * Convertit un byte array PNG en BufferedImage
     */
    public static BufferedImage bytesToImage(byte[] imageData) throws IOException {
        return ImageIO.read(new java.io.ByteArrayInputStream(imageData));
    }

    /**
     * Obtient la résolution de l'écran
     */
    public static Dimension getScreenSize() {
        return Toolkit.getDefaultToolkit().getScreenSize();
    }
}
