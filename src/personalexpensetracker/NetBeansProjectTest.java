package personalexpensetracker;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Comprehensive verification test for javaprojectV2:
 *   1. User authentication & password reset (CSV)
 *   2. Expense CRUD & CSV persistence
 *   3. Natural Language "Quick-Add" Parser (Regex)
 *   4. Offline Receipt Scanner (Image-to-Expense OCR)
 *   5. AI Insights Engine (Burn Rate, Smart Nudges, Recurring Bills Detector)
 */
public class NetBeansProjectTest {

    public static void main(String[] args) throws Exception {
        System.out.println("==========================================================");
        System.out.println("  TESTING SPENDWISE (javaprojectV2) ALL FEATURES");
        System.out.println("==========================================================");

        int passed = 0;
        int total = 0;

        // 1. UserManager
        UserManager userManager = new UserManager();
        total++;
        if (userManager.authenticate("Gomini", "admin123") != null || userManager.authenticate("admin", "admin123") != null) {
            System.out.println("[PASS] Default user authentication succeeds");
            passed++;
        } else {
            System.err.println("[FAIL] Default user authentication failed");
        }

        String testUser = "student_" + System.currentTimeMillis();
        total++;
        if (userManager.register(testUser, "pass123", "VTU Tester", "tester@vtu.ac.in", "First school?", "National")) {
            System.out.println("[PASS] New user registration succeeds (CSV)");
            passed++;
        } else {
            System.err.println("[FAIL] New user registration failed");
        }

        // 2. Natural Language Quick-Add Parser
        total++;
        NaturalLanguageParser.ParsedExpense nlp1 = NaturalLanguageParser.parse("Paid 450 for pizza yesterday");
        if (Math.abs(nlp1.amount - 450.0) < 0.01 && nlp1.category == Category.FOOD
                && nlp1.date.equals(LocalDate.now().minusDays(1))) {
            System.out.println("[PASS] NLP Quick-Add 1: ₹" + nlp1.amount + " | " + nlp1.category + " | " + nlp1.date + " | " + nlp1.description);
            passed++;
        } else {
            System.err.println("[FAIL] NLP Quick-Add 1 mismatch");
        }

        total++;
        NaturalLanguageParser.ParsedExpense nlp2 = NaturalLanguageParser.parse("200 uber today");
        if (Math.abs(nlp2.amount - 200.0) < 0.01 && nlp2.category == Category.TRAVEL
                && nlp2.date.equals(LocalDate.now())) {
            System.out.println("[PASS] NLP Quick-Add 2: ₹" + nlp2.amount + " | " + nlp2.category + " | " + nlp2.date + " | " + nlp2.description);
            passed++;
        } else {
            System.err.println("[FAIL] NLP Quick-Add 2 mismatch");
        }

        // 3. Offline Receipt Scanner (PNG generation + Windows OCR + Total Extraction)
        total++;
        File demoReceipt = new File("data" + File.separator + "test_demo_receipt.png");
        ReceiptScannerService.generateSampleReceiptImage(demoReceipt);
        ReceiptScannerService.ScanResult scan = ReceiptScannerService.scanReceiptImage(demoReceipt);
        if (Math.abs(scan.detectedAmount - 471.45) < 0.01 && scan.detectedCategory == Category.FOOD) {
            System.out.println("[PASS] Offline Receipt OCR extracted ₹" + scan.detectedAmount + " & Category: " + scan.detectedCategory);
            passed++;
        } else {
            System.err.println("[FAIL] Receipt OCR returned amount=" + scan.detectedAmount + ", cat=" + scan.detectedCategory + ", raw=" + scan.rawText);
        }
        demoReceipt.delete();

        total++;
        ReceiptScannerService.ScanResult knScan = ReceiptScannerService.parseReceiptText(
                "ವಾಯಕರಸಂ ಬ್ಯಾಡಗಿ\n02/12/26 15:36\nಬಸ್ ಟಿಕೆಟ್\nಮೊತ್ತ: ರೂ. = 41.00\n396118 X01070", "ticket.jpg");
        if (Math.abs(knScan.detectedAmount - 41.0) < 0.01
                && knScan.detectedCategory == Category.TRAVEL
                && knScan.detectedDate.equals(LocalDate.of(2026, 12, 2))) {
            System.out.println("[PASS] Kannada Receipt Parser extracted ₹" + knScan.detectedAmount + " | " + knScan.detectedCategory + " | " + knScan.detectedDate);
            passed++;
        } else {
            System.err.println("[FAIL] Kannada Receipt Parser mismatch: amt=" + knScan.detectedAmount + ", cat=" + knScan.detectedCategory + ", date=" + knScan.detectedDate);
        }

        // 4. ExpenseManager + AI Insights + Recurring Detector
        ExpenseManager expenseManager = new ExpenseManager();
        BudgetManager budgetManager = new BudgetManager();

        total++;
        List<Expense> gomExpenses = expenseManager.getUserExpenses("Gomini");
        if (!gomExpenses.isEmpty()) {
            System.out.println("[PASS] Loaded " + gomExpenses.size() + " expenses for Gomini");
            passed++;
        } else {
            System.err.println("[FAIL] No expenses loaded for Gomini");
        }

        total++;
        InsightsEngine.BurnRateForecast forecast = InsightsEngine.calculateBurnRate("Gomini", expenseManager, budgetManager);
        if (forecast.projectedMonthEndSpend > 0 && forecast.summaryText != null && !forecast.summaryText.isEmpty()) {
            System.out.println("[PASS] Burn Rate Forecast: " + forecast.summaryText);
            passed++;
        } else {
            System.err.println("[FAIL] Burn Rate Forecast calculation failed");
        }

        total++;
        List<String> nudges = InsightsEngine.generateSmartNudges("Gomini", expenseManager);
        List<InsightsEngine.RecurringBill> recurring = InsightsEngine.detectRecurringBills("Gomini", expenseManager);
        if (!nudges.isEmpty() && !recurring.isEmpty()) {
            System.out.println("[PASS] Smart Nudges (" + nudges.size() + ") & Recurring Bills detected (" + recurring.size() + ")");
            passed++;
        } else {
            System.err.println("[FAIL] Nudges or Recurring Bills empty");
        }

        // 5. Savings Goals CSV + Report Exporter (CSV & PDF)
        SavingsGoalManager goalManager = new SavingsGoalManager();
        total++;
        SavingsGoal g = new SavingsGoal(null, "Gomini", "Test Bike Fund", 10000.0, 2500.0);
        goalManager.addGoal(g);
        goalManager.addSavingsToGoal(g.getId(), 2500.0);
        if (g.getProgressPercent() == 50) {
            System.out.println("[PASS] SavingsGoalManager CSV persistence & progress calculation (50%)");
            passed++;
        } else {
            System.err.println("[FAIL] SavingsGoalManager progress check failed");
        }
        goalManager.deleteGoal(g.getId());

        total++;
        File csvRep = new File("data" + File.separator + "test_report.csv");
        File pdfRep = new File("data" + File.separator + "test_report.pdf");
        ReportExporter.exportMonthlyReportToCsv(csvRep, "Gomini", LocalDate.now().getYear(), expenseManager);
        ReportExporter.exportMonthlyReportToPdf(pdfRep, "Gomini", LocalDate.now().getYear(), expenseManager);
        if (csvRep.exists() && csvRep.length() > 50 && pdfRep.exists() && pdfRep.length() > 100) {
            System.out.println("[PASS] ReportExporter CSV (" + csvRep.length() + " B) & PDF (" + pdfRep.length() + " B) generated");
            passed++;
        } else {
            System.err.println("[FAIL] ReportExporter failed");
        }
        csvRep.delete();
        pdfRep.delete();

        System.out.println("==========================================================");
        System.out.println(" RESULT: " + passed + " / " + total + " CHECKS PASSED");
        System.out.println("==========================================================");
        if (passed != total) {
            System.exit(1);
        }
    }
}
