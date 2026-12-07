package personalexpensetracker;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Launcher class to directly test or open the Registration window in NetBeans.
 */
public class RegistrationLuncher {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            RegistrationPanel reg = new RegistrationPanel();
            reg.setVisible(true);
        });
    }
}
