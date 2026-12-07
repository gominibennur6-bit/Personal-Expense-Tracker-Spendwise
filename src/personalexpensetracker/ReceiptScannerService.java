package personalexpensetracker;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Multi-Language Offline Receipt Scanner (Image-to-Expense).
 * Features:
 *   1. Image Pre-processing (2x Bicubic upscale + stamp/background suppression + contrast boost)
 *      for sharp OCR on crumpled thermal receipts and mobile camera photos.
 *   2. Multi-Language OCR Engine (checks all installed Tesseract languages first, then all
 *      installed Windows OCR recognizer languages).
 *   3. Language-Independent Amount, Date (dd/MM/yy, dd/MM/yyyy, yyyy-MM-dd), and Category parser:
 *      ignores serial/ticket numbers, barcodes, and years; prioritizes explicit Total / = / currency cues.
 */
public final class ReceiptScannerService {

    public static class ScanResult {
        public final String rawText;
        public final double detectedAmount;
        public final Category detectedCategory;
        public final LocalDate detectedDate;
        public final String detectedDescription;
        public final String detectedLanguageInfo;

        public ScanResult(String rawText, double detectedAmount, Category detectedCategory,
                          LocalDate detectedDate, String detectedDescription, String detectedLanguageInfo) {
            this.rawText = rawText;
            this.detectedAmount = detectedAmount;
            this.detectedCategory = detectedCategory;
            this.detectedDate = detectedDate;
            this.detectedDescription = detectedDescription;
            this.detectedLanguageInfo = detectedLanguageInfo;
        }
    }

