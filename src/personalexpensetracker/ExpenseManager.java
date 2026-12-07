package personalexpensetracker;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service managing Expenses and Incomes with Date, Month, Year, and Timings.
 * Uses permanent flat-file CSV storage: data/expenses.csv and data/incomes.csv.
 */
public class ExpenseManager {

    private static final String DATA_DIR = "data";
    private static final String EXPENSES_FILE = DATA_DIR + File.separator + "expenses.csv";
    private static final String INCOMES_FILE = DATA_DIR + File.separator + "incomes.csv";

    private static final String EXPENSES_HEADER = "id,username,date,time,category,paymentMethod,description,amount";
    private static final String INCOMES_HEADER = "id,username,date,time,source,paymentMethod,description,amount";

    private final List<Expense> expenses = new ArrayList<>();
    private final List<Income> incomes = new ArrayList<>();

    public ExpenseManager() {
        ensureDirectoryExists();
        loadExpenses();
        loadIncomes();
    }

    private void ensureDirectoryExists() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) dir.mkdirs();
    }

    // ==========================================
    // EXPENSES CRUD
    // ==========================================

    public synchronized void loadExpenses() {
        expenses.clear();
        File file = new File(EXPENSES_FILE);
        if (!file.exists()) {
            seedInitialExpensesForUser("Gomini");
            seedInitialExpensesForUser("admin");
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line = reader.readLine(); // Header
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                List<String> t = parseCsvLine(line);
                if (t.size() >= 8) {
                    try {
                        String id = t.get(0);
                        String user = t.get(1);
                        LocalDate date = LocalDate.parse(t.get(2), Expense.DATE_ISO_FORMATTER);
                        LocalTime time = LocalTime.parse(t.get(3), Expense.TIME_24_FORMATTER);
                        Category cat = Category.fromString(t.get(4));
                        PaymentMethod pm = PaymentMethod.fromString(t.get(5));
                        String desc = t.get(6);
                        double amount = Double.parseDouble(t.get(7));
                        expenses.add(new Expense(id, user, amount, cat, pm, date, time, desc));
                    } catch (Exception ignored) {}
                }
            }
            if (expenses.isEmpty()) {
                seedInitialExpensesForUser("Gomini");
                seedInitialExpensesForUser("admin");
            }
        } catch (IOException e) {
            System.err.println("Error reading expenses CSV: " + e.getMessage());
        }
    }

    public synchronized void saveExpenses() {
        ensureDirectoryExists();
        File file = new File(EXPENSES_FILE);
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            writer.write(EXPENSES_HEADER);
            writer.newLine();
            for (Expense e : expenses) {
                String line = String.format(Locale.US, "%s,%s,%s,%s,%s,%s,%s,%.2f",
                        escapeCsv(e.getId()),
                        escapeCsv(e.getUsername()),
                        e.getDate().format(Expense.DATE_ISO_FORMATTER),
                        e.getTime().format(Expense.TIME_24_FORMATTER),
                        e.getCategory().name(),
                        e.getPaymentMethod().name(),
                        escapeCsv(e.getDescription()),
                        e.getAmount()
                );
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving expenses CSV: " + e.getMessage());
        }
    }

    public synchronized String generateNextExpenseId() {
        int max = 1000;
        for (Expense e : expenses) {
            if (e.getId() != null && e.getId().startsWith("EXP-")) {
                try {
                    int val = Integer.parseInt(e.getId().substring(4));
                    if (val > max) max = val;
                } catch (NumberFormatException ignored) {}
            }
        }
        return "EXP-" + (max + 1);
    }

    public synchronized void addExpense(Expense expense) {
        if (expense.getId() == null || expense.getId().isEmpty()) {
            expense.setId(generateNextExpenseId());
        }
        expenses.add(expense);
        saveExpenses();
    }

    public synchronized boolean updateExpense(Expense updated) {
        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).getId().equalsIgnoreCase(updated.getId())) {
                expenses.set(i, updated);
                saveExpenses();
                return true;
            }
        }
        return false;
    }

    public synchronized boolean deleteExpense(String id) {
        boolean removed = expenses.removeIf(e -> e.getId().equalsIgnoreCase(id));
        if (removed) saveExpenses();
        return removed;
    }

    public synchronized List<Expense> getUserExpenses(String username) {
        String target = (username != null && !username.trim().isEmpty()) ? username.trim() : "admin";
        List<Expense> list = expenses.stream()
                .filter(e -> e.getUsername().equalsIgnoreCase(target))
                .sorted((a, b) -> {
                    int c = b.getDate().compareTo(a.getDate());
                    if (c == 0) return b.getTime().compareTo(a.getTime());
                    return c;
                })
                .collect(Collectors.toList());

        if (list.isEmpty()) {
            seedInitialExpensesForUser(target);
            return expenses.stream()
                    .filter(e -> e.getUsername().equalsIgnoreCase(target))
                    .sorted((a, b) -> {
                        int c = b.getDate().compareTo(a.getDate());
                        if (c == 0) return b.getTime().compareTo(a.getTime());
                        return c;
                    })
                    .collect(Collectors.toList());
        }
        return list;
    }

    // ==========================================
    // INCOMES CRUD
    // ==========================================

    public synchronized void loadIncomes() {
        incomes.clear();
        File file = new File(INCOMES_FILE);
        if (!file.exists()) {
            seedInitialIncomesForUser("Gomini");
            seedInitialIncomesForUser("admin");
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line = reader.readLine(); // Header
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                List<String> t = parseCsvLine(line);
                if (t.size() >= 8) {
                    try {
                        String id = t.get(0);
                        String user = t.get(1);
                        LocalDate date = LocalDate.parse(t.get(2), Income.DATE_ISO_FORMATTER);
                        LocalTime time = LocalTime.parse(t.get(3), Expense.TIME_24_FORMATTER);
                        String src = t.get(4);
                        PaymentMethod pm = PaymentMethod.fromString(t.get(5));
                        String desc = t.get(6);
                        double amount = Double.parseDouble(t.get(7));
                        incomes.add(new Income(id, user, amount, src, pm, date, time, desc));
                    } catch (Exception ignored) {}
                }
            }
            if (incomes.isEmpty()) {
                seedInitialIncomesForUser("Gomini");
                seedInitialIncomesForUser("admin");
            }
        } catch (IOException e) {
            System.err.println("Error reading incomes CSV: " + e.getMessage());
        }
    }

    public synchronized void saveIncomes() {
        ensureDirectoryExists();
        File file = new File(INCOMES_FILE);
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            writer.write(INCOMES_HEADER);
            writer.newLine();
            for (Income i : incomes) {
                String line = String.format(Locale.US, "%s,%s,%s,%s,%s,%s,%s,%.2f",
                        escapeCsv(i.getId()),
                        escapeCsv(i.getUsername()),
                        i.getDate().format(Income.DATE_ISO_FORMATTER),
                        i.getTime().format(Expense.TIME_24_FORMATTER),
                        escapeCsv(i.getSource()),
                        i.getPaymentMethod().name(),
                        escapeCsv(i.getDescription()),
                        i.getAmount()
                );
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving incomes CSV: " + e.getMessage());
        }
    }

    public synchronized String generateNextIncomeId() {
        int max = 1000;
        for (Income i : incomes) {
            if (i.getId() != null && i.getId().startsWith("INC-")) {
                try {
                    int val = Integer.parseInt(i.getId().substring(4));
                    if (val > max) max = val;
                } catch (NumberFormatException ignored) {}
            }
        }
        return "INC-" + (max + 1);
    }

    public synchronized void addIncome(Income income) {
        if (income.getId() == null || income.getId().isEmpty()) {
            income.setId(generateNextIncomeId());
        }
        incomes.add(income);
        saveIncomes();
    }

    public synchronized boolean deleteIncome(String id) {
        boolean removed = incomes.removeIf(i -> i.getId().equalsIgnoreCase(id));
        if (removed) saveIncomes();
        return removed;
    }

    public synchronized List<Income> getUserIncomes(String username) {
        String target = (username != null && !username.trim().isEmpty()) ? username.trim() : "admin";
        List<Income> list = incomes.stream()
                .filter(i -> i.getUsername().equalsIgnoreCase(target))
                .sorted((a, b) -> {
                    int c = b.getDate().compareTo(a.getDate());
                    if (c == 0) return b.getTime().compareTo(a.getTime());
                    return c;
                })
                .collect(Collectors.toList());

        if (list.isEmpty()) {
            seedInitialIncomesForUser(target);
            return incomes.stream()
                    .filter(i -> i.getUsername().equalsIgnoreCase(target))
                    .sorted((a, b) -> {
                        int c = b.getDate().compareTo(a.getDate());
                        if (c == 0) return b.getTime().compareTo(a.getTime());
                        return c;
                    })
                    .collect(Collectors.toList());
        }
        return list;
    }

    public synchronized void seedInitialExpensesForUser(String username) {
        String u = (username != null && !username.trim().isEmpty()) ? username.trim() : "admin";
        LocalDate today = LocalDate.now();
        // Current month / week expenses + recurring items so AI Insights & Dashboard are rich
        expenses.add(new Expense(generateNextExpenseId(), u, 350.0, Category.FOOD, PaymentMethod.UPI,
                today, LocalTime.of(13, 15), "Canteen Lunch & Cold Coffee"));
        expenses.add(new Expense(generateNextExpenseId(), u, 199.0, Category.ENTERTAINMENT, PaymentMethod.UPI,
                today.minusDays(1), LocalTime.of(9, 30), "Netflix Monthly Plan"));
        expenses.add(new Expense(generateNextExpenseId(), u, 499.0, Category.BILLS, PaymentMethod.UPI,
                today.minusDays(2), LocalTime.of(19, 10), "Jio Mobile Recharge"));
        expenses.add(new Expense(generateNextExpenseId(), u, 250.0, Category.TRAVEL, PaymentMethod.UPI,
                today.minusDays(3), LocalTime.of(8, 30), "BMTC Bus Pass"));
        expenses.add(new Expense(generateNextExpenseId(), u, 750.0, Category.EDUCATION, PaymentMethod.DEBIT_CARD,
                today.minusDays(5), LocalTime.of(11, 30), "VTU Java Reference Book"));
        // Prior week / prior month records for Smart Nudges & Recurring Bills comparison
        expenses.add(new Expense(generateNextExpenseId(), u, 220.0, Category.FOOD, PaymentMethod.CASH,
                today.minusDays(9), LocalTime.of(14, 0), "Masala Dosa & Tea"));
        expenses.add(new Expense(generateNextExpenseId(), u, 1200.0, Category.SHOPPING, PaymentMethod.CREDIT_CARD,
                today.minusDays(12), LocalTime.of(16, 20), "College Formal Shirt"));
        expenses.add(new Expense(generateNextExpenseId(), u, 180.0, Category.HEALTHCARE, PaymentMethod.CASH,
                today.minusDays(16), LocalTime.of(10, 5), "Medical Pharmacy"));
        expenses.add(new Expense(generateNextExpenseId(), u, 650.0, Category.GROCERIES, PaymentMethod.UPI,
                today.minusDays(20), LocalTime.of(17, 45), "Snacks & Groceries"));
        expenses.add(new Expense(generateNextExpenseId(), u, 199.0, Category.ENTERTAINMENT, PaymentMethod.UPI,
                today.minusMonths(1), LocalTime.of(9, 30), "Netflix Monthly Plan"));
        expenses.add(new Expense(generateNextExpenseId(), u, 499.0, Category.BILLS, PaymentMethod.UPI,
                today.minusMonths(1).minusDays(1), LocalTime.of(19, 0), "Jio Mobile Recharge"));
        expenses.add(new Expense(generateNextExpenseId(), u, 250.0, Category.TRAVEL, PaymentMethod.UPI,
                today.minusMonths(1).minusDays(2), LocalTime.of(8, 30), "BMTC Bus Pass"));
        saveExpenses();
    }

    public synchronized void seedInitialIncomesForUser(String username) {
        String u = (username != null && !username.trim().isEmpty()) ? username.trim() : "admin";
        LocalDate today = LocalDate.now();
        incomes.add(new Income(generateNextIncomeId(), u, 12000.0, "Parents / Allowance", PaymentMethod.NET_BANKING,
                today.minusDays(10), LocalTime.of(10, 0), "Monthly College Allowance"));
        incomes.add(new Income(generateNextIncomeId(), u, 3500.0, "Freelance Tutoring", PaymentMethod.UPI,
                today.minusDays(3), LocalTime.of(16, 30), "Java Micro-Project Assistance"));
        saveIncomes();
    }

    // ==========================================
    // AGGREGATIONS & STATISTICS
    // ==========================================

    public synchronized double getTotalExpenses(String username) {
        return getUserExpenses(username).stream().mapToDouble(Expense::getAmount).sum();
    }

    public synchronized double getTotalIncome(String username) {
        return getUserIncomes(username).stream().mapToDouble(Income::getAmount).sum();
    }

    public synchronized double getCurrentMonthExpenses(String username) {
        LocalDate now = LocalDate.now();
        return getUserExpenses(username).stream()
                .filter(e -> e.getDate().getYear() == now.getYear() && e.getDate().getMonth() == now.getMonth())
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public synchronized double getMonthlyExpenseTotal() {
        return getCurrentMonthExpenses("admin");
    }

    public synchronized double getMonthlyExpenseTotal(String username) {
        return getCurrentMonthExpenses(username);
    }

    public synchronized double getCurrentMonthIncome(String username) {
        LocalDate now = LocalDate.now();
        return getUserIncomes(username).stream()
                .filter(i -> i.getDate().getYear() == now.getYear() && i.getDate().getMonth() == now.getMonth())
                .mapToDouble(Income::getAmount)
                .sum();
    }

    public synchronized Map<Category, Double> getCategoryTotals(String username) {
        Map<Category, Double> map = new EnumMap<>(Category.class);
        for (Category c : Category.values()) map.put(c, 0.0);
        for (Expense e : getUserExpenses(username)) {
            map.put(e.getCategory(), map.get(e.getCategory()) + e.getAmount());
        }
        return map;
    }

    public synchronized Map<String, Double> getMonthlyTotals(String username, int year) {
        Map<String, Double> map = new LinkedHashMap<>();
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        for (String m : months) map.put(m, 0.0);

        for (Expense e : getUserExpenses(username)) {
            if (e.getDate().getYear() == year) {
                String mName = months[e.getDate().getMonthValue() - 1];
                map.put(mName, map.get(mName) + e.getAmount());
            }
        }
        return map;
    }

    public synchronized List<Expense> searchAndFilter(String username, String query, Category category,
                                                      PaymentMethod paymentMethod, LocalDate from, LocalDate to) {
        String q = query != null ? query.toLowerCase().trim() : "";
        return getUserExpenses(username).stream()
                .filter(e -> {
                    if (!q.isEmpty()) {
                        boolean matchDesc = e.getDescription().toLowerCase().contains(q);
                        boolean matchCat = e.getCategory().getDisplayName().toLowerCase().contains(q);
                        boolean matchId = e.getId().toLowerCase().contains(q);
                        if (!matchDesc && !matchCat && !matchId) return false;
                    }
                    if (category != null && e.getCategory() != category) return false;
                    if (paymentMethod != null && e.getPaymentMethod() != paymentMethod) return false;
                    if (from != null && e.getDate().isBefore(from)) return false;
                    if (to != null && e.getDate().isAfter(to)) return false;
                    return true;
                })
                .collect(Collectors.toList());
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
