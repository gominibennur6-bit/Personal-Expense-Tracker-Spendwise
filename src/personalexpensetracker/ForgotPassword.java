package personalexpensetracker;

import javax.swing.*;

/**
 * NetBeans GUI Builder JFrame Form for Password Recovery.
 * Opens cleanly in NetBeans [ Design ] mode.
 */
public class ForgotPassword extends javax.swing.JFrame {

    private final UserManager userManager;
    private final ExpenseManager expenseManager;
    private User verifiedUser;

    public ForgotPassword() {
        this(new UserManager(), new ExpenseManager());
    }

    public ForgotPassword(UserManager userManager, ExpenseManager expenseManager) {
        this.userManager = userManager != null ? userManager : new UserManager();
        this.expenseManager = expenseManager != null ? expenseManager : new ExpenseManager();
        initComponents();
        setIconImages(AppIcon.getAppIcons());
        btnFindAccount.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnResetPassword.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnBackToLogin.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        setSize(520, 580);
        setMinimumSize(new java.awt.Dimension(480, 500));
        setResizable(true);
        setLocationRelativeTo(null);
        txtAnswer.setEnabled(false);
        txtNewPassword.setEnabled(false);
        txtConfirmPassword.setEnabled(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        formPanel = new javax.swing.JPanel();
        lblError = new javax.swing.JLabel();
        lblStep1 = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        btnFindAccount = new javax.swing.JButton();
        questionBanner = new javax.swing.JPanel();
        lblQuestionText = new javax.swing.JLabel();
        lblStep2 = new javax.swing.JLabel();
        txtAnswer = new javax.swing.JTextField();
        lblStep3 = new javax.swing.JLabel();
        txtNewPassword = new javax.swing.JPasswordField();
        lblConfirm = new javax.swing.JLabel();
        txtConfirmPassword = new javax.swing.JPasswordField();
        btnResetPassword = new javax.swing.JButton();
        btnBackToLogin = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Reset Password - SpendWise");

        headerPanel.setBackground(new java.awt.Color(55, 48, 163));
        headerPanel.setPreferredSize(new java.awt.Dimension(520, 95));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Password Recovery");

        lblSub.setForeground(new java.awt.Color(199, 210, 254));
        lblSub.setText("Verify your security question to set a new password");

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(lblSub))
                .addContainerGap(215, Short.MAX_VALUE))
        );
        headerPanelLayout.setVerticalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitle)
                .addGap(4, 4, 4)
                .addComponent(lblSub)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        formPanel.setBackground(new java.awt.Color(255, 255, 255));

        lblError.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblError.setForeground(new java.awt.Color(239, 68, 68));
        lblError.setText(" ");

        lblStep1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblStep1.setText("Step 1: Enter Username *");

        btnFindAccount.setBackground(new java.awt.Color(79, 70, 229));
        btnFindAccount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnFindAccount.setForeground(new java.awt.Color(255, 255, 255));
        btnFindAccount.setText("Find User");
        btnFindAccount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFindAccountActionPerformed(evt);
            }
        });

        questionBanner.setBackground(new java.awt.Color(254, 243, 199));
        questionBanner.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(245, 158, 11), 1, true));

        lblQuestionText.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblQuestionText.setForeground(new java.awt.Color(146, 64, 14));
        lblQuestionText.setText("Question: Enter username and click Find User");

        javax.swing.GroupLayout questionBannerLayout = new javax.swing.GroupLayout(questionBanner);
        questionBanner.setLayout(questionBannerLayout);
        questionBannerLayout.setHorizontalGroup(
            questionBannerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(questionBannerLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblQuestionText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );
        questionBannerLayout.setVerticalGroup(
            questionBannerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(questionBannerLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblQuestionText)
                .addGap(10, 10, 10))
        );

        lblStep2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblStep2.setText("Step 2: Security Answer *");

        lblStep3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblStep3.setText("Step 3: New Password *");

        lblConfirm.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblConfirm.setText("Confirm New Password *");

        btnResetPassword.setBackground(new java.awt.Color(255, 107, 74));
        btnResetPassword.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnResetPassword.setForeground(new java.awt.Color(255, 255, 255));
        btnResetPassword.setText("Reset Password");
        btnResetPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetPasswordActionPerformed(evt);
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
                    .addComponent(questionBanner, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtAnswer)
                    .addComponent(txtNewPassword)
                    .addComponent(txtConfirmPassword)
                    .addComponent(btnResetPassword, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBackToLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(formPanelLayout.createSequentialGroup()
                        .addComponent(txtUsername, javax.swing.GroupLayout.DEFAULT_SIZE, 318, Short.MAX_VALUE)
                        .addGap(8, 8, 8)
                        .addComponent(btnFindAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(formPanelLayout.createSequentialGroup()
                        .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblStep1)
                            .addComponent(lblStep2)
                            .addComponent(lblStep3)
                            .addComponent(lblConfirm))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(32, 32, 32))
        );
        formPanelLayout.setVerticalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblError)
                .addGap(8, 8, 8)
                .addComponent(lblStep1)
                .addGap(4, 4, 4)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFindAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(questionBanner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblStep2)
                .addGap(4, 4, 4)
                .addComponent(txtAnswer, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblStep3)
                .addGap(4, 4, 4)
                .addComponent(txtNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblConfirm)
                .addGap(4, 4, 4)
                .addComponent(txtConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnResetPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnBackToLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        scrollPane.setViewportView(formPanel);

        getContentPane().add(scrollPane, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnFindAccountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFindAccountActionPerformed
        String username = txtUsername.getText().trim();
        if (username.isEmpty()) {
            lblError.setText("Please enter your username first.");
            return;
        }
        User user = userManager.findByUsername(username);
        if (user != null) {
            this.verifiedUser = user;
            lblError.setText(" ");
            String q = (user.getSecurityQuestion() != null && !user.getSecurityQuestion().isEmpty())
                    ? user.getSecurityQuestion() : "What was your first school?";
            lblQuestionText.setText("Question: " + q);
            txtAnswer.setEnabled(true);
            txtNewPassword.setEnabled(true);
            txtConfirmPassword.setEnabled(true);
            txtAnswer.requestFocusInWindow();
        } else {
            this.verifiedUser = null;
            lblError.setText("No account found with username '" + username + "'.");
            lblQuestionText.setText("Question: User not found.");
            txtAnswer.setEnabled(false);
            txtNewPassword.setEnabled(false);
            txtConfirmPassword.setEnabled(false);
        }
    }//GEN-LAST:event_btnFindAccountActionPerformed

    private void btnResetPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetPasswordActionPerformed
        if (verifiedUser == null) {
            lblError.setText("Please find your username first.");
            return;
        }
        String answer = txtAnswer.getText().trim();
        String newPass = new String(txtNewPassword.getPassword());
        String confPass = new String(txtConfirmPassword.getPassword());

        if (answer.isEmpty() || newPass.isEmpty() || confPass.isEmpty()) {
            lblError.setText("Please fill in security answer and new password.");
            return;
        }
        if (newPass.length() < 4) {
            lblError.setText("New password must be at least 4 characters.");
            return;
        }
        if (!newPass.equals(confPass)) {
            lblError.setText("Passwords do not match.");
            return;
        }

        String stored = verifiedUser.getSecurityAnswer();
        if (stored == null || stored.isEmpty() || stored.equalsIgnoreCase(answer)) {
            if (userManager.updatePassword(verifiedUser.getUsername(), newPass)) {
                JOptionPane.showMessageDialog(this,
                        "Password reset successfully! Please login.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                returnToLogin();
            } else {
                lblError.setText("Failed to update password.");
            }
        } else {
            lblError.setText("Incorrect security answer.");
        }
    }//GEN-LAST:event_btnResetPasswordActionPerformed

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

        java.awt.EventQueue.invokeLater(() -> new ForgotPassword().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBackToLogin;
    private javax.swing.JButton btnFindAccount;
    private javax.swing.JButton btnResetPassword;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblConfirm;
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblQuestionText;
    private javax.swing.JLabel lblStep1;
    private javax.swing.JLabel lblStep2;
    private javax.swing.JLabel lblStep3;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel questionBanner;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTextField txtAnswer;
    private javax.swing.JPasswordField txtConfirmPassword;
    private javax.swing.JPasswordField txtNewPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
