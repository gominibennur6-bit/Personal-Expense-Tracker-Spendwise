package personalexpensetracker;

import java.awt.Color;

/**
 * Standard expense categories with display labels and UI colors for charts.
 */
public enum Category {
    FOOD("Food & Dining", new Color(249, 115, 22)),            // Orange
    TRAVEL("Travel & Transport", new Color(14, 165, 233)),      // Sky Blue
    SHOPPING("Shopping & Apparel", new Color(139, 92, 246)),    // Purple
    EDUCATION("Education & Books", new Color(16, 185, 129)),    // Emerald Green
    BILLS("Bills & Utilities", new Color(245, 158, 11)),        // Amber
    HEALTHCARE("Healthcare & Medical", new Color(244, 63, 94)), // Crimson/Rose
    ENTERTAINMENT("Entertainment", new Color(236, 72, 153)),    // Pink
    GROCERIES("Groceries", new Color(34, 197, 94)),             // Bright Green
    OTHERS("Others & Misc", new Color(100, 116, 139));          // Slate Gray

    private final String displayName;
    private final Color color;

    Category(String displayName, Color color) {
        this.displayName = displayName;
        this.color = color;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public String toString() {
        return displayName;
    }

    public static Category fromString(String text) {
        if (text == null || text.trim().isEmpty()) return OTHERS;
        for (Category c : values()) {
            if (c.name().equalsIgnoreCase(text.trim()) || 
                c.displayName.equalsIgnoreCase(text.trim())) {
                return c;
            }
        }
        return OTHERS;
    }
}
