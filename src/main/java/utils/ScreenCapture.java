package utils;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;

/**
 * Classe pour capturer l'écran et le compresser en JPEG/PNG.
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
     * Capture l'écran et le compresse en JPEG (plus rapide que PNG)
     * @param quality Qualité de 0.0 à 1.0 (0.7 = bon compromis vitesse/qualité)
     */
    public byte[] captureScreenAsJPEG(float quality) throws IOException {
        BufferedImage image = captureScreen();
        return imageToJPEGBytes(image, quality);
    }

    /**
     * Convertit une image en JPEG avec qualité ajustable
     */
    public static byte[] imageToJPEGBytes(BufferedImage image, float quality) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        
        // Convertir en RGB si nécessaire (JPEG ne supporte pas alpha)
        BufferedImage rgbImage = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_RGB);
        rgbImage.createGraphics().drawImage(image, 0, 0, null);
        
        Iterator<ImageWriter> writers = ImageIO.getImageWritersByFormatName("jpg");
        if (!writers.hasNext()) {
            throw new IOException("No JPEG writer found");
        }
        
        ImageWriter writer = writers.next();
        ImageOutputStream ios = ImageIO.createImageOutputStream(baos);
        writer.setOutput(ios);
        
        ImageWriteParam param = writer.getDefaultWriteParam();
        param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
        param.setCompressionQuality(quality);
        
        writer.write(null, new IIOImage(rgbImage, null, null), param);
        writer.dispose();
        ios.close();
        
        return baos.toByteArray();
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
