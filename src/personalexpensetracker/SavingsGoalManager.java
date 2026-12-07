package personalexpensetracker;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Service managing Savings Goals using CSV file storage (data/goals.csv),
 * following the exact same database-free pattern as ExpenseManager.
 */
public class SavingsGoalManager {

    private static final String DATA_DIR = "data";
    private static final String GOALS_FILE = DATA_DIR + File.separator + "goals.csv";
    private static final String GOALS_HEADER = "id,username,goalName,targetAmount,savedAmount";

    private final List<SavingsGoal> goals = new ArrayList<>();

    public SavingsGoalManager() {
        ensureDirectoryExists();
        loadGoals();
    }

    private void ensureDirectoryExists() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) dir.mkdirs();
    }

    public synchronized void loadGoals() {
        goals.clear();
        File file = new File(GOALS_FILE);
        if (!file.exists()) {
            seedInitialGoals("Gomini");
            seedInitialGoals("admin");
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line = reader.readLine(); // Header
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                List<String> t = parseCsvLine(line);
                if (t.size() >= 5) {
                    try {
                        String id = t.get(0);
                        String user = t.get(1);
                        String name = t.get(2);
                        double target = Double.parseDouble(t.get(3));
                        double saved = Double.parseDouble(t.get(4));
                        goals.add(new SavingsGoal(id, user, name, target, saved));
                    } catch (Exception ignored) {}
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading goals CSV: " + e.getMessage());
        }
    }

    public synchronized void saveGoals() {
        ensureDirectoryExists();
        File file = new File(GOALS_FILE);
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            writer.write(GOALS_HEADER);
            writer.newLine();
            for (SavingsGoal g : goals) {
                String line = String.format(Locale.US, "%s,%s,%s,%.2f,%.2f",
                        escapeCsv(g.getId()),
                        escapeCsv(g.getUsername()),
                        escapeCsv(g.getGoalName()),
                        g.getTargetAmount(),
                        g.getSavedAmount());
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving goals CSV: " + e.getMessage());
        }
    }

    public synchronized String generateNextGoalId() {
        int max = 100;
        for (SavingsGoal g : goals) {
            if (g.getId() != null && g.getId().startsWith("GOAL-")) {
                try {
                    int val = Integer.parseInt(g.getId().substring(5));
                    if (val > max) max = val;
                } catch (NumberFormatException ignored) {}
            }
        }
        return "GOAL-" + (max + 1);
    }

    public synchronized void addGoal(SavingsGoal goal) {
        if (goal.getId() == null || goal.getId().isEmpty()) {
            goal.setId(generateNextGoalId());
        }
        goals.add(goal);
        saveGoals();
    }

    public synchronized boolean addSavingsToGoal(String id, double amount) {
        if (amount <= 0) return false;
        for (SavingsGoal g : goals) {
            if (g.getId().equalsIgnoreCase(id)) {
                g.setSavedAmount(g.getSavedAmount() + amount);
                saveGoals();
                return true;
            }
        }
        return false;
    }

    public synchronized boolean deleteGoal(String id) {
        boolean removed = goals.removeIf(g -> g.getId().equalsIgnoreCase(id));
        if (removed) saveGoals();
        return removed;
    }

    public synchronized List<SavingsGoal> getUserGoals(String username) {
        String target = (username != null && !username.trim().isEmpty()) ? username.trim() : "admin";
        List<SavingsGoal> list = goals.stream()
                .filter(g -> g.getUsername().equalsIgnoreCase(target))
                .collect(Collectors.toList());
        if (list.isEmpty()) {
            seedInitialGoals(target);
            return goals.stream()
                    .filter(g -> g.getUsername().equalsIgnoreCase(target))
                    .collect(Collectors.toList());
        }
        return list;
    }

    private void seedInitialGoals(String username) {
        addGoal(new SavingsGoal(generateNextGoalId(), username, "New Laptop Upgrade", 45000.0, 15000.0));
        addGoal(new SavingsGoal(generateNextGoalId(), username, "Emergency Fund", 10000.0, 5000.0));
    }

    private String escapeCsv(String text) {
        if (text == null) return "";
        if (text.contains(",") || text.contains("\"") || text.contains("\n") || text.contains("\r")) {
            return "\"" + text.replace("\"", "\"\"") + "\"";
        }
        return text;
    }

    private List<String> parseCsvLine(String line) {
        List<String> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '\"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '\"') {
                    sb.append('\"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                tokens.add(sb.toString().trim());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        tokens.add(sb.toString().trim());
        return tokens;
    }
}
