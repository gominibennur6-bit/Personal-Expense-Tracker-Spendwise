package personalexpensetracker;

import javax.swing.*;

/**
 * NetBeans GUI Builder JFrame Form for SpendWise Login Page.
 * Supports full [ Source ] and [ Design ] visual editing in NetBeans IDE.
 */
public class Loginpage extends javax.swing.JFrame {

    private final UserManager userManager;
    private final ExpenseManager expenseManager;

    public Loginpage() {
        this(new UserManager(), new ExpenseManager());
    }

    public Loginpage(UserManager userManager, ExpenseManager expenseManager) {
        this.userManager = userManager != null ? userManager : new UserManager();
        this.expenseManager = expenseManager != null ? expenseManager : new ExpenseManager();
        initComponents();
        setIconImages(AppIcon.getAppIcons());
        btnLogin.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnCreateAccount.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        setTitle("Personal Expense Tracker (SpendWise)");
        setResizable(true);
        setMinimumSize(new java.awt.Dimension(820, 500));
        setLocationRelativeTo(null);
        double spent = this.expenseManager.getCurrentMonthExpenses("Gomini");
        if (spent > 0) {
            lblMiniAmount.setText(UITheme.formatCurrency(spent));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        leftHeroPanel = new javax.swing.JPanel();
        lblBrandBadge = new javax.swing.JLabel();
        lblHeroLine1 = new javax.swing.JLabel();
        lblHeroLine2 = new javax.swing.JLabel();
        lblHeroTagline = new javax.swing.JLabel();
        miniStatsCard = new javax.swing.JPanel();
        lblMiniTitle = new javax.swing.JLabel();
        lblMiniTrend = new javax.swing.JLabel();
        lblMiniAmount = new javax.swing.JLabel();
        lblMiniNote = new javax.swing.JLabel();
        rightFormPanel = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        btnEnlarge = new javax.swing.JButton();
        lblSubWelcome = new javax.swing.JLabel();
        lblError = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        chkShowPassword = new javax.swing.JCheckBox();
        btnForgotPassword = new javax.swing.JButton();
        btnLogin = new javax.swing.JButton();
        btnCreateAccount = new javax.swing.JButton();
        lblDemoHint = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SpendWise - Personal Expense Tracker");
        getContentPane().setLayout(new java.awt.GridLayout(1, 2));

        leftHeroPanel.setBackground(new java.awt.Color(55, 48, 163));

        lblBrandBadge.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblBrandBadge.setForeground(new java.awt.Color(255, 255, 255));
        lblBrandBadge.setText("₹  SpendWise");

        lblHeroLine1.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblHeroLine1.setForeground(new java.awt.Color(255, 255, 255));
        lblHeroLine1.setText("Take control of");

        lblHeroLine2.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblHeroLine2.setForeground(new java.awt.Color(255, 255, 255));
        lblHeroLine2.setText("your money");

        lblHeroTagline.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblHeroTagline.setForeground(new java.awt.Color(199, 210, 254));
        lblHeroTagline.setText("Track every rupee. Smart AI insights & CSV storage.");

        miniStatsCard.setBackground(new java.awt.Color(255, 255, 255));
        miniStatsCard.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(199, 210, 254), 1, true));

        lblMiniTitle.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblMiniTitle.setForeground(new java.awt.Color(100, 116, 139));
        lblMiniTitle.setText("This month");

        lblMiniTrend.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblMiniTrend.setForeground(new java.awt.Color(21, 128, 61));
        lblMiniTrend.setText("Database-Free CSV");

        lblMiniAmount.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblMiniAmount.setForeground(new java.awt.Color(15, 23, 42));
        lblMiniAmount.setText("₹ 4,329.00");

        lblMiniNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblMiniNote.setForeground(new java.awt.Color(100, 116, 139));
        lblMiniNote.setText("Quick-Add NLP + Receipt Scan + AI Forecaster");

