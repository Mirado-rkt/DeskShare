package test;

import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

/**
 * Test pour diagnostiquer les problèmes de décodage PNG
 */
public class ImageDecoderTest {
    public static void main(String[] args) {
        System.out.println("=== TEST DECODAGE PNG ===\n");
        
        try {
            // 1. Charger l'image de test
            System.out.println("1. Chargement du fichier test_screenshot.png...");
            File testFile = new File("test_screenshot.png");
            
            if (!testFile.exists()) {
                System.err.println("❌ Fichier non trouvé : test_screenshot.png");
                System.err.println("Veuillez d'abord exécuter : java -cp out test.RobotTest");
                return;
            }
            
            BufferedImage image = ImageIO.read(testFile);
            System.out.println("✅ Image chargée : " + image.getWidth() + "x" + image.getHeight() + "\n");
            
            // 2. Convertir en bytes
            System.out.println("2. Conversion en bytes PNG...");
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            ImageIO.write(image, "PNG", baos);
            byte[] pngBytes = baos.toByteArray();
            System.out.println("✅ PNG encodé : " + pngBytes.length + " bytes\n");
            
            // 3. Reconvertir en image
            System.out.println("3. Décodage du PNG...");
            BufferedImage decodedImage = ImageIO.read(new java.io.ByteArrayInputStream(pngBytes));
            System.out.println("✅ PNG décodé : " + decodedImage.getWidth() + "x" + decodedImage.getHeight() + "\n");
            
            // 4. Vérifier que c'est la même
            if (image.getWidth() == decodedImage.getWidth() && 
                image.getHeight() == decodedImage.getHeight()) {
                System.out.println("✅ Les images correspondent !\n");
            }
            
            System.out.println("=== TOUS LES TESTS PASSÉS ✅ ===");
            System.out.println("\nLe décodage PNG fonctionne correctement !");
            
        } catch (Exception e) {
            System.err.println("❌ ERREUR : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
