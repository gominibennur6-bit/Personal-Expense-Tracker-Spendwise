package personalexpensetracker;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.*;

/**
 * Simple Report Exporter saving Monthly Expenses as Excel-compatible CSV (.csv)
 * or printable PDF (.pdf) using pure core Java (no external libraries needed).
 */
public final class ReportExporter {

    private ReportExporter() {}

    /**
     * Exports Monthly Expenses Summary + Detailed Transactions to an Excel-compatible CSV file.
     */
    public static void exportMonthlyReportToCsv(File file, String username, int year,
                                                ExpenseManager expenseManager) throws IOException {
        Map<String, Double> monthlyTotals = expenseManager.getMonthlyTotals(username, year);
        Map<Category, Double> categoryTotals = expenseManager.getCategoryTotals(username);
        List<Expense> expenses = expenseManager.getUserExpenses(username);

        try (BufferedWriter w = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            // UTF-8 BOM so Microsoft Excel displays Rupee symbol cleanly
            w.write('\uFEFF');
            w.write("SpendWise Monthly Expense Report - " + year);
            w.newLine();
            w.write("User," + username + ",Generated Date," + LocalDate.now());
            w.newLine();
            w.newLine();

            w.write("Month,Total Expenses (INR)");
            w.newLine();
            for (Map.Entry<String, Double> entry : monthlyTotals.entrySet()) {
                w.write(entry.getKey() + " " + year + "," + String.format(Locale.US, "%.2f", entry.getValue()));
                w.newLine();
            }
            w.newLine();

            w.write("Category,Total Spent (INR)");
            w.newLine();
            for (Map.Entry<Category, Double> entry : categoryTotals.entrySet()) {
                if (entry.getValue() > 0) {
                    w.write(escapeCsv(entry.getKey().getDisplayName()) + "," + String.format(Locale.US, "%.2f", entry.getValue()));
                    w.newLine();
                }
            }
            w.newLine();

            w.write("ID,Date,Time,Category,Payment Method,Description,Amount (INR)");
            w.newLine();
            for (Expense e : expenses) {
                w.write(String.format(Locale.US, "%s,%s,%s,%s,%s,%s,%.2f",
                        escapeCsv(e.getId()),
                        e.getFormattedDate(),
                        e.getFormattedTime(),
                        escapeCsv(e.getCategory().getDisplayName()),
                        escapeCsv(e.getPaymentMethod().getDisplayName()),
                        escapeCsv(e.getDescription()),
                        e.getAmount()));
                w.newLine();
            }
        }
    }

    /**
     * Exports Monthly Expenses Summary & Records as a clean, valid PDF 1.4 document.
     */
    public static void exportMonthlyReportToPdf(File file, String username, int year,
                                                ExpenseManager expenseManager) throws IOException {
        Map<String, Double> monthlyTotals = expenseManager.getMonthlyTotals(username, year);
        List<Expense> expenses = expenseManager.getUserExpenses(username);
        double totalSpent = expenseManager.getTotalExpenses(username);

        List<String> lines = new ArrayList<>();
        lines.add("SPENDWISE - MONTHLY EXPENSE REPORT (" + year + ")");
        lines.add("Account: " + username + "   |   Generated: " + LocalDate.now());
        lines.add("======================================================================");
        lines.add("MONTHLY EXPENSE SUMMARY:");
        for (Map.Entry<String, Double> entry : monthlyTotals.entrySet()) {
            if (entry.getValue() > 0) {
                lines.add(String.format(Locale.US, "  %-10s : Rs. %,.2f", entry.getKey() + " " + year, entry.getValue()));
            }
        }
        lines.add(String.format(Locale.US, "  TOTAL SPENT : Rs. %,.2f", totalSpent));
        lines.add("----------------------------------------------------------------------");
        lines.add("EXPENSE RECORDS (LATEST UP TO 25):");
        int count = 0;
        for (Expense e : expenses) {
            if (count >= 25) break;
            String desc = e.getDescription().length() > 24
                    ? e.getDescription().substring(0, 21) + "..." : e.getDescription();
            lines.add(String.format(Locale.US, "  %s | %-18s | %-24s | Rs. %.2f",
                    e.getDate(), e.getCategory().getDisplayName(), desc, e.getAmount()));
            count++;
        }

        // Build simple valid PDF 1.4 stream
        StringBuilder contentStream = new StringBuilder();
        contentStream.append("BT\n/F1 10 Tf\n40 790 Td\n15 TL\n");
        for (String line : lines) {
            String safe = line.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)");
            contentStream.append("(").append(safe).append(") Tj T*\n");
        }
        contentStream.append("ET\n");
        byte[] streamBytes = contentStream.toString().getBytes(StandardCharsets.US_ASCII);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        List<Integer> offsets = new ArrayList<>();

        writeAscii(baos, "%PDF-1.4\n");

        // 1: Catalog
        offsets.add(baos.size());
        writeAscii(baos, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

        // 2: Pages
        offsets.add(baos.size());
        writeAscii(baos, "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");

        // 3: Page
        offsets.add(baos.size());
        writeAscii(baos, "3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 842] /Contents 4 0 R /Resources << /Font << /F1 5 0 R >> >> >>\nendobj\n");

        // 4: Content Stream
        offsets.add(baos.size());
        writeAscii(baos, "4 0 obj\n<< /Length " + streamBytes.length + " >>\nstream\n");
        baos.write(streamBytes);
        writeAscii(baos, "\nendstream\nendobj\n");

        // 5: Built-in Helvetica/Courier Font (Courier aligns columns cleanly)
        offsets.add(baos.size());
        writeAscii(baos, "5 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Courier >>\nendobj\n");

        int xrefPos = baos.size();
        writeAscii(baos, "xref\n0 " + (offsets.size() + 1) + "\n");
        writeAscii(baos, "0000000000 65535 f \n");
        for (int off : offsets) {
            writeAscii(baos, String.format(Locale.US, "%010d 00000 n \n", off));
        }
        writeAscii(baos, "trailer\n<< /Size " + (offsets.size() + 1) + " /Root 1 0 R >>\nstartxref\n" + xrefPos + "\n%%EOF");

        try (FileOutputStream fos = new FileOutputStream(file)) {
            baos.writeTo(fos);
        }
    }

    private static void writeAscii(OutputStream os, String s) throws IOException {
        os.write(s.getBytes(StandardCharsets.US_ASCII));
    }

    private static String escapeCsv(String text) {
        if (text == null) return "";
        if (text.contains(",") || text.contains("\"") || text.contains("\n") || text.contains("\r")) {
            return "\"" + text.replace("\"", "\"\"") + "\"";
        }
        return text;
    }
}