    // Multi-language Total / Payable keywords (English, Kannada, Hindi/Marathi, Tamil, Telugu, Malayalam, EU)
    private static final Pattern TOTAL_LINE_PATTERN = Pattern.compile(
            "(?:grand\\s*total|net\\s*payable|amount\\s*due|total\\s*amount|total|payable|paid|bill\\s*amount|" +
            "ಮೊತ್ತ|ಒಟ್ಟು|ಪಾವತಿ|कुल|योग|राशि|மொத்தம்|మొத்தம்|ആകെ|gesamt|montant|importe|totale|summe)" +
            "[^\\d\\n]{0,18}?(?:rs\\.?|inr|₹|ರೂ\\.?|\\$|€|£)?\\s*(\\d+(?:,\\d{2,3})*(?:\\.\\d{1,2})?)",
            Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

    // Universal "= <amount>" or explicit currency "<symbol> <amount>" cues (works in ANY language)
    private static final Pattern EQUALS_OR_CURRENCY_PATTERN = Pattern.compile(
            "(?:=|rs\\.?|inr|₹|ರೂ\\.?|\\$|€|£)\\s*(\\d+(?:,\\d{2,3})*(?:\\.\\d{1,2})?)",
            Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

    // Plausible decimal money amounts like 41.00 or 1,250.50 (ignores whole serial numbers like 390118)
    private static final Pattern DECIMAL_AMOUNT_PATTERN = Pattern.compile(
            "\\b(\\d{1,6}(?:,\\d{2,3})*\\.\\d{2})\\b");

    private static final Pattern ISO_DATE_PATTERN = Pattern.compile("\\b(\\d{4}-\\d{2}-\\d{2})\\b");
    private static final Pattern DMY4_DATE_PATTERN = Pattern.compile("\\b(\\d{2}[/-]\\d{2}[/-]\\d{4})\\b");
    private static final Pattern DMY2_DATE_PATTERN = Pattern.compile("\\b(\\d{2}[/-]\\d{2}[/-]\\d{2})\\b");

    private ReceiptScannerService() {}

    /**
     * Scans a receipt image in ANY language offline using preprocessing + Tesseract / Windows OCR.
     */
    public static ScanResult scanReceiptImage(File imageFile) throws IOException {
        if (imageFile == null || !imageFile.exists()) {
            throw new FileNotFoundException("Selected receipt file does not exist.");
        }

        // Pre-process photo (2x upscale + background stamp cleanup + crisp contrast)
        File processedTemp = null;
        File fileToScan = imageFile;
        try {
            processedTemp = preprocessForOcr(imageFile);
            if (processedTemp != null && processedTemp.exists()) {
                fileToScan = processedTemp;
            }
        } catch (Exception ignored) {}

        StringBuilder langInfo = new StringBuilder();
        String rawText = "";

        try {
            // 1. Try Tesseract with all installed language packs (if installed on system)
            String tessResult = runTesseractMultiLang(fileToScan, langInfo);
            if (tessResult != null && !tessResult.trim().isEmpty()) {
                rawText = tessResult;
            } else {
                // 2. Try Windows built-in OCR across all installed recognizer languages
                String winResult = runWindowsMultiLangOcr(fileToScan, langInfo);
                // Also run on original image if preprocessed output was sparse
                if (winResult == null || winResult.trim().length() < 12) {
                    String origWin = runWindowsMultiLangOcr(imageFile, new StringBuilder());
                    if (origWin != null && origWin.length() > (winResult != null ? winResult.length() : 0)) {
                        winResult = origWin;
                    }
                }
                rawText = winResult != null ? winResult : "";
            }
        } finally {
            if (processedTemp != null && processedTemp.exists()) {
                processedTemp.delete();
            }
        }

        if (rawText.trim().isEmpty()) {
            rawText = "(Could not read clear text from image; filename analyzed: " + imageFile.getName() + ")";
        }

        ScanResult parsed = parseReceiptText(rawText, imageFile.getName());
        return new ScanResult(
                parsed.rawText,
                parsed.detectedAmount,
                parsed.detectedCategory,
                parsed.detectedDate,
                parsed.detectedDescription,
                langInfo.length() > 0 ? langInfo.toString() : "Windows Built-in OCR"
        );
    }

    /**
     * Upscales image 2x and boosts contrast while suppressing colored watermarks/stamps
     * so thermal receipts and multi-language fonts read much more accurately.
     */
    private static File preprocessForOcr(File input) throws IOException {
        BufferedImage src = ImageIO.read(input);
        if (src == null) return null;

        int w = src.getWidth();
        int h = src.getHeight();
        int scale = (Math.max(w, h) < 1100) ? 2 : 1;
        int tw = w * scale;
        int th = h * scale;

        BufferedImage scaled = new BufferedImage(tw, th, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = scaled.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2.drawImage(src, 0, 0, tw, th, null);
        g2.dispose();

        // Suppress colored stamps (like pink/red watermarks) by emphasizing dark ink across RGB
        for (int y = 0; y < th; y++) {
            for (int x = 0; x < tw; x++) {
                int rgb = scaled.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;
                // Colored stamps usually have high saturation (R much higher than G/B); dark printed ink has low R, G, B
                int lum = (int) (0.299 * r + 0.587 * g + 0.114 * b);
                int maxC = Math.max(r, Math.max(g, b));
                int minC = Math.min(r, Math.min(g, b));
                if ((maxC - minC) > 35 && minC > 85) {
                    lum = 245; // Wash out colored stamp
                } else {
                    // Stretch contrast around ink threshold
                    lum = lum < 145 ? Math.max(0, (int) (lum * 0.7)) : Math.min(255, (int) (lum * 1.15));
                }
                int grayRgb = (lum << 16) | (lum << 8) | lum;
                scaled.setRGB(x, y, grayRgb);
            }
        }

        File temp = File.createTempFile("spendwise_ocr_", ".png");
        ImageIO.write(scaled, "png", temp);
        return temp;
    }

    /**
     * Parses raw OCR text in any language into structured amount, category, date, and description.
     */
    public static ScanResult parseReceiptText(String rawText, String fallbackName) {
        String text = rawText != null ? rawText : "";
        String cleanNoDatesTimes = text
                .replaceAll("\\b\\d{2}[/-]\\d{2}[/-]\\d{2,4}\\b", " ")
                .replaceAll("\\b\\d{4}-\\d{2}-\\d{2}\\b", " ")
                .replaceAll("\\b\\d{2}:\\d{2}(?::\\d{2})?\\b", " ");

        double totalAmount = -1.0;

        // 1. Highest priority: Explicit multi-language Total line ("Total", "Grand Total", "ಮೊತ್ತ", "कुल", etc.)
        Matcher totalMatcher = TOTAL_LINE_PATTERN.matcher(cleanNoDatesTimes);
        while (totalMatcher.find()) {
            double val = parseDoubleSafe(totalMatcher.group(1));
            if (val >= 0 && val < 500_000) {
                totalAmount = Math.max(totalAmount, val);
            }
        }

        // 2. Second priority: Universal "= <amount>" or currency symbol ("₹ 41.00", "Rs. 450", "= 0.00")
        if (totalAmount < 0) {
            List<Double> eqAmounts = new ArrayList<>();
            Matcher eqMatcher = EQUALS_OR_CURRENCY_PATTERN.matcher(cleanNoDatesTimes);
            while (eqMatcher.find()) {
                String token = eqMatcher.group(1).replace(",", "");
                double val = parseDoubleSafe(token);
                boolean looksLikeSerial = !token.contains(".") && val > 25000;
                if (!looksLikeSerial && val >= 0 && val < 500_000) {
                    eqAmounts.add(val);
                }
            }
            if (!eqAmounts.isEmpty()) {
                // On bills with "= 41.00" and final "= 0.00" (e.g., Free Ticket), take the final "= amount"
                // if explicitly marked FREE/ಉಚಿತ, otherwise take the highest currency amount!
                String lower = text.toLowerCase();
                boolean isFreeBill = lower.contains("free") || lower.contains("freeticket")
                        || text.contains("ಉಚಿತ") || text.contains("मुफ्त");
                if (isFreeBill && eqAmounts.get(eqAmounts.size() - 1) == 0.0) {
                    totalAmount = 0.0;
                } else {
                    for (double v : eqAmounts) {
                        if (v > totalAmount) totalAmount = v;
                    }
                }
            }
        }

        // 3. Third priority: Plausible decimal currency amounts (e.g. 41.00, 367.50) — skips integer serials like 390118!
        if (totalAmount < 0) {
            Matcher decMatcher = DECIMAL_AMOUNT_PATTERN.matcher(cleanNoDatesTimes);
            while (decMatcher.find()) {
                double val = parseDoubleSafe(decMatcher.group(1));
                if (val > totalAmount && val < 500_000) {
                    totalAmount = val;
                }
            }
        }

        if (totalAmount < 0) {
            totalAmount = 0.0;
        }

        // 4. Extract Date (supports yyyy-MM-dd, dd/MM/yyyy, AND dd/MM/yy like 02/12/26)
        LocalDate date = LocalDate.now();
        Matcher isoM = ISO_DATE_PATTERN.matcher(text);
        Matcher dmy4M = DMY4_DATE_PATTERN.matcher(text);
        Matcher dmy2M = DMY2_DATE_PATTERN.matcher(text);
        if (isoM.find()) {
            try { date = LocalDate.parse(isoM.group(1)); } catch (Exception ignored) {}
        } else if (dmy4M.find()) {
            String ds = dmy4M.group(1).replace('-', '/');
            try { date = LocalDate.parse(ds, DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.ENGLISH)); } catch (Exception ignored) {}
        } else if (dmy2M.find()) {
            String ds = dmy2M.group(1).replace('-', '/');
            try { date = LocalDate.parse(ds, DateTimeFormatter.ofPattern("dd/MM/yy", Locale.ENGLISH)); } catch (Exception ignored) {}
        }

        // 5. Infer Category & Description across English, Kannada, Hindi, Tamil, Telugu, etc.
        Category category = detectCategoryFromReceipt(text + " " + (fallbackName != null ? fallbackName : ""));
        String desc = extractMerchantSummary(text, category);

        return new ScanResult(text.trim(), totalAmount, category, date, desc, "");
    }

    private static Category detectCategoryFromReceipt(String combined) {
        String lower = combined.toLowerCase();
        // Travel & Transport (Bus tickets, Free Ticket, Express, Metro, Cab, Fuel)
        if (lower.contains("uber") || lower.contains("ola") || lower.contains("rapido")
                || lower.contains("petrol") || lower.contains("diesel") || lower.contains("fuel")
                || lower.contains("indian oil") || lower.contains("bmtc") || lower.contains("ksrtc")
                || lower.contains("nwkrtc") || lower.contains("metro") || lower.contains("express")
                || lower.contains("ticket") || lower.contains("freeticket") || lower.contains("railway")
                || combined.contains("ಸಾರಿಗೆ") || combined.contains("ಟಿಕೆಟ್") || combined.contains("ಟಿಕೇಟ")
                || combined.contains("ಬಸ್") || combined.contains("यात्रा") || combined.contains("टिकट")
                || combined.contains("बस")) {
            return Category.TRAVEL;
        }
        // Food & Dining
        if (lower.contains("pizza") || lower.contains("dominos") || lower.contains("cafe")
                || lower.contains("restaurant") || lower.contains("swiggy") || lower.contains("zomato")
                || lower.contains("coffee") || lower.contains("hotel") || lower.contains("darshini")
                || lower.contains("food") || lower.contains("bakery")
                || combined.contains("ಉಪಹಾರ") || combined.contains("ಹೋಟೆಲ್") || combined.contains("ಭೋಜನ")
                || combined.contains("भोजन") || combined.contains("होटल") || combined.contains("चाय")) {
            return Category.FOOD;
        }
        // Healthcare
        if (lower.contains("pharmacy") || lower.contains("apollo") || lower.contains("medplus")
                || lower.contains("hospital") || lower.contains("clinic") || lower.contains("medical")
                || combined.contains("ಔಷಧ") || combined.contains("ಆಸ್ಪತ್ರೆ")
                || combined.contains("दवा") || combined.contains("अस्पताल")) {
            return Category.HEALTHCARE;
        }
        // Groceries
        if (lower.contains("mart") || lower.contains("supermarket") || lower.contains("grocery")
                || lower.contains("milk") || lower.contains("bigbasket") || lower.contains("blinkit")
                || lower.contains("nandini") || combined.contains("ಕಿರಾಣಿ") || combined.contains("ಹಾಲು")
                || combined.contains("किराना")) {
            return Category.GROCERIES;
        }
        // Education
        if (lower.contains("book") || lower.contains("xerox") || lower.contains("stationery")
                || lower.contains("college") || combined.contains("ಪುಸ್ತಕ") || combined.contains("ಕಾಲೇಜು")
                || combined.contains("किताब")) {
            return Category.EDUCATION;
        }
        // Bills & Utilities
        if (lower.contains("bescom") || lower.contains("airtel") || lower.contains("jio")
                || lower.contains("electricity") || lower.contains("bill") || lower.contains("broadband")
                || combined.contains("ವಿದ್ಯುತ್") || combined.contains("ಬಿಲ್") || combined.contains("बिजली")) {
            return Category.BILLS;
        }
        // Entertainment
        if (lower.contains("pvr") || lower.contains("inox") || lower.contains("cinema")
                || lower.contains("netflix") || combined.contains("ಸಿನಿಮಾ")) {
            return Category.ENTERTAINMENT;
        }
        // Shopping
        if (lower.contains("amazon") || lower.contains("flipkart") || lower.contains("trends")
                || lower.contains("zudio") || lower.contains("mall")) {
            return Category.SHOPPING;
        }
        return Category.OTHERS;
    }

    private static String extractMerchantSummary(String text, Category category) {
        String[] lines = text.split("\\R+");
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.length() >= 4 && trimmed.length() <= 50
                    && trimmed.matches(".*[\\p{L}]{3,}.*")
                    && !trimmed.toLowerCase().contains("date:")
                    && !trimmed.toLowerCase().contains("gst")) {
                return "Receipt: " + trimmed;
            }
        }
        return "Scanned Receipt (" + category.getDisplayName() + ")";
    }

