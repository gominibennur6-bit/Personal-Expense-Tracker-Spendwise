package personalexpensetracker;

/**
 * Payment method enumeration reflecting real-life financial transactions.
 */
public enum PaymentMethod {
    UPI("UPI / GPay / PhonePe"),
    CASH("Cash"),
    DEBIT_CARD("Debit Card"),
    CREDIT_CARD("Credit Card"),
    NET_BANKING("Net Banking");

    private final String displayName;

    PaymentMethod(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }

    public static PaymentMethod fromString(String text) {
        if (text == null || text.trim().isEmpty()) return CASH;
        for (PaymentMethod pm : values()) {
            if (pm.name().equalsIgnoreCase(text.trim()) || 
                pm.displayName.equalsIgnoreCase(text.trim())) {
                return pm;
            }
        }
        return CASH;
    }
}
