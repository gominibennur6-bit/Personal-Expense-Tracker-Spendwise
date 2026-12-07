package personalexpensetracker;

/**
 * Model class representing a user's Savings Goal.
 * Persisted in CSV format via SavingsGoalManager (data/goals.csv).
 */
public class SavingsGoal {

    private String id;
    private String username;
    private String goalName;
    private double targetAmount;
    private double savedAmount;

    public SavingsGoal() {
    }

    public SavingsGoal(String id, String username, String goalName, double targetAmount, double savedAmount) {
        this.id = id;
        this.username = username != null ? username.trim() : "default";
        this.goalName = goalName != null ? goalName.trim() : "";
        this.targetAmount = Math.max(1.0, targetAmount);
        this.savedAmount = Math.max(0.0, savedAmount);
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

    public String getGoalName() {
        return goalName;
    }

    public void setGoalName(String goalName) {
        this.goalName = goalName;
    }

    public double getTargetAmount() {
        return targetAmount;
    }

    public void setTargetAmount(double targetAmount) {
        this.targetAmount = Math.max(1.0, targetAmount);
    }

    public double getSavedAmount() {
        return savedAmount;
    }

    public void setSavedAmount(double savedAmount) {
        this.savedAmount = Math.max(0.0, savedAmount);
    }

    public int getProgressPercent() {
        if (targetAmount <= 0) return 0;
        return (int) Math.min(100, Math.round((savedAmount / targetAmount) * 100.0));
    }
}