    private static double parseDoubleSafe(String s) {
        try {
            return Double.parseDouble(s.replace(",", "").trim());
        } catch (Exception e) {
            return -1.0;
        }
    }

    /**
     * Runs Windows built-in OCR across ALL installed language packs (e.g., en-US, kn-IN, hi-IN, ta-IN...)
     * and combines recognized text if multiple languages are installed on Windows.
     */
    private static String runWindowsMultiLangOcr(File imageFile, StringBuilder langInfoOut) {
        try {
            String safePath = imageFile.getAbsolutePath().replace("'", "''");
            String psScript =
                    "Add-Type -AssemblyName System.Runtime.WindowsRuntime; " +
                    "$null = [Windows.Graphics.Imaging.BitmapDecoder, Windows.Graphics.Imaging, ContentType=WindowsRuntime]; " +
                    "$null = [Windows.Media.Ocr.OcrEngine, Windows.Foundation, ContentType=WindowsRuntime]; " +
                    "$asTaskGeneric = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1' })[0]; " +
                    "function Await($WinRtTask, $ResultType) { $m = $asTaskGeneric.MakeGenericMethod($ResultType); $t = $m.Invoke($null, @($WinRtTask)); $t.Wait(-1) | Out-Null; $t.Result }; " +
                    "$fs = [System.IO.File]::OpenRead('" + safePath + "'); " +
                    "$ras = [System.IO.WindowsRuntimeStreamExtensions]::AsRandomAccessStream($fs); " +
                    "$decoder = Await ([Windows.Graphics.Imaging.BitmapDecoder]::CreateAsync($ras)) ([Windows.Graphics.Imaging.BitmapDecoder]); " +
                    "$bmp = Await ($decoder.GetSoftwareBitmapAsync()) ([Windows.Graphics.Imaging.SoftwareBitmap]); " +
                    "$langs = [Windows.Media.Ocr.OcrEngine]::AvailableRecognizerLanguages; " +
                    "$langTags = ($langs | ForEach-Object { $_.LanguageTag }) -join ','; " +
                    "Write-Output ('LANGS:' + $langTags); " +
                    "$seen = New-Object System.Collections.Generic.HashSet[string]; " +
                    "foreach ($l in $langs) { " +
                    "  $eng = [Windows.Media.Ocr.OcrEngine]::TryCreateFromLanguage($l); " +
                    "  if ($null -ne $eng) { " +
                    "    $res = Await ($eng.RecognizeAsync($bmp)) ([Windows.Media.Ocr.OcrResult]); " +
                    "    if (-not [string]::IsNullOrWhiteSpace($res.Text) -and $seen.Add($res.Text.Trim())) { Write-Output $res.Text } " +
                    "  } " +
                    "} " +
                    "$fs.Dispose()";

            ProcessBuilder pb = new ProcessBuilder("powershell", "-NoProfile", "-ExecutionPolicy", "Bypass", "-Command", psScript);
            pb.redirectErrorStream(true);
            Process process = pb.start();

            StringBuilder output = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.startsWith("LANGS:")) {
                        if (langInfoOut != null) {
                            langInfoOut.setLength(0);
                            langInfoOut.append("Windows OCR Languages: ").append(line.substring(6));
                        }
                    } else {
                        output.append(line).append("\n");
                    }
                }
            }
            process.waitFor();
            return output.toString().trim();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * If Tesseract OCR is installed, automatically discovers all installed language models
     * (e.g. eng+kan+hin+tam+tel+...) and scans using all of them simultaneously.
     */
    private static String runTesseractMultiLang(File imageFile, StringBuilder langInfoOut) {
        try {
            ProcessBuilder listPb = new ProcessBuilder("tesseract", "--list-langs");
            listPb.redirectErrorStream(true);
            Process listProc = listPb.start();
            List<String> langs = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(listProc.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (!line.isEmpty() && !line.startsWith("List of") && !line.equalsIgnoreCase("osd")) {
                        langs.add(line);
                    }
                }
            }
            if (listProc.waitFor() != 0 || langs.isEmpty()) return "";

            String langArg = String.join("+", langs);
            if (langInfoOut != null) {
                langInfoOut.setLength(0);
                langInfoOut.append("Tesseract Multi-Lang (").append(langArg).append(")");
            }

            ProcessBuilder pb = new ProcessBuilder("tesseract", imageFile.getAbsolutePath(), "stdout", "-l", langArg);
            pb.redirectErrorStream(true);
            Process process = pb.start();
            StringBuilder sb = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line).append("\n");
                }
            }
            int code = process.waitFor();
            return code == 0 ? sb.toString().trim() : "";
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Helper to generate a clean sample PNG bill for live classroom / viva demo.
     */
    public static File generateSampleReceiptImage(File destinationFile) throws IOException {
        BufferedImage img = new BufferedImage(460, 280, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, 460, 280);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("DOMINOS PIZZA INDIA", 30, 40);

        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.drawString("Date: " + LocalDate.now().toString(), 30, 80);
        g.drawString("Cheese Burst Pizza        350.00", 30, 125);
        g.drawString("Garlic Breadsticks         99.00", 30, 155);
        g.drawString("GST 5%                     22.45", 30, 185);

        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Grand Total: Rs. 471.45", 30, 235);
        g.dispose();

        if (destinationFile.getParentFile() != null) {
            destinationFile.getParentFile().mkdirs();
        }
        ImageIO.write(img, "png", destinationFile);
        return destinationFile;
    }
}
