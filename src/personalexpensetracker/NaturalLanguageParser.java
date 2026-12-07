package personalexpensetracker;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Natural Language "Quick-Add" Parser using Java Regex (Pattern & Matcher).
 * Converts plain sentences like:
 *   "Paid 450 for pizza yesterday"
 *   "200 uber today via upi"
 *   "Spent 1200 on amazon shoes 2 days ago"
 * into structured Expense fields (amount, category, payment method, date, description).
 */
public final class NaturalLanguageParser {

    public static class ParsedExpense {
        public final double amount;
        public final Category category;
        public final PaymentMethod paymentMethod;
        public final LocalDate date;
        public final LocalTime time;
        public final String description;

        public ParsedExpense(double amount, Category category, PaymentMethod paymentMethod,
                             LocalDate date, LocalTime time, String description) {
            this.amount = amount;
            this.category = category;
            this.paymentMethod = paymentMethod;
            this.date = date;
            this.time = time;
            this.description = description;
        }
    }

    // Matches amounts like 450, 450.50, Rs 450, ₹1,200.00 (skips "2 days ago" numbers)
    private static final Pattern CURRENCY_PATTERN = Pattern.compile(
            "(?:rs\\.?|inr|₹)?\\s*(\\d+(?:,\\d{2,3})*(?:\\.\\d{1,2})?)",
            Pattern.CASE_INSENSITIVE);
    private static final Pattern DAYS_AGO_PATTERN = Pattern.compile(
            "(\\d+)\\s+days?\\s+ago", Pattern.CASE_INSENSITIVE);
    private static final Pattern ISO_DATE_PATTERN = Pattern.compile(
            "(\\d{4}-\\d{2}-\\d{2})");

    private static final Map<String, Category> KEYWORD_CATEGORY_MAP = new LinkedHashMap<>();

    static {
        // Food & Dining
        for (String k : new String[]{"pizza", "burger", "lunch", "dinner", "breakfast", "snack", "snacks",
                "coffee", "tea", "chai", "canteen", "zomato", "swiggy", "biryani", "dosa", "idli",
                "meal", "meals", "restaurant", "cafe", "food", "dominos", "kfc", "mcdonalds", "icecream"}) {
            KEYWORD_CATEGORY_MAP.put(k, Category.FOOD);
        }
        // Travel & Transport
        for (String k : new String[]{"uber", "ola", "rapido", "auto", "rickshaw", "bus", "bmtc",
                "metro", "train", "cab", "taxi", "petrol", "diesel", "fuel", "flight", "ticket",
                "travel", "toll", "parking"}) {
            KEYWORD_CATEGORY_MAP.put(k, Category.TRAVEL);
        }
        // Shopping
        for (String k : new String[]{"amazon", "flipkart", "myntra", "meesho", "shirt", "shoes",
                "dress", "clothes", "jeans", "watch", "bag", "shopping", "mall", "gift", "hoodie"}) {
            KEYWORD_CATEGORY_MAP.put(k, Category.SHOPPING);
        }
        // Education
        for (String k : new String[]{"book", "books", "textbook", "notes", "xerox", "print",
                "printout", "pen", "notebook", "stationery", "course", "udemy", "exam", "fee",
                "tuition", "college", "lab", "education"}) {
            KEYWORD_CATEGORY_MAP.put(k, Category.EDUCATION);
        }
        // Bills & Utilities
        for (String k : new String[]{"recharge", "wifi", "broadband", "internet", "electricity",
                "power", "water", "bill", "bills", "mobile", "airtel", "jio", "vi", "rent",
                "gas", "cylinder", "bescom"}) {
            KEYWORD_CATEGORY_MAP.put(k, Category.BILLS);
        }
        // Healthcare
        for (String k : new String[]{"medicine", "medicines", "pharmacy", "apollo", "medplus",
                "doctor", "hospital", "clinic", "tablet", "tablets", "syrup", "health", "checkup",
                "dental", "medical"}) {
            KEYWORD_CATEGORY_MAP.put(k, Category.HEALTHCARE);
        }
        // Entertainment
        for (String k : new String[]{"netflix", "spotify", "prime", "hotstar", "youtube", "movie",
                "movies", "cinema", "pvr", "inox", "game", "games", "concert", "show", "bowling",
                "party", "entertainment"}) {
            KEYWORD_CATEGORY_MAP.put(k, Category.ENTERTAINMENT);
        }
        // Groceries
        for (String k : new String[]{"milk", "bread", "vegetable", "vegetables", "fruit", "fruits",
                "grocery", "groceries", "blinkit", "zepto", "instamart", "bigbasket", "dmart",
                "supermarket", "rice", "eggs"}) {
            KEYWORD_CATEGORY_MAP.put(k, Category.GROCERIES);
        }
    }

