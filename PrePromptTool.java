import java.awt.Robot;
import java.awt.AWTException;
import java.awt.event.KeyEvent;

import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;

public class PrePromptTool implements NativeKeyListener {

    private boolean ctrlPressed = false;
    private boolean altPressed = false;

    public static void main(String[] args) throws Exception {

        // Disable jnativehook logger (optional but clean output kosam)
        java.util.logging.Logger logger =
                java.util.logging.Logger.getLogger(GlobalScreen.class.getPackage().getName());
        logger.setLevel(java.util.logging.Level.OFF);
        logger.setUseParentHandlers(false);

        GlobalScreen.registerNativeHook();
        GlobalScreen.addNativeKeyListener(new PrePromptTool());

        System.out.println("Tool Running... Press Ctrl + Alt + P");
    }

    @Override
    public void nativeKeyPressed(NativeKeyEvent e) {

        if (e.getKeyCode() == NativeKeyEvent.VC_CONTROL) {
            ctrlPressed = true;
        }

        if (e.getKeyCode() == NativeKeyEvent.VC_ALT) {
            altPressed = true;
        }

        if (ctrlPressed && altPressed && e.getKeyCode() == NativeKeyEvent.VC_P) {
            typePrompt("Hello, this is my predefined prompt!");
        }
    }

    @Override
    public void nativeKeyReleased(NativeKeyEvent e) {

        if (e.getKeyCode() == NativeKeyEvent.VC_CONTROL) {
            ctrlPressed = false;
        }

        if (e.getKeyCode() == NativeKeyEvent.VC_ALT) {
            altPressed = false;
        }
    }

    @Override
    public void nativeKeyTyped(NativeKeyEvent e) {
        // Not used
    }

    private void typePrompt(String text) {
        try {
            Robot robot = new Robot();
            robot.delay(200);

            for (char c : text.toCharArray()) {
                int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

                if (keyCode != KeyEvent.VK_UNDEFINED) {
                    robot.keyPress(keyCode);
                    robot.keyRelease(keyCode);
                }

                robot.delay(20); // smooth typing effect
            }

        } catch (AWTException ex) {
            ex.printStackTrace();
        }
    }
}