        javax.swing.GroupLayout miniStatsCardLayout = new javax.swing.GroupLayout(miniStatsCard);
        miniStatsCard.setLayout(miniStatsCardLayout);
        miniStatsCardLayout.setHorizontalGroup(
            miniStatsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(miniStatsCardLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(miniStatsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(miniStatsCardLayout.createSequentialGroup()
                        .addComponent(lblMiniTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblMiniTrend))
                    .addComponent(lblMiniAmount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMiniNote, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(16, 16, 16))
        );
        miniStatsCardLayout.setVerticalGroup(
            miniStatsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(miniStatsCardLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(miniStatsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMiniTitle)
                    .addComponent(lblMiniTrend))
                .addGap(6, 6, 6)
                .addComponent(lblMiniAmount)
                .addGap(4, 4, 4)
                .addComponent(lblMiniNote)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout leftHeroPanelLayout = new javax.swing.GroupLayout(leftHeroPanel);
        leftHeroPanel.setLayout(leftHeroPanelLayout);
        leftHeroPanelLayout.setHorizontalGroup(
            leftHeroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(leftHeroPanelLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(leftHeroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(miniStatsCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblHeroTagline, javax.swing.GroupLayout.DEFAULT_SIZE, 368, Short.MAX_VALUE)
                    .addGroup(leftHeroPanelLayout.createSequentialGroup()
                        .addGroup(leftHeroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblBrandBadge, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblHeroLine1, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblHeroLine2, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(36, 36, 36))
        );
        leftHeroPanelLayout.setVerticalGroup(
            leftHeroPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(leftHeroPanelLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(lblBrandBadge, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(lblHeroLine1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblHeroLine2)
                .addGap(14, 14, 14)
                .addComponent(lblHeroTagline)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 155, Short.MAX_VALUE)
                .addComponent(miniStatsCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
        );

        getContentPane().add(leftHeroPanel);

        rightFormPanel.setBackground(new java.awt.Color(255, 255, 255));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(15, 23, 42));
        lblWelcome.setText("Welcome back");

        btnEnlarge.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEnlarge.setForeground(new java.awt.Color(79, 70, 229));
        btnEnlarge.setText("Enlarge");
        btnEnlarge.setBorderPainted(false);
        btnEnlarge.setContentAreaFilled(false);
        btnEnlarge.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnlargeActionPerformed(evt);
            }
        });

        lblSubWelcome.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubWelcome.setForeground(new java.awt.Color(100, 116, 139));
        lblSubWelcome.setText("Login to your account");

        lblError.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblError.setForeground(new java.awt.Color(239, 68, 68));
        lblError.setText(" ");

        lblUser.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblUser.setForeground(new java.awt.Color(15, 23, 42));
        lblUser.setText("Username");

        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        lblPass.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblPass.setForeground(new java.awt.Color(15, 23, 42));
        lblPass.setText("Password");

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPasswordActionPerformed(evt);
            }
        });

        chkShowPassword.setBackground(new java.awt.Color(255, 255, 255));
        chkShowPassword.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        chkShowPassword.setText("Show password");
        chkShowPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkShowPasswordActionPerformed(evt);
            }
        });

        btnForgotPassword.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnForgotPassword.setForeground(new java.awt.Color(79, 70, 229));
        btnForgotPassword.setText("Forgot password?");
        btnForgotPassword.setBorderPainted(false);
        btnForgotPassword.setContentAreaFilled(false);
        btnForgotPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnForgotPasswordActionPerformed(evt);
            }
        });

        btnLogin.setBackground(new java.awt.Color(255, 107, 74));
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("Login");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });

        btnCreateAccount.setBackground(new java.awt.Color(255, 255, 255));
        btnCreateAccount.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCreateAccount.setForeground(new java.awt.Color(79, 70, 229));
        btnCreateAccount.setText("Create account");
        btnCreateAccount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateAccountActionPerformed(evt);
            }
        });

        lblDemoHint.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblDemoHint.setForeground(new java.awt.Color(100, 116, 139));
        lblDemoHint.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDemoHint.setText("Demo Login: Gomini / admin123  (or admin / admin123)");

        javax.swing.GroupLayout rightFormPanelLayout = new javax.swing.GroupLayout(rightFormPanel);
        rightFormPanel.setLayout(rightFormPanelLayout);
        rightFormPanelLayout.setHorizontalGroup(
            rightFormPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rightFormPanelLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(rightFormPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtUsername)
                    .addComponent(txtPassword)
                    .addComponent(btnLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCreateAccount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblError, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblDemoHint, javax.swing.GroupLayout.DEFAULT_SIZE, 352, Short.MAX_VALUE)
                    .addGroup(rightFormPanelLayout.createSequentialGroup()
                        .addComponent(lblWelcome)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEnlarge))
                    .addGroup(rightFormPanelLayout.createSequentialGroup()
                        .addGroup(rightFormPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSubWelcome)
                            .addComponent(lblUser)
                            .addComponent(lblPass))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(rightFormPanelLayout.createSequentialGroup()
                        .addComponent(chkShowPassword)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnForgotPassword)))
                .addGap(44, 44, 44))
        );
        rightFormPanelLayout.setVerticalGroup(
            rightFormPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rightFormPanelLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(rightFormPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblWelcome)
                    .addComponent(btnEnlarge))
                .addGap(4, 4, 4)
                .addComponent(lblSubWelcome)
                .addGap(12, 12, 12)
                .addComponent(lblError)
                .addGap(10, 10, 10)
                .addComponent(lblUser)
                .addGap(6, 6, 6)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblPass)
                .addGap(6, 6, 6)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(rightFormPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(chkShowPassword)
                    .addComponent(btnForgotPassword))
                .addGap(20, 20, 20)
                .addComponent(btnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnCreateAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                .addComponent(lblDemoHint)
                .addGap(28, 28, 28))
        );

        getContentPane().add(rightFormPanel);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        performLogin();
    }//GEN-LAST:event_btnLoginActionPerformed

    private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed
        performLogin();
    }//GEN-LAST:event_txtPasswordActionPerformed

    private void chkShowPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkShowPasswordActionPerformed
        if (chkShowPassword.isSelected()) {
            txtPassword.setEchoChar((char) 0);
        } else {
            txtPassword.setEchoChar('•');
        }
    }//GEN-LAST:event_chkShowPasswordActionPerformed

    private void btnForgotPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnForgotPasswordActionPerformed
        dispose();
        SwingUtilities.invokeLater(() -> new ForgotPassword(userManager, expenseManager).setVisible(true));
    }//GEN-LAST:event_btnForgotPasswordActionPerformed

    private void btnCreateAccountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateAccountActionPerformed
        dispose();
        SwingUtilities.invokeLater(() -> new RegistrationPanel(userManager, expenseManager).setVisible(true));
    }//GEN-LAST:event_btnCreateAccountActionPerformed

    private void btnEnlargeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnlargeActionPerformed
        if ((getExtendedState() & JFrame.MAXIMIZED_BOTH) == JFrame.MAXIMIZED_BOTH) {
            setExtendedState(JFrame.NORMAL);
            btnEnlarge.setText("Enlarge");
        } else {
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            btnEnlarge.setText("Restore");
        }
    }//GEN-LAST:event_btnEnlargeActionPerformed

    private void performLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Please enter both username and password.");
            return;
        }

        User user = userManager.authenticate(username, password);
        if (user != null) {
            lblError.setText(" ");
            dispose();
            SwingUtilities.invokeLater(() -> new MainAppFrame(user, userManager, expenseManager).setVisible(true));
        } else {
            lblError.setText("Invalid username or password. Please try again.");
            txtPassword.setText("");
            txtPassword.requestFocusInWindow();
        }
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        java.awt.EventQueue.invokeLater(() -> new Loginpage().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCreateAccount;
    private javax.swing.JButton btnEnlarge;
    private javax.swing.JButton btnForgotPassword;
    private javax.swing.JButton btnLogin;
    private javax.swing.JCheckBox chkShowPassword;
    private javax.swing.JLabel lblBrandBadge;
    private javax.swing.JLabel lblDemoHint;
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblHeroLine1;
    private javax.swing.JLabel lblHeroLine2;
    private javax.swing.JLabel lblHeroTagline;
    private javax.swing.JLabel lblMiniAmount;
    private javax.swing.JLabel lblMiniNote;
    private javax.swing.JLabel lblMiniTitle;
    private javax.swing.JLabel lblMiniTrend;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblSubWelcome;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel leftHeroPanel;
    private javax.swing.JPanel miniStatsCard;
    private javax.swing.JPanel rightFormPanel;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
