package personalexpensetracker;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * ============================================================================
 * UITheme - Central Design System, Vibrant Colors & Custom Vector Icons
 * ============================================================================
 * Features:
 *   - SpendWise Modern Indigo & Coral Color Palette
 *   - Custom Vector Icons (Person, Lock, Wallet, Email, Eye) - NO missing tofu glyphs []!
 *   - Modern Pill-Shaped Rounded Input Fields and Buttons
 *   - Reusable Gradient Panels and Mini Bar Chart Widgets
 * ============================================================================
 */
public final class UITheme {

    // =========================================================================
    // 1. SPENDWISE MODERN PALETTE (Matched to Reference Image)
    // =========================================================================
    // Primary Indigo Gradient (Branding, Sidebar & Hero Banner)
    public static final Color COLOR_INDIGO_START = new Color(79, 70, 229);    // #4F46E5 (Vibrant Indigo)
    public static final Color COLOR_INDIGO_END = new Color(55, 48, 163);      // #3730A3 (Deep Indigo)
    public static final Color COLOR_INDIGO_LIGHT = new Color(238, 242, 255);  // #EEF2FF (Indigo 50)

    // Primary Action Button: Warm Coral / Orange
    public static final Color COLOR_CORAL = new Color(255, 107, 74);          // #FF6B4A (Vibrant Coral)
    public static final Color COLOR_CORAL_HOVER = new Color(234, 88, 12);     // #EA580C (Darker Orange)

    // Teal & Amber Accents
    public static final Color COLOR_TEAL = new Color(20, 184, 166);           // #14B8A6
    public static final Color COLOR_AMBER = new Color(245, 158, 11);          // #F59E0B
    public static final Color COLOR_SUCCESS = new Color(16, 185, 129);        // #10B981 (Emerald)
    public static final Color COLOR_DANGER = new Color(239, 68, 68);          // #EF4444 (Rose)

    // Backgrounds & Surfaces
    public static final Color COLOR_BG = new Color(248, 250, 252);           // #F8FAFC
    public static final Color COLOR_CARD_BG = Color.WHITE;
    public static final Color COLOR_BORDER = new Color(226, 232, 240);        // #E2E8F0
    public static final Color COLOR_PILL_BORDER = new Color(203, 213, 225);   // #CBD5E1
    public static final Color COLOR_TEXT_PRIMARY = new Color(15, 23, 42);     // #0F172A
    public static final Color COLOR_TEXT_MUTED = new Color(100, 116, 139);    // #64748B

    // Sidebar
    public static final Color COLOR_SIDEBAR = new Color(30, 27, 75);          // Deep Indigo Slate (#1E1B4B)
    public static final Color COLOR_SIDEBAR_HOVER = new Color(49, 46, 129);   // #312E81
    public static final Color COLOR_SIDEBAR_ACTIVE = COLOR_INDIGO_START;

    // Legacy Aliases for backwards compatibility
    public static final Color COLOR_ACCENT = COLOR_INDIGO_START;
    public static final Color COLOR_ACCENT_HOVER = COLOR_INDIGO_END;
    public static final Color COLOR_NAVY_START = COLOR_INDIGO_START;
    public static final Color COLOR_NAVY_END = COLOR_INDIGO_END;
    public static final Color COLOR_EMERALD_START = new Color(6, 95, 70);
    public static final Color COLOR_EMERALD_END = new Color(16, 185, 129);
    public static final Color COLOR_PURPLE_START = new Color(88, 28, 135);
    public static final Color COLOR_PURPLE_END = new Color(139, 92, 246);
    public static final Color COLOR_PURPLE = new Color(139, 92, 246);
    public static final Color COLOR_PURPLE_HOVER = new Color(109, 40, 217);
    public static final Color COLOR_WARNING = COLOR_AMBER;
    public static final Color COLOR_DANGER_HOVER = new Color(220, 38, 38);

    // =========================================================================
    // 2. MODERN TYPOGRAPHY
    // =========================================================================
    public static final Font FONT_HERO = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_SUBHEADER = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_STAT_AMOUNT = new Font("Segoe UI", Font.BOLD, 22);