    private NaturalLanguageParser() {}

    public static ParsedExpense parse(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter a sentence like: \"Paid 450 for pizza yesterday\"");
        }

        String raw = input.trim();
        String lower = raw.toLowerCase();

        // 1. Extract Date
        LocalDate date = LocalDate.now();
        String withoutDate = raw;

        Matcher isoMatcher = ISO_DATE_PATTERN.matcher(raw);
        Matcher daysAgoMatcher = DAYS_AGO_PATTERN.matcher(raw);

        if (isoMatcher.find()) {
            try {
                date = LocalDate.parse(isoMatcher.group(1));
                withoutDate = withoutDate.replace(isoMatcher.group(0), " ");
            } catch (Exception ignored) {}
        } else if (daysAgoMatcher.find()) {
            int days = Integer.parseInt(daysAgoMatcher.group(1));
            date = date.minusDays(days);
            withoutDate = withoutDate.replace(daysAgoMatcher.group(0), " ");
        } else if (lower.contains("day before yesterday")) {
            date = date.minusDays(2);
            withoutDate = withoutDate.replaceAll("(?i)day before yesterday", " ");
        } else if (lower.contains("yesterday")) {
            date = date.minusDays(1);
            withoutDate = withoutDate.replaceAll("(?i)\\byesterday\\b", " ");
        } else if (lower.contains("today")) {
            withoutDate = withoutDate.replaceAll("(?i)\\btoday\\b", " ");
        } else if (lower.contains("last week")) {
            date = date.minusDays(7);
            withoutDate = withoutDate.replaceAll("(?i)\\blast week\\b", " ");
        }

        // 2. Extract Amount using Regex
        double amount = -1;
        String matchedAmountToken = "";
        Matcher amountMatcher = CURRENCY_PATTERN.matcher(withoutDate);
        while (amountMatcher.find()) {
            String numText = amountMatcher.group(1).replace(",", "");
            try {
                double candidate = Double.parseDouble(numText);
                if (candidate > 0) {
                    amount = candidate;
                    matchedAmountToken = amountMatcher.group(0);
                    break;
                }
            } catch (NumberFormatException ignored) {}
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Could not find a valid amount (e.g., \"Paid 450 for pizza yesterday\").");
        }

        // 3. Detect Category by Keyword matching
        Category category = Category.OTHERS;
        for (Map.Entry<String, Category> entry : KEYWORD_CATEGORY_MAP.entrySet()) {
            if (Pattern.compile("\\b" + Pattern.quote(entry.getKey()) + "\\b", Pattern.CASE_INSENSITIVE)
                    .matcher(lower).find()) {
                category = entry.getValue();
                break;
            }
        }

        // 4. Detect Payment Method
        PaymentMethod payment = PaymentMethod.UPI;
        if (lower.contains("cash")) {
            payment = PaymentMethod.CASH;
        } else if (lower.contains("credit")) {
            payment = PaymentMethod.CREDIT_CARD;
        } else if (lower.contains("debit") || lower.contains("card")) {
            payment = PaymentMethod.DEBIT_CARD;
        } else if (lower.contains("netbanking") || lower.contains("net banking") || lower.contains("neft")) {
            payment = PaymentMethod.NET_BANKING;
        }

        // 5. Build clean Description from remaining meaningful words
        String desc = withoutDate.replaceFirst(Pattern.quote(matchedAmountToken), " ");
        desc = desc.replaceAll("(?i)\\b(paid|spent|bought|ordered|got|for|on|at|to|via|by|using|with|rs|inr)\\b", " ");
        desc = desc.replaceAll("₹", " ").replaceAll("\\s+", " ").trim();
        if (desc.isEmpty()) {
            desc = category.getDisplayName();
        } else {
            desc = Character.toUpperCase(desc.charAt(0)) + desc.substring(1);
        }

        return new ParsedExpense(amount, category, payment, date, LocalTime.now(), desc);
    }
}
