package personalexpensetracker;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

/**
 * Custom 2D Painted Bar Chart showing monthly expenditure trends.
 */
public class MonthlyBarChart extends JPanel {

    private Map<String, Double> monthlyData;
    private int selectedYear;

    public MonthlyBarChart() {
        setBackground(UITheme.COLOR_CARD_BG);
        setOpaque(true);
        setPreferredSize(new Dimension(540, 260));
    }

    public void setData(Map<String, Double> data, int year) {
        this.monthlyData = data;
        this.selectedYear = year;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        g2.setFont(UITheme.FONT_SUBHEADER);
        g2.setColor(UITheme.COLOR_TEXT_PRIMARY);
        g2.drawString("Monthly Spending Trends (" + selectedYear + ")", 20, 24);

        if (monthlyData == null || monthlyData.isEmpty()) {
            g2.setFont(UITheme.FONT_REGULAR);
            g2.setColor(UITheme.COLOR_TEXT_MUTED);
            g2.drawString("No data available for this period.", 20, 60);
            g2.dispose();
            return;
        }

        double max = 1000.0;
        for (Double v : monthlyData.values()) {
            if (v != null && v > max) max = v;
        }
        max = Math.ceil(max / 1000.0) * 1000.0;

        int padLeft = 55;
        int padRight = 20;
        int padTop = 45;
        int padBottom = 35;

        int plotW = width - padLeft - padRight;
        int plotH = height - padTop - padBottom;
        int baselineY = height - padBottom;

        // Grid lines
        g2.setFont(UITheme.FONT_SMALL);
        FontMetrics fm = g2.getFontMetrics();
        for (int i = 0; i <= 4; i++) {
            double gVal = (max / 4.0) * i;
            int gY = baselineY - (int) ((gVal / max) * plotH);

            g2.setColor(UITheme.COLOR_BORDER);
            g2.drawLine(padLeft, gY, width - padRight, gY);

            g2.setColor(UITheme.COLOR_TEXT_MUTED);
            String label = gVal >= 1000 ? String.format("%.0fk", gVal / 1000.0) : String.format("%.0f", gVal);
            g2.drawString(label, padLeft - fm.stringWidth(label) - 8, gY + 4);
        }

        // Bars
        int count = monthlyData.size();
        int slotW = plotW / count;
        int barW = Math.max(14, (int) (slotW * 0.52));
        int idx = 0;

        for (Map.Entry<String, Double> e : monthlyData.entrySet()) {
            String mName = e.getKey();
            double amt = e.getValue() != null ? e.getValue() : 0.0;

            int bH = (int) ((amt / max) * plotH);
            int bX = padLeft + (idx * slotW) + (slotW - barW) / 2;
            int bY = baselineY - bH;

            if (amt > 0) {
                GradientPaint gp = new GradientPaint(
                        bX, bY, UITheme.COLOR_ACCENT,
                        bX, baselineY, new Color(59, 130, 246, 170)
                );
                g2.setPaint(gp);
                g2.fillRoundRect(bX, bY, barW, bH, 6, 6);

                g2.setColor(UITheme.COLOR_TEXT_PRIMARY);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
                String aStr = amt >= 1000 ? String.format("%.1fk", amt / 1000.0) : String.format("%.0f", amt);
                g2.drawString(aStr, bX + (barW - g2.getFontMetrics().stringWidth(aStr)) / 2, bY - 4);
            }

            g2.setColor(UITheme.COLOR_TEXT_MUTED);
            g2.setFont(UITheme.FONT_SMALL);
            g2.drawString(mName, bX + (barW - g2.getFontMetrics().stringWidth(mName)) / 2, baselineY + 16);
            idx++;
        }

        g2.dispose();
    }
}
