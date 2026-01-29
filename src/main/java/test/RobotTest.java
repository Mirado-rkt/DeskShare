package test;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

/**
 * Test pour diagnostiquer les problèmes de capture d'écran
 */
public class RobotTest {
    public static void main(String[] args) {
        System.out.println("=== TEST ROBOT ===\n");
        
        try {
            // 1. Tester Robot
            System.out.println("1. Création du Robot...");
            Robot robot = new Robot();
            System.out.println("✅ Robot créé avec succès\n");
            
            // 2. Obtenir la résolution de l'écran
            System.out.println("2. Obtention de la résolution...");
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            System.out.println("✅ Résolution écran : " + screenSize.width + "x" + screenSize.height + "\n");
            
            // 3. Capturer l'écran
            System.out.println("3. Capture de l'écran (peut prendre quelques secondes)...");
            Rectangle screenRect = new Rectangle(screenSize);
            BufferedImage screenshot = robot.createScreenCapture(screenRect);
            System.out.println("✅ Capture réussie : " + screenshot.getWidth() + "x" + screenshot.getHeight() + "\n");
            
            // 4. Convertir en PNG
            System.out.println("4. Compression PNG...");
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            ImageIO.write(screenshot, "PNG", baos);
            byte[] pngData = baos.toByteArray();
            System.out.println("✅ PNG compressé : " + pngData.length + " bytes\n");
            
            // 5. Sauvegarder pour vérification
            System.out.println("5. Sauvegarde du test...");
            ImageIO.write(screenshot, "PNG", new File("test_screenshot.png"));
            System.out.println("✅ Fichier sauvegardé : test_screenshot.png\n");
            
            System.out.println("=== TOUS LES TESTS PASSÉS ✅ ===");
            System.out.println("\nRobot fonctionne correctement !");
            
        } catch (AWTException e) {
            System.err.println("❌ ERREUR AWTException : " + e.getMessage());
            System.err.println("Cause possible : Robot ne peut pas accéder à l'écran");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("❌ ERREUR IOException : " + e.getMessage());
            System.err.println("Cause possible : Problème d'accès au système de fichiers");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("❌ ERREUR Générale : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
