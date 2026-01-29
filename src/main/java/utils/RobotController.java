package utils;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

/**
 * Classe pour contrôler la souris et le clavier via Robot.
 */
public class RobotController {
    private Robot robot;

    public RobotController() throws AWTException {
        this.robot = new Robot();
    }

    /**
     * Déplace la souris à une position donnée
     */
    public void moveMouse(int x, int y) {
        robot.mouseMove(x, y);
    }

    /**
     * Effectue un clic gauche
     */
    public void leftClick(int x, int y) {
        moveMouse(x, y);
        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
        robot.delay(50);
    }

    /**
     * Effectue un clic droit
     */
    public void rightClick(int x, int y) {
        moveMouse(x, y);
        robot.mousePress(InputEvent.BUTTON3_DOWN_MASK);
        robot.mouseRelease(InputEvent.BUTTON3_DOWN_MASK);
        robot.delay(50);
    }

    /**
     * Effectue un double-clic
     */
    public void doubleClick(int x, int y) {
        leftClick(x, y);
        robot.delay(100);
        leftClick(x, y);
    }

    /**
     * Effectue un scroll vertical (positive = vers le haut)
     */
    public void scroll(int x, int y, int wheelAmt) {
        moveMouse(x, y);
        robot.mouseWheel(wheelAmt);
    }

    /**
     * Tape une chaîne de caractères
     */
    public void typeString(String text) {
        for (char c : text.toCharArray()) {
            typeChar(c);
        }
    }

    /**
     * Tape un caractère
     */
    private void typeChar(char c) {
        int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
        if (keyCode != KeyEvent.VK_UNDEFINED) {
            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);
            robot.delay(50);
        }
    }

    /**
     * Appuie sur une touche
     */
    public void pressKey(int keyCode) {
        robot.keyPress(keyCode);
        robot.delay(50);
        robot.keyRelease(keyCode);
    }
}
