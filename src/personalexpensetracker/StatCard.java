package personalexpensetracker;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * ============================================================================
 * MODERN KPI STAT CARD (Matched to SpendWise Reference Design)
 * ============================================================================
 * Features:
 *   - Clean rounded white card with subtle borders
 *   - Top row: Title and colorful pill badge (e.g. "+15%", "-12%")
 *   - Middle row: Large bold amount in Indian Rupees (₹)
 *   - Bottom row: Cute mini multi-color bar chart widget
 * ============================================================================
 */
public class StatCard extends JPanel {

    private final JLabel titleLabel;
    private final JLabel amountLabel;
    private final JLabel badgeLabel;
    private final JPanel miniBarChart;
    private final Color accentColor;

    public StatCard(String title, String initialAmount, String subtitle, Color accentColor) {
        this.accentColor = accentColor;
        setLayout(new BorderLayout(0, 8));
        setBackground(Color.WHITE);
        setBorder(new CompoundBorder(
                new LineBorder(UITheme.COLOR_BORDER, 1, true),
                new EmptyBorder(14, 16, 14, 16)
        ));

        // Top Row: Title + Pill Badge
        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);

        titleLabel = new JLabel(title);
        titleLabel.setFont(UITheme.FONT_BOLD);
        titleLabel.setForeground(UITheme.COLOR_TEXT_MUTED);
        topRow.add(titleLabel, BorderLayout.WEST);

        badgeLabel = new JLabel(" " + (subtitle != null ? subtitle : "+10%") + " ") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        badgeLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        badgeLabel.setForeground(accentColor);
        topRow.add(badgeLabel, BorderLayout.EAST);
        add(topRow, BorderLayout.NORTH);

        // Middle Row: Large Amount
        amountLabel = new JLabel(initialAmount);
        amountLabel.setFont(UITheme.FONT_STAT_AMOUNT);
        amountLabel.setForeground(UITheme.COLOR_TEXT_PRIMARY);

        // Bottom Row: Mini Bar Chart Widget
        miniBarChart = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int[] barH = { 14, 26, 18, 32, 22, 28 };
                Color[] colors = {
                        new Color(199, 210, 254),
                        UITheme.COLOR_INDIGO_START,
                        new Color(224, 231, 255),
                        UITheme.COLOR_CORAL,
                        UITheme.COLOR_TEAL,
                        accentColor
                };

                int barW = 10;
                int gap = 6;
                int startX = 2;
                int baseH = getHeight() - 2;

                for (int i = 0; i < barH.length; i++) {
                    g2.setColor(colors[i % colors.length]);
                    int h = barH[i];
                    g2.fillRoundRect(startX + i * (barW + gap), baseH - h, barW, h, 4, 4);
                }
                g2.dispose();
            }
        };
        miniBarChart.setOpaque(false);
        miniBarChart.setPreferredSize(new Dimension(110, 36));

        JPanel middlePanel = new JPanel(new BorderLayout());
        middlePanel.setOpaque(false);
        middlePanel.add(amountLabel, BorderLayout.WEST);
        middlePanel.add(miniBarChart, BorderLayout.EAST);

        add(middlePanel, BorderLayout.CENTER);
    }

    public void updateData(String formattedAmount, String subtitle) {
        amountLabel.setText(formattedAmount);
        if (subtitle != null) {
            badgeLabel.setText(" " + subtitle + " ");
        }
    }

    public void setAmountColor(Color color) {
        amountLabel.setForeground(color);
    }
}
