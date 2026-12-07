package personalexpensetracker;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Model class representing an Income transaction with Date, Month, Year, and Timings.
 */
public class Income {

    public static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("hh:mm a", java.util.Locale.ENGLISH);
    public static final DateTimeFormatter DATE_DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("dd MMM yyyy", java.util.Locale.ENGLISH);
    public static final DateTimeFormatter DATE_ISO_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd", java.util.Locale.ENGLISH);

    private String id;
    private String username;
    private double amount;
    private String source;
    private PaymentMethod paymentMethod;
    private LocalDate date;
    private LocalTime time;
    private String description;

    public Income() {
    }

    public Income(String id, String username, double amount, String source,
                  PaymentMethod paymentMethod, LocalDate date, LocalTime time, String description) {
        this.id = id;
        this.username = username != null ? username.trim() : "default";
        this.amount = amount;
        this.source = source != null ? source.trim() : "General";
        this.paymentMethod = paymentMethod != null ? paymentMethod : PaymentMethod.UPI;
        this.date = date != null ? date : LocalDate.now();
        this.time = time != null ? time : LocalTime.now();
        this.description = description != null ? description.trim() : "";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFormattedDate() {
        return date != null ? date.format(DATE_DISPLAY_FORMATTER) : "";
    }

    public String getFormattedTime() {
        return time != null ? time.format(TIME_FORMATTER) : "";
    }

    public String getFormattedDateTime() {
        return getFormattedDate() + " at " + getFormattedTime();
    }
}
