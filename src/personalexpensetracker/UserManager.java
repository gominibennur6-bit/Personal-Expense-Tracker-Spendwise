package personalexpensetracker;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Service managing User Authentication and Registration without any database.
 * Uses permanent flat-file CSV storage: data/users.csv.
 */
public class UserManager {

    private static final String DATA_DIR = "data";
    private static final String USERS_FILE = DATA_DIR + File.separator + "users.csv";
    private static final String CSV_HEADER = "username,password,fullName,email,securityQuestion,securityAnswer";

    private final List<User> users = new ArrayList<>();

    public UserManager() {
        ensureDirectoryExists();
        loadUsers();
    }

    private void ensureDirectoryExists() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public synchronized void loadUsers() {
        users.clear();
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            // Seed a default administrator demo account for instant evaluation
            User demo = new User(
                    "admin",
                    "admin123",
                    "Student User",
                    "student@college.edu",
                    "What was your first school?",
                    "National High School"
            );
            users.add(demo);
            saveUsers();
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line = reader.readLine(); // Header
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                List<String> tokens = parseCsvLine(line);
                if (tokens.size() >= 6) {
                    users.add(new User(
                            tokens.get(0),
                            tokens.get(1),
                            tokens.get(2),
                            tokens.get(3),
                            tokens.get(4),
                            tokens.get(5)
                    ));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading users CSV: " + e.getMessage());
        }
    }

    public synchronized void saveUsers() {
        ensureDirectoryExists();
        File file = new File(USERS_FILE);
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            writer.write(CSV_HEADER);
            writer.newLine();
            for (User u : users) {
                String line = String.format("%s,%s,%s,%s,%s,%s",
                        escapeCsv(u.getUsername()),
                        escapeCsv(u.getPassword()),
                        escapeCsv(u.getFullName()),
                        escapeCsv(u.getEmail()),
                        escapeCsv(u.getSecurityQuestion()),
                        escapeCsv(u.getSecurityAnswer())
                );
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving users CSV: " + e.getMessage());
        }
    }

    public synchronized boolean userExists(String username) {
        if (username == null) return false;
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username.trim())) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean registerUser(User user) {
        if (user == null || user.getUsername().isEmpty() || user.getPassword().isEmpty()) {
            return false;
        }
        if (userExists(user.getUsername())) {
            return false;
        }
        users.add(user);
        saveUsers();
        return true;
    }

    public synchronized boolean register(String username, String password, String fullName, String email, String question, String answer) {
        return registerUser(new User(username, password, fullName, email, question, answer));
    }

    public synchronized User authenticate(String username, String password) {
        if (username == null || password == null) return null;
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username.trim()) &&
                u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public synchronized User getUser(String username) {
        if (username == null) return null;
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username.trim())) {
                return u;
            }
        }
        return null;
    }

    public synchronized User findByUsername(String username) {
        return getUser(username);
    }

    public synchronized boolean updatePassword(String username, String newPassword) {
        User u = getUser(username);
        if (u == null) return false;
        u.setPassword(newPassword);
        saveUsers();
        return true;
    }

    public synchronized boolean resetPassword(String username, String securityAnswer, String newPassword) {
        User u = getUser(username);
        if (u == null) return false;
        if (u.getSecurityAnswer() != null && 
            u.getSecurityAnswer().trim().equalsIgnoreCase(securityAnswer.trim())) {
            u.setPassword(newPassword);
            saveUsers();
            return true;
        }
        return false;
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
