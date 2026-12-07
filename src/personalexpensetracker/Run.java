package personalexpensetracker;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * ============================================================================
 * MAIN APPLICATION RUNNER (For NetBeans & Command Line)
 * ============================================================================
 * When you press the RUN button (or Shift+F6) in NetBeans, this file runs first.
 * Flow:
 *   1. Starts the application with modern styling.
 *   2. Initializes CSV storage managers (database-free).
 *   3. Displays the colorful LOGIN PAGE first.
 *   4. Upon entering valid credentials (default: admin / admin123),
 *      the Login Page closes and the MAIN EXPENSE TRACKER APP opens directly!
 * ============================================================================
 */
public class Run {

    public static void main(String[] args) {
        // Set native system look and feel for smooth fonts and crisp controls
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // Launch on Swing Event Dispatch Thread (standard Java Swing practice)
        SwingUtilities.invokeLater(() -> {
            // 1. Initialize data managers (CSV files in 'data/' directory)
            UserManager userManager = new UserManager();
            ExpenseManager expenseManager = new ExpenseManager();

            // 2. Open the colorful Login Page first
            Loginpage loginPage = new Loginpage(userManager, expenseManager);
            loginPage.setVisible(true);
        });
    }
}
