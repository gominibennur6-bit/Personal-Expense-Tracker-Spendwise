package personalexpensetracker;

/**
 * Model class representing a registered user account.
 * Database-free: persisted directly in data/users.csv.
 */
public class User {
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String securityQuestion;
    private String securityAnswer;

    public User() {
    }

    public User(String username, String password, String fullName, String email, 
                String securityQuestion, String securityAnswer) {
        this.username = username != null ? username.trim() : "";
        this.password = password != null ? password : "";
        this.fullName = fullName != null ? fullName.trim() : "";
        this.email = email != null ? email.trim() : "";
        this.securityQuestion = securityQuestion != null ? securityQuestion.trim() : "";
        this.securityAnswer = securityAnswer != null ? securityAnswer.trim() : "";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSecurityQuestion() {
        return securityQuestion;
    }

    public void setSecurityQuestion(String securityQuestion) {
        this.securityQuestion = securityQuestion;
    }

    public String getSecurityAnswer() {
        return securityAnswer;
    }

    public void setSecurityAnswer(String securityAnswer) {
        this.securityAnswer = securityAnswer;
    }
}
