package personalexpensetracker;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.util.Map;

/**
 * Custom 2D Painted Donut/Pie Chart displaying category-wise spending.
 */
public class CategoryPieChart extends JPanel {

    private Map<Category, Double> data;
    private double totalAmount = 0.0;

    public CategoryPieChart() {
        setBackground(UITheme.COLOR_CARD_BG);
        setOpaque(true);
        setPreferredSize(new Dimension(460, 260));
    }

    public void setData(Map<Category, Double> categoryTotals) {
        this.data = categoryTotals;
        this.totalAmount = 0.0;
        if (categoryTotals != null) {
            for (Double v : categoryTotals.values()) {
                if (v != null && v > 0) totalAmount += v;
            }
        }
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

        if (data == null || totalAmount <= 0) {
            g2.setColor(UITheme.COLOR_TEXT_MUTED);
            g2.setFont(UITheme.FONT_REGULAR);
            String empty = "No expense data recorded yet.";
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(empty, (width - fm.stringWidth(empty)) / 2, height / 2);
            g2.dispose();
            return;
        }

        int diameter = Math.min(width / 2 - 20, height - 40);
        if (diameter < 100) diameter = 100;
        int chartX = 20;
        int chartY = (height - diameter) / 2;

        double startAngle = 90.0;
        for (Map.Entry<Category, Double> e : data.entrySet()) {
            double val = e.getValue() != null ? e.getValue() : 0.0;
            if (val <= 0) continue;
            double arc = (val / totalAmount) * 360.0;
            g2.setColor(e.getKey().getColor());
            g2.fill(new Arc2D.Double(chartX, chartY, diameter, diameter, startAngle, arc, Arc2D.PIE));
            startAngle += arc;
        }

        // Inner circle cutout for donut effect
        int inner = (int) (diameter * 0.55);
        int inX = chartX + (diameter - inner) / 2;
        int inY = chartY + (diameter - inner) / 2;
        g2.setColor(getBackground());
        g2.fillOval(inX, inY, inner, inner);

        // Center total
        g2.setColor(UITheme.COLOR_TEXT_MUTED);
        g2.setFont(UITheme.FONT_SMALL);
        String label = "Total";
        FontMetrics fmLabel = g2.getFontMetrics();
        g2.drawString(label, inX + (inner - fmLabel.stringWidth(label)) / 2, inY + (inner / 2) - 6);

        g2.setColor(UITheme.COLOR_TEXT_PRIMARY);
        g2.setFont(UITheme.FONT_BOLD);
        String totalStr = UITheme.formatCurrency(totalAmount);
        FontMetrics fmTotal = g2.getFontMetrics();
        g2.drawString(totalStr, inX + (inner - fmTotal.stringWidth(totalStr)) / 2, inY + (inner / 2) + 12);

        // Right side legend
        int legX = chartX + diameter + 30;
        int legY = 28;
        int rowH = 24;

        g2.setFont(UITheme.FONT_REGULAR);
        for (Map.Entry<Category, Double> e : data.entrySet()) {
            double val = e.getValue() != null ? e.getValue() : 0.0;
            if (val <= 0) continue;
            double pct = (val / totalAmount) * 100.0;
            Category cat = e.getKey();

            g2.setColor(cat.getColor());
            g2.fillRoundRect(legX, legY - 10, 11, 11, 3, 3);

            g2.setColor(UITheme.COLOR_TEXT_PRIMARY);
            String name = String.format("%s (%.1f%%)", cat.getDisplayName(), pct);
            g2.drawString(name, legX + 18, legY);

            g2.setColor(UITheme.COLOR_TEXT_MUTED);
            String amt = UITheme.formatCurrency(val);
            g2.drawString(amt, legX + 175, legY);

            legY += rowH;
            if (legY > height - 12) break;
        }

        g2.dispose();
    }
}
