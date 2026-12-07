package personalexpensetracker;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * Predictive Analytics & Insights Engine:
 *   1. Month-End Burn Rate & Projected Spend Warning
 *   2. Week-over-Week Category Smart Nudges
 *   3. Subscription & Recurring Bills Detector
 */
public final class InsightsEngine {

    public static class BurnRateForecast {
        public final double spentThisMonth;
        public final int dayOfMonth;
        public final int totalDaysInMonth;
        public final double dailyBurnRate;
        public final double projectedMonthEndSpend;
        public final double monthlyBudget;
        public final boolean overBudgetWarning;
        public final String summaryText;

        public BurnRateForecast(double spentThisMonth, int dayOfMonth, int totalDaysInMonth,
                                double dailyBurnRate, double projectedMonthEndSpend,
                                double monthlyBudget, boolean overBudgetWarning, String summaryText) {
            this.spentThisMonth = spentThisMonth;
            this.dayOfMonth = dayOfMonth;
            this.totalDaysInMonth = totalDaysInMonth;
            this.dailyBurnRate = dailyBurnRate;
            this.projectedMonthEndSpend = projectedMonthEndSpend;
            this.monthlyBudget = monthlyBudget;
            this.overBudgetWarning = overBudgetWarning;
            this.summaryText = summaryText;
        }
    }

    public static class RecurringBill {
        public final String title;
        public final Category category;
        public final double amount;
        public final int occurrences;
        public final LocalDate lastPaidDate;
        public final LocalDate estimatedNextDate;
        public final String frequencyLabel;

        public RecurringBill(String title, Category category, double amount, int occurrences,
                             LocalDate lastPaidDate, LocalDate estimatedNextDate, String frequencyLabel) {
            this.title = title;
            this.category = category;
            this.amount = amount;
            this.occurrences = occurrences;
            this.lastPaidDate = lastPaidDate;
            this.estimatedNextDate = estimatedNextDate;
            this.frequencyLabel = frequencyLabel;
        }
    }

    private InsightsEngine() {}

    /**
     * Formula: (Total Spent This Month / Current Day of Month) * Total Days in Month
     */
    public static BurnRateForecast calculateBurnRate(String username, ExpenseManager expenseManager,
                                                     BudgetManager budgetManager) {
        LocalDate today = LocalDate.now();
        int dayOfMonth = Math.max(1, today.getDayOfMonth());
        int totalDays = today.lengthOfMonth();
        double spentThisMonth = expenseManager.getCurrentMonthExpenses(username);
        double budget = budgetManager.getMonthlyBudget();

        double dailyBurn = spentThisMonth / dayOfMonth;
        double projected = dailyBurn * totalDays;
        boolean warning = projected > budget;

        String msg;
        if (spentThisMonth <= 0) {
            msg = "No expenses recorded yet this month. Start logging expenses to calculate your month-end burn rate.";
        } else if (warning) {
            double excess = projected - budget;
            msg = String.format(
                    "⚠ OVERSPEND ALERT: At %s/day, you are projected to spend %s by month-end — %s ABOVE your %s budget!",
                    UITheme.formatCurrency(dailyBurn),
                    UITheme.formatCurrency(projected),
                    UITheme.formatCurrency(excess),
                    UITheme.formatCurrency(budget));
        } else {
            double buffer = budget - projected;
            msg = String.format(
                    "✅ ON TRACK: At %s/day, projected month-end spend is %s — staying %s within your %s budget.",
                    UITheme.formatCurrency(dailyBurn),
                    UITheme.formatCurrency(projected),
                    UITheme.formatCurrency(buffer),
                    UITheme.formatCurrency(budget));
        }

        return new BurnRateForecast(spentThisMonth, dayOfMonth, totalDays, dailyBurn,
                projected, budget, warning, msg);
    }

