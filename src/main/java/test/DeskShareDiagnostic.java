package test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Test complet du système DeskShare
 */
public class DeskShareDiagnostic {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║   DeskShare Diagnostic v1.0        ║");
        System.out.println("╚════════════════════════════════════╝\n");
        
        // Test 1 : Fichiers de données
        System.out.println("1️⃣  TEST : Fichiers de données");
        testDataFiles();
        
        // Test 2 : Robot
        System.out.println("\n2️⃣  TEST : Capture Robot");
        testRobot();
        
        // Test 3 : PNG
        System.out.println("\n3️⃣  TEST : Compression PNG");
        testPNG();
        
        // Test 4 : Réseau
        System.out.println("\n4️⃣  TEST : Protocole réseau");
        testNetwork();
        
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("✅ Diagnostic terminé");
        System.out.println("═══════════════════════════════════════");
    }
    
    private static void testDataFiles() {
        try {
            Files.createDirectories(Paths.get("data"));
            System.out.println("✅ Dossier data créé");
            System.out.println("   Chemin : " + new File("data").getAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
        }
    }
    
    private static void testRobot() {
        try {
            java.awt.Robot robot = new java.awt.Robot();
            java.awt.Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
            System.out.println("✅ Robot fonctionne");
            System.out.println("   Résolution : " + screenSize.width + "x" + screenSize.height);
            
            java.awt.Rectangle rect = new java.awt.Rectangle(screenSize);
            java.awt.image.BufferedImage img = robot.createScreenCapture(rect);
            System.out.println("✅ Capture réussie : " + img.getWidth() + "x" + img.getHeight());
        } catch (Exception e) {
            System.out.println("❌ Erreur Robot : " + e.getMessage());
        }
    }
    
    private static void testPNG() {
        try {
            java.awt.Robot robot = new java.awt.Robot();
            java.awt.Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
            java.awt.Rectangle rect = new java.awt.Rectangle(screenSize);
            java.awt.image.BufferedImage img = robot.createScreenCapture(rect);
            
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            javax.imageio.ImageIO.write(img, "PNG", baos);
            byte[] pngData = baos.toByteArray();
            
            System.out.println("✅ PNG compressé : " + pngData.length + " bytes");
            System.out.println("   Ratio : " + String.format("%.1f%%", (100.0 * pngData.length) / (screenSize.width * screenSize.height * 4)));
        } catch (Exception e) {
            System.out.println("❌ Erreur PNG : " + e.getMessage());
        }
    }
    
    private static void testNetwork() {
        try {
            System.out.println("✅ Test serveur sur port 5000");
            java.net.ServerSocket ss = new java.net.ServerSocket(5000);
            System.out.println("✅ Port 5000 disponible");
            ss.close();
        } catch (Exception e) {
            if (e.getMessage().contains("Address already in use")) {
                System.out.println("⚠️  Port 5000 déjà utilisé (serveur actif)");
            } else {
                System.out.println("❌ Erreur réseau : " + e.getMessage());
            }
        }
    }
}
