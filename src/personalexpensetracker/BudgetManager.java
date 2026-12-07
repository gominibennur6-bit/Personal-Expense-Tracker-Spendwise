package personalexpensetracker;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * Service managing user monthly budget limits, progress tracking, and alerts.
 * Database-free: stored in data/budget.txt.
 */
public class BudgetManager {

    private static final String BUDGET_FILE = "data" + File.separator + "budget.txt";
    private double monthlyBudget = 15000.0; // Default ₹ 15,000

    public BudgetManager() {
        loadBudget();
    }

    public synchronized double getMonthlyBudget() {
        return monthlyBudget;
    }

    public synchronized void setMonthlyBudget(double budget) {
        if (budget > 0) {
            this.monthlyBudget = budget;
            saveBudget();
        }
    }

    private synchronized void loadBudget() {
        File file = new File(BUDGET_FILE);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
                String line = reader.readLine();
                if (line != null && !line.trim().isEmpty()) {
                    monthlyBudget = Double.parseDouble(line.trim());
                }
            } catch (Exception ignored) {}
        } else {
            saveBudget();
        }
    }

    private synchronized void saveBudget() {
        File dir = new File("data");
        if (!dir.exists()) dir.mkdirs();
        File file = new File(BUDGET_FILE);
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            writer.write(String.format(java.util.Locale.US, "%.2f", monthlyBudget));
        } catch (Exception ignored) {}
    }

    public double getBudgetPercentageUsed(double currentMonthExpenses) {
        if (monthlyBudget <= 0) return 0.0;
        return (currentMonthExpenses / monthlyBudget) * 100.0;
    }

    public double getRemainingBudget(double currentMonthExpenses) {
        return monthlyBudget - currentMonthExpenses;
    }

    public String getBudgetStatus(double currentMonthExpenses) {
        double pct = getBudgetPercentageUsed(currentMonthExpenses);
        if (pct >= 100.0) {
            return "OVER BUDGET! (Limit exceeded by " + String.format("%.0f%%", pct - 100.0) + ")";
        } else if (pct >= 80.0) {
            return "Warning: Approaching monthly budget limit (" + String.format("%.1f%%", pct) + " used)";
        } else {
            return "Within Budget (" + String.format("%.1f%%", pct) + " used)";
        }
    }
}