    private static final DecimalFormat CURRENCY_FORMAT;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.forLanguageTag("en-IN"));
        symbols.setGroupingSeparator(',');
        symbols.setDecimalSeparator('.');
        CURRENCY_FORMAT = new DecimalFormat("#,##,##0.00", symbols);
    }

    private UITheme() {}

    public static synchronized String formatCurrency(double amount) {
        return "₹ " + CURRENCY_FORMAT.format(amount);
    }

    // =========================================================================
    // 3. FLAWLESS VECTOR ICONS (Zero Missing-Glyph Tofu Boxes)
    // =========================================================================

    /**
     * Vector Person / User Avatar Icon.
     */
    public static Icon createPersonIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.8f));

                // Head circle
                int headRadius = size / 4;
                int headCenterX = x + size / 2;
                int headCenterY = y + size / 3;
                g2.drawOval(headCenterX - headRadius, headCenterY - headRadius, headRadius * 2, headRadius * 2);

                // Shoulders arc
                int shoulderW = (int) (size * 0.7);
                int shoulderH = (int) (size * 0.45);
                int shoulderX = x + (size - shoulderW) / 2;
                int shoulderY = y + (int) (size * 0.55);
                g2.drawArc(shoulderX, shoulderY, shoulderW, shoulderH, 0, 180);

                g2.dispose();
            }

            @Override
            public int getIconWidth() { return size; }
            @Override
            public int getIconHeight() { return size; }
        };
    }

    /**
     * Vector Padlock Icon.
     */
    public static Icon createLockIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.8f));

                // Shackle
                int shackleW = (int) (size * 0.44);
                int shackleH = (int) (size * 0.4);
                int shackleX = x + (size - shackleW) / 2;
                int shackleY = y + 2;
                g2.drawRoundRect(shackleX, shackleY, shackleW, shackleH + 4, 6, 6);

                // Lock Body
                int bodyW = (int) (size * 0.65);
                int bodyH = (int) (size * 0.48);
                int bodyX = x + (size - bodyW) / 2;
                int bodyY = y + (int) (size * 0.45);
                g2.fillRoundRect(bodyX, bodyY, bodyW, bodyH, 4, 4);

                // Keyhole dot
                g2.setColor(Color.WHITE);
                g2.fillOval(x + size / 2 - 2, bodyY + bodyH / 3, 4, 4);

                g2.dispose();
            }

            @Override
            public int getIconWidth() { return size; }
            @Override
            public int getIconHeight() { return size; }
        };
    }

    /**
     * Vector Wallet Icon.
     */
    public static Icon createWalletIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.8f));

                // Wallet body
                int w = (int) (size * 0.85);
                int h = (int) (size * 0.65);
                int px = x + (size - w) / 2;
                int py = y + (size - h) / 2;
                g2.drawRoundRect(px, py, w, h, 6, 6);

                // Card slot line
                g2.drawLine(px, py + h / 3, px + w, py + h / 3);

                // Snap button clasp
                int claspW = (int) (w * 0.35);
                int claspH = (int) (h * 0.4);
                g2.fillRoundRect(px + w - claspW, py + (h - claspH) / 2, claspW, claspH, 4, 4);

                g2.setColor(Color.WHITE);
                g2.fillOval(px + w - claspW + 3, py + h / 2 - 2, 4, 4);

                g2.dispose();
            }

            @Override
            public int getIconWidth() { return size; }
            @Override
            public int getIconHeight() { return size; }
        };
    }

    /**
     * Vector Email / Envelope Icon.
     */
    public static Icon createEmailIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.8f));

                int w = (int) (size * 0.85);
                int h = (int) (size * 0.6);
                int px = x + (size - w) / 2;
                int py = y + (size - h) / 2;

                g2.drawRoundRect(px, py, w, h, 4, 4);
                // Envelope flap
                g2.drawLine(px, py, px + w / 2, py + h / 2);
                g2.drawLine(px + w, py, px + w / 2, py + h / 2);

                g2.dispose();
            }

            @Override
            public int getIconWidth() { return size; }
            @Override
            public int getIconHeight() { return size; }
        };
    }

    /**
     * Vector Eye Icon for Show/Hide Password.
     */
    public static Icon createEyeIcon(int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.8f));

                int w = (int) (size * 0.85);
                int h = (int) (size * 0.55);
                int px = x + (size - w) / 2;
                int py = y + (size - h) / 2;

                g2.drawArc(px, py, w, h, 0, 180);
                g2.drawArc(px, py, w, h, 180, 180);
                g2.fillOval(x + size / 2 - 3, y + size / 2 - 3, 6, 6);

                g2.dispose();
            }

            @Override
            public int getIconWidth() { return size; }
            @Override
            public int getIconHeight() { return size; }
        };
    }

    // =========================================================================
    // 4. PILL INPUTS & MODERN WIDGET FACTORIES
    // =========================================================================

    /**
     * Creates a modern pill-shaped rounded text field with an embedded vector icon.
     */
    public static JPanel createPillFieldPanel(JComponent inputComponent, Icon leadingIcon, JComponent trailingAction) {
        JPanel wrapper = new JPanel(new BorderLayout(8, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
                g2.setColor(COLOR_PILL_BORDER);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
                g2.dispose();
            }
        };
        wrapper.setOpaque(false);
        wrapper.setBorder(new EmptyBorder(4, 14, 4, 14));
        wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        wrapper.setPreferredSize(new Dimension(320, 44));

        if (leadingIcon != null) {
            JLabel iconLabel = new JLabel(leadingIcon);
            wrapper.add(iconLabel, BorderLayout.WEST);
        }

        inputComponent.setOpaque(false);
        inputComponent.setBorder(BorderFactory.createEmptyBorder(0, 4, 0, 4));
        inputComponent.setFont(FONT_REGULAR);
        wrapper.add(inputComponent, BorderLayout.CENTER);

        if (trailingAction != null) {
            wrapper.add(trailingAction, BorderLayout.EAST);
        }

        return wrapper;
    }

    /**
     * Creates a Pill-Shaped Solid Button (e.g. Warm Coral "Login").
     */
    public static JButton createPillButton(String text, Color baseColor, Color hoverColor, Color textColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) {
                    g2.setColor(hoverColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(hoverColor);
                } else {
                    g2.setColor(baseColor);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BOLD);
        btn.setForeground(textColor);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 24, 10, 24));
        return btn;
    }

    /**
     * Creates a Pill-Shaped Outlined Button (e.g. "Create account").
     */
    public static JButton createOutlinePillButton(String text, Color strokeColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover()) {
                    g2.setColor(new Color(strokeColor.getRed(), strokeColor.getGreen(), strokeColor.getBlue(), 15));
                    g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
                }
                g2.setColor(strokeColor);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 24, 24);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BOLD);
        btn.setForeground(strokeColor);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 24, 10, 24));
        return btn;
    }

    /**
     * Creates a custom JPanel that paints a vibrant smooth 2-color gradient.
     */
    public static JPanel createGradientPanel(Color startColor, Color endColor) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, startColor, getWidth(), getHeight(), endColor);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
    }

    public static JPanel createCardPanel() {
        JPanel card = new JPanel();
        card.setBackground(COLOR_CARD_BG);
        card.setBorder(new CompoundBorder(
                new LineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(16, 20, 16, 20)
        ));
        return card;
    }

    public static JButton createPrimaryButton(String text) {
        return createCustomButton(text, COLOR_INDIGO_START, COLOR_INDIGO_END, Color.WHITE);
    }

    public static JButton createSuccessButton(String text) {
        return createCustomButton(text, COLOR_SUCCESS, new Color(5, 150, 105), Color.WHITE);
    }

    public static JButton createPurpleButton(String text) {
        return createCustomButton(text, COLOR_PURPLE, COLOR_PURPLE_HOVER, Color.WHITE);
    }

    public static JButton createDangerButton(String text) {
        return createCustomButton(text, COLOR_DANGER, COLOR_DANGER_HOVER, Color.WHITE);
    }

    public static JButton createSecondaryButton(String text) {
        return createOutlinePillButton(text, COLOR_TEXT_PRIMARY);
    }

    public static JButton createCustomButton(String text, Color baseColor, Color hoverColor, Color textColor) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BOLD);
        btn.setBackground(baseColor);
        btn.setForeground(textColor);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(hoverColor);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(baseColor);
            }
        });
        return btn;
    }

    public static JTextField createTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(FONT_REGULAR);
        field.setBorder(new CompoundBorder(
                new LineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));
        return field;
    }

    public static JPasswordField createPasswordField(int columns) {
        JPasswordField field = new JPasswordField(columns);
        field.setFont(FONT_REGULAR);
        field.setBorder(new CompoundBorder(
                new LineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));
        return field;
    }

    public static void styleTable(JTable table) {
        table.setFont(FONT_REGULAR);
        table.setRowHeight(32);
        table.setGridColor(new Color(241, 245, 249));
        table.setShowGrid(true);
        table.setSelectionBackground(new Color(224, 231, 255)); // Soft indigo highlight
        table.setSelectionForeground(COLOR_TEXT_PRIMARY);

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_BOLD);
        header.setBackground(new Color(248, 250, 252));
        header.setForeground(COLOR_TEXT_PRIMARY);
        header.setPreferredSize(new Dimension(0, 36));
        header.setBorder(new LineBorder(COLOR_BORDER, 1));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, centerRenderer);
    }
}