    /**
     * Compares this week's category totals (last 7 days) vs last week's (days 8..14 ago).
     */
    public static List<String> generateSmartNudges(String username, ExpenseManager expenseManager) {
        List<String> nudges = new ArrayList<>();
        List<Expense> all = expenseManager.getUserExpenses(username);

        LocalDate today = LocalDate.now();
        LocalDate thisWeekStart = today.minusDays(6);
        LocalDate lastWeekStart = today.minusDays(13);
        LocalDate lastWeekEnd = today.minusDays(7);

        Map<Category, Double> thisWeek = new EnumMap<>(Category.class);
        Map<Category, Double> lastWeek = new EnumMap<>(Category.class);
        for (Category c : Category.values()) {
            thisWeek.put(c, 0.0);
            lastWeek.put(c, 0.0);
        }

        for (Expense e : all) {
            LocalDate d = e.getDate();
            if (!d.isBefore(thisWeekStart) && !d.isAfter(today)) {
                thisWeek.put(e.getCategory(), thisWeek.get(e.getCategory()) + e.getAmount());
            } else if (!d.isBefore(lastWeekStart) && !d.isAfter(lastWeekEnd)) {
                lastWeek.put(e.getCategory(), lastWeek.get(e.getCategory()) + e.getAmount());
            }
        }

        double totalThisWeek = thisWeek.values().stream().mapToDouble(Double::doubleValue).sum();
        double totalLastWeek = lastWeek.values().stream().mapToDouble(Double::doubleValue).sum();

        for (Category c : Category.values()) {
            double curr = thisWeek.get(c);
            double prev = lastWeek.get(c);

            if (curr > 0 && prev > 0) {
                double pct = ((curr - prev) / prev) * 100.0;
                if (pct >= 15.0) {
                    nudges.add(String.format("↑ You spent %.0f%% more on %s this week (%s) compared to last week (%s).",
                            pct, c.getDisplayName(), UITheme.formatCurrency(curr), UITheme.formatCurrency(prev)));
                } else if (pct <= -15.0) {
                    nudges.add(String.format("↓ Nice savings! %s spending decreased by %.0f%% this week (%s vs %s).",
                            c.getDisplayName(), Math.abs(pct), UITheme.formatCurrency(curr), UITheme.formatCurrency(prev)));
                }
            } else if (curr > 0 && prev == 0) {
                nudges.add(String.format("• New spending in %s this week: %s (none last week).",
                        c.getDisplayName(), UITheme.formatCurrency(curr)));
            }
        }

        if (totalThisWeek > 0 && totalLastWeek > 0) {
            double overallPct = ((totalThisWeek - totalLastWeek) / totalLastWeek) * 100.0;
            if (overallPct > 0) {
                nudges.add(0, String.format("📊 Overall Weekly Trend: Total spending is UP %.0f%% (%s this week vs %s last week).",
                        overallPct, UITheme.formatCurrency(totalThisWeek), UITheme.formatCurrency(totalLastWeek)));
            } else {
                nudges.add(0, String.format("📊 Overall Weekly Trend: Total spending is DOWN %.0f%% (%s this week vs %s last week).",
                        Math.abs(overallPct), UITheme.formatCurrency(totalThisWeek), UITheme.formatCurrency(totalLastWeek)));
            }
        }

        if (nudges.isEmpty()) {
            nudges.add("Log a few expenses across different weeks to unlock personalized week-over-week Smart Nudges.");
        }
        return nudges;
    }

    /**
     * Scans expenses for identical recurring amounts or descriptions (subscriptions, recharge, rent, passes).
     */
    public static List<RecurringBill> detectRecurringBills(String username, ExpenseManager expenseManager) {
        List<Expense> all = expenseManager.getUserExpenses(username);
        Map<String, List<Expense>> grouped = new LinkedHashMap<>();

        for (Expense e : all) {
            String normDesc = e.getDescription().toLowerCase().replaceAll("[^a-z0-9]", "");
            String key = normDesc + "|" + Math.round(e.getAmount());
            grouped.computeIfAbsent(key, k -> new ArrayList<>()).add(e);
        }

        List<RecurringBill> result = new ArrayList<>();
        Set<String> seenIds = new HashSet<>();

        for (List<Expense> bucket : grouped.values()) {
            if (bucket.size() >= 2) {
                bucket.sort((a, b) -> b.getDate().compareTo(a.getDate()));
                Expense latest = bucket.get(0);
                Expense oldest = bucket.get(bucket.size() - 1);
                long spanDays = Math.max(1, ChronoUnit.DAYS.between(oldest.getDate(), latest.getDate()));
                String freq = spanDays >= 20 ? "Monthly Recurring" : "Frequent Repeat";
                LocalDate nextDue = latest.getDate().plusMonths(1);
                result.add(new RecurringBill(latest.getDescription(), latest.getCategory(),
                        latest.getAmount(), bucket.size(), latest.getDate(), nextDue, freq));
                for (Expense ex : bucket) seenIds.add(ex.getId());
            }
        }

        // Also highlight common subscription/bill keywords even on single entry
        String[] subKeywords = {"netflix", "spotify", "prime", "broadband", "wifi", "recharge", "rent", "gym", "pass"};
        for (Expense e : all) {
            if (seenIds.contains(e.getId())) continue;
            String lower = e.getDescription().toLowerCase();
            for (String kw : subKeywords) {
                if (lower.contains(kw)) {
                    result.add(new RecurringBill(e.getDescription(), e.getCategory(),
                            e.getAmount(), 1, e.getDate(), e.getDate().plusMonths(1), "Likely Subscription"));
                    seenIds.add(e.getId());
                    break;
                }
            }
        }

        return result;
    }
}
