package personalexpensetracker;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Primary Application Entry Point for Apache NetBeans IDE and Desktop.
 * Starts with the professional Login Window (Loginpage).
 *
 * Flow:
 * 1. Loginpage (Existing user logs in, or clicks to Register or Forgot Password)
 * 2. RegistrationPanel (New users register account with security question)
 * 3. ForgotPassword (Users reset forgotten password via security question)
 * 4. MainAppFrame (Full Expense Tracker with Date, Month, Year & Timings)
 */
public class Main {
    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            Loginpage login = new Loginpage();
            login.setVisible(true);
        });
    }
}
