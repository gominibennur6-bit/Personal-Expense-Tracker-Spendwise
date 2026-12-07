package personalexpensetracker;

import javax.swing.*;

/**
 * NetBeans GUI Builder JFrame Form for User Registration.
 * Opens cleanly in NetBeans [ Design ] mode with scrolling support.
 */
public class RegistrationPanel extends javax.swing.JFrame {

    private final UserManager userManager;
    private final ExpenseManager expenseManager;

    public RegistrationPanel() {
        this(new UserManager(), new ExpenseManager());
    }

    public RegistrationPanel(UserManager userManager, ExpenseManager expenseManager) {
        this.userManager = userManager != null ? userManager : new UserManager();
        this.expenseManager = expenseManager != null ? expenseManager : new ExpenseManager();
        initComponents();
        setIconImages(AppIcon.getAppIcons());
        btnRegister.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnBackToLogin.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        setSize(520, 620);
        setMinimumSize(new java.awt.Dimension(480, 520));
        setResizable(true);
        setLocationRelativeTo(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblHeaderTitle = new javax.swing.JLabel();
        lblHeaderSub = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        formPanel = new javax.swing.JPanel();
        lblError = new javax.swing.JLabel();
        lblFullName = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblQuestion = new javax.swing.JLabel();
        cmbQuestion = new javax.swing.JComboBox<>();
        lblAnswer = new javax.swing.JLabel();
        txtAnswer = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblConfirmPassword = new javax.swing.JLabel();
        txtConfirmPassword = new javax.swing.JPasswordField();
        btnRegister = new javax.swing.JButton();
        btnBackToLogin = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Create Account - SpendWise");

        headerPanel.setBackground(new java.awt.Color(55, 48, 163));
        headerPanel.setPreferredSize(new java.awt.Dimension(520, 95));

        lblHeaderTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblHeaderTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblHeaderTitle.setText("Create New Account");

        lblHeaderSub.setForeground(new java.awt.Color(199, 210, 254));
        lblHeaderSub.setText("Track your personal expenses, income, and monthly budget");

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHeaderTitle)
                    .addComponent(lblHeaderSub))
                .addContainerGap(137, Short.MAX_VALUE))
        );
        headerPanelLayout.setVerticalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblHeaderTitle)
                .addGap(4, 4, 4)
                .addComponent(lblHeaderSub)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        formPanel.setBackground(new java.awt.Color(255, 255, 255));

        lblError.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblError.setForeground(new java.awt.Color(239, 68, 68));
        lblError.setText(" ");

        lblFullName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFullName.setText("Full Name *");

        lblUsername.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblUsername.setText("Username *");

        lblEmail.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblEmail.setText("Email Address *");

        lblQuestion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblQuestion.setText("Security Question *");

        cmbQuestion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "What was the name of your first school?", "What is your mother's maiden name?", "What is your favorite food?", "What city were you born in?", "What is your primary vehicle number?" }));

        lblAnswer.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblAnswer.setText("Security Answer *");

        lblPassword.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPassword.setText("Password *");

        lblConfirmPassword.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblConfirmPassword.setText("Confirm Password *");

        btnRegister.setBackground(new java.awt.Color(255, 107, 74));
        btnRegister.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnRegister.setForeground(new java.awt.Color(255, 255, 255));
        btnRegister.setText("Create Account");
        btnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterActionPerformed(evt);
            }
        });

        btnBackToLogin.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBackToLogin.setForeground(new java.awt.Color(79, 70, 229));
        btnBackToLogin.setText("<- Back to Login");
        btnBackToLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackToLoginActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout formPanelLayout = new javax.swing.GroupLayout(formPanel);
        formPanel.setLayout(formPanelLayout);
        formPanelLayout.setHorizontalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblError, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtFullName)
                    .addComponent(txtUsername)
                    .addComponent(txtEmail)
                    .addComponent(cmbQuestion, 0, 440, Short.MAX_VALUE)
                    .addComponent(txtAnswer)
                    .addComponent(txtPassword)
                    .addComponent(txtConfirmPassword)
                    .addComponent(btnRegister, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBackToLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(formPanelLayout.createSequentialGroup()
                        .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFullName)
                            .addComponent(lblUsername)
                            .addComponent(lblEmail)
                            .addComponent(lblQuestion)
                            .addComponent(lblAnswer)
                            .addComponent(lblPassword)
                            .addComponent(lblConfirmPassword))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(32, 32, 32))
        );
        formPanelLayout.setVerticalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblError)
                .addGap(6, 6, 6)
                .addComponent(lblFullName)
                .addGap(4, 4, 4)
                .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblUsername)
                .addGap(4, 4, 4)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblEmail)
                .addGap(4, 4, 4)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblQuestion)
                .addGap(4, 4, 4)
                .addComponent(cmbQuestion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblAnswer)
                .addGap(4, 4, 4)
                .addComponent(txtAnswer, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblPassword)
                .addGap(4, 4, 4)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblConfirmPassword)
                .addGap(4, 4, 4)
                .addComponent(txtConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(btnRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnBackToLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        scrollPane.setViewportView(formPanel);

        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        String fullName = txtFullName.getText().trim();
        String username = txtUsername.getText().trim();
        String email = txtEmail.getText().trim();
        String question = (String) cmbQuestion.getSelectedItem();
        String answer = txtAnswer.getText().trim();
        String password = new String(txtPassword.getPassword());
        String confirm = new String(txtConfirmPassword.getPassword());

        if (fullName.isEmpty() || username.isEmpty() || email.isEmpty() || answer.isEmpty() || password.isEmpty()) {
            lblError.setText("Please fill in all mandatory fields.");
            return;
        }
        if (username.length() < 3) {
            lblError.setText("Username must be at least 3 characters.");
            return;
        }
        if (password.length() < 4) {
            lblError.setText("Password must be at least 4 characters.");
            return;
        }
        if (!password.equals(confirm)) {
            lblError.setText("Passwords do not match.");
            return;
        }

        boolean ok = userManager.register(username, password, fullName, email, question, answer);
        if (ok) {
            JOptionPane.showMessageDialog(this,
                    "Account created successfully!\nPlease login with your credentials.",
                    "Registration Complete", JOptionPane.INFORMATION_MESSAGE);
            returnToLogin();
        } else {
            lblError.setText("Username already exists. Please choose another.");
        }
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnBackToLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackToLoginActionPerformed
        returnToLogin();
    }//GEN-LAST:event_btnBackToLoginActionPerformed

    private void returnToLogin() {
        dispose();
        SwingUtilities.invokeLater(() -> new Loginpage(userManager, expenseManager).setVisible(true));
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        java.awt.EventQueue.invokeLater(() -> new RegistrationPanel().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBackToLogin;
    private javax.swing.JButton btnRegister;
    private javax.swing.JComboBox<String> cmbQuestion;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblAnswer;
    private javax.swing.JLabel lblConfirmPassword;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblHeaderSub;
    private javax.swing.JLabel lblHeaderTitle;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblQuestion;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTextField txtAnswer;
    private javax.swing.JPasswordField txtConfirmPassword;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
