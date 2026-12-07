package personalexpensetracker;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

/**
 * NetBeans GUI Builder JFrame Form for the Main SpendWise Application.
 * Opens cleanly in NetBeans [ Source ] and [ Design ] tabs!
 */
public class MainAppFrame extends javax.swing.JFrame {

    private final User currentUser;
    private final UserManager userManager;
    private final ExpenseManager expenseManager;
    private final BudgetManager budgetManager;
    private final SavingsGoalManager savingsGoalManager;

    private final CategoryPieChart dashboardPieChart = new CategoryPieChart();
    private final CategoryPieChart reportsPieChart = new CategoryPieChart();
    private final MonthlyBarChart reportsBarChart = new MonthlyBarChart();

    private List<Expense> currentFilteredExpenses;
    private List<Income> currentIncomes;

    public MainAppFrame() {
        this(new User("Gomini", "admin123", "Gomini Bennur", "gomini@vtu.ac.in", "", ""),
                new UserManager(), new ExpenseManager());
    }

    public MainAppFrame(User user, UserManager userManager, ExpenseManager expenseManager) {
        this.currentUser = user != null ? user
                : new User("Gomini", "admin123", "Gomini Bennur", "gomini@vtu.ac.in", "", "");
        this.userManager = userManager != null ? userManager : new UserManager();
        this.expenseManager = expenseManager != null ? expenseManager : new ExpenseManager();
        this.budgetManager = new BudgetManager();
        this.savingsGoalManager = new SavingsGoalManager();

        initComponents();
        setIconImages(AppIcon.getAppIcons());
        setupPostInitWidgets();
        refreshAllData();

        setTitle("Personal Expense Tracker (SpendWise) | Logged in as " + currentUser.getFullName());
        setMinimumSize(new Dimension(960, 620));
        setResizable(true);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void setupPostInitWidgets() {
        lblUserName.setText(currentUser.getFullName());
        lblUserHandle.setText("@" + currentUser.getUsername() + " • Active");

        // Ensure custom button backgrounds & labels render crisply on Windows LookAndFeel
        JButton[] allStyledButtons = {
            btnNavDashboard, btnNavAddExpense, btnNavManage, btnNavIncome,
            btnNavReports, btnNavInsights, btnNavRecurring, btnNavGoals, btnLogout,
            btnQuickAdd, btnEnlargeWindow, btnSetBudget, btnSaveExpense, btnClearExpense,
            btnScanReceipt, btnDemoReceipt, btnApplyFilter, btnResetFilter,
            btnEditExpense, btnDeleteExpense, btnSaveIncome, btnDeleteIncome,
            btnExportReport, btnAddGoal
        };
        for (JButton b : allStyledButtons) {
            b.setUI(new BasicButtonUI());
            b.setOpaque(true);
            b.setFocusPainted(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        // Populate ComboBoxes
        cmbExpCategory.setModel(new DefaultComboBoxModel<>(Category.values()));
        cmbExpPayment.setModel(new DefaultComboBoxModel<>(PaymentMethod.values()));
        cmbIncPayment.setModel(new DefaultComboBoxModel<>(PaymentMethod.values()));

        DefaultComboBoxModel<String> catFilterModel = new DefaultComboBoxModel<>();
        catFilterModel.addElement("All Categories");
        for (Category c : Category.values()) catFilterModel.addElement(c.getDisplayName());
        cmbFilterCategory.setModel(catFilterModel);

        DefaultComboBoxModel<String> payFilterModel = new DefaultComboBoxModel<>();
        payFilterModel.addElement("All Payments");
        for (PaymentMethod p : PaymentMethod.values()) payFilterModel.addElement(p.getDisplayName());
        cmbFilterPayment.setModel(payFilterModel);

        // Set default dates & timings
        resetExpenseFormDefaults();
        txtIncDate.setText(LocalDate.now().format(Expense.DATE_ISO_FORMATTER));

        // Mount custom 2D Charts into NetBeans JPanel hosts
        dashboardPieHost.add(dashboardPieChart, BorderLayout.CENTER);
        reportsPieHost.add(reportsPieChart, BorderLayout.CENTER);
        reportsBarHost.add(reportsBarChart, BorderLayout.CENTER);

        // Style tables cleanly
        UITheme.styleTable(tblRecentExpenses);
        UITheme.styleTable(tblManageExpenses);
        UITheme.styleTable(tblIncomes);
        UITheme.styleTable(tblReportCategory);
        UITheme.styleTable(tblReportMonth);
        UITheme.styleTable(tblRecurringBills);

        scrollDashboard.getVerticalScrollBar().setUnitIncrement(16);
        scrollAddExpense.getVerticalScrollBar().setUnitIncrement(16);
        scrollGoalsList.getVerticalScrollBar().setUnitIncrement(16);

        // Sync tab selection with sidebar highlight
        mainTabbedPane.addChangeListener(e -> highlightSidebarButton(mainTabbedPane.getSelectedIndex()));
        highlightSidebarButton(0);
    }

    private void highlightSidebarButton(int index) {
        JButton[] navs = {
            btnNavDashboard, btnNavAddExpense, btnNavManage, btnNavIncome,
            btnNavReports, btnNavInsights, btnNavRecurring, btnNavGoals
        };
        for (int i = 0; i < navs.length; i++) {
            if (i == index) {
                navs[i].setBackground(new Color(199, 210, 254)); // Bright highlighted indigo-lavender
                navs[i].setForeground(new Color(15, 23, 42));    // Dark clear text
            } else {
                navs[i].setBackground(new Color(238, 242, 255)); // Soft clean light card
                navs[i].setForeground(new Color(15, 23, 42));    // Dark clear text
            }
        }
    }

    private void resetExpenseFormDefaults() {
        txtExpAmount.setText("");
        txtExpDate.setText(LocalDate.now().format(Expense.DATE_ISO_FORMATTER));
        txtExpTime.setText(LocalTime.now().format(Expense.TIME_24_FORMATTER));
        txtExpDesc.setText("");
        cmbExpCategory.setSelectedIndex(0);
        cmbExpPayment.setSelectedIndex(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sidebarPanel = new javax.swing.JPanel();
        lblBrand = new javax.swing.JLabel();
        userCardPanel = new javax.swing.JPanel();
        lblUserName = new javax.swing.JLabel();
        lblUserHandle = new javax.swing.JLabel();
        btnNavDashboard = new javax.swing.JButton();
        btnNavAddExpense = new javax.swing.JButton();
        btnNavManage = new javax.swing.JButton();
        btnNavIncome = new javax.swing.JButton();
        btnNavReports = new javax.swing.JButton();
        btnNavInsights = new javax.swing.JButton();
        btnNavRecurring = new javax.swing.JButton();
        btnNavGoals = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        centerShellPanel = new javax.swing.JPanel();
        quickAddBarPanel = new javax.swing.JPanel();
        lblQuickAdd = new javax.swing.JLabel();
        txtQuickAdd = new javax.swing.JTextField();
        quickAddButtonsPanel = new javax.swing.JPanel();
        btnQuickAdd = new javax.swing.JButton();
        btnEnlargeWindow = new javax.swing.JButton();
        lblQuickAddStatus = new javax.swing.JLabel();
        mainTabbedPane = new javax.swing.JTabbedPane();
        scrollDashboard = new javax.swing.JScrollPane();
        tabDashboard = new javax.swing.JPanel();
        dashTopSection = new javax.swing.JPanel();
        kpiGridPanel = new javax.swing.JPanel();
        cardIncome = new javax.swing.JPanel();
        lblKpiIncomeTitle = new javax.swing.JLabel();
        lblKpiIncomeVal = new javax.swing.JLabel();
        lblKpiIncomeSub = new javax.swing.JLabel();
        cardExpense = new javax.swing.JPanel();
        lblKpiExpTitle = new javax.swing.JLabel();
        lblKpiExpVal = new javax.swing.JLabel();
        lblKpiExpSub = new javax.swing.JLabel();
        cardBalance = new javax.swing.JPanel();
        lblKpiBalTitle = new javax.swing.JLabel();
        lblKpiBalVal = new javax.swing.JLabel();
        lblKpiBalSub = new javax.swing.JLabel();
        cardMonthly = new javax.swing.JPanel();
        lblKpiMonthTitle = new javax.swing.JLabel();
        lblKpiMonthVal = new javax.swing.JLabel();
        lblKpiMonthSub = new javax.swing.JLabel();
        budgetCardPanel = new javax.swing.JPanel();
        lblBudgetHeader = new javax.swing.JLabel();
        prgBudget = new javax.swing.JProgressBar();
        btnSetBudget = new javax.swing.JButton();
        lblBudgetStatus = new javax.swing.JLabel();
        dashBottomSplit = new javax.swing.JPanel();
        recentTableCard = new javax.swing.JPanel();
        lblRecentHeader = new javax.swing.JLabel();
        scrollRecentTable = new javax.swing.JScrollPane();
        tblRecentExpenses = new javax.swing.JTable();
        dashboardPieHost = new javax.swing.JPanel();
        lblPieHeader = new javax.swing.JLabel();
        scrollAddExpense = new javax.swing.JScrollPane();
        tabAddExpense = new javax.swing.JPanel();
        addFormCard = new javax.swing.JPanel();
        lblAddExpTitle = new javax.swing.JLabel();
        lblAmt = new javax.swing.JLabel();
        txtExpAmount = new javax.swing.JTextField();
        lblCat = new javax.swing.JLabel();
        cmbExpCategory = new javax.swing.JComboBox<>();
        lblPay = new javax.swing.JLabel();
        cmbExpPayment = new javax.swing.JComboBox<>();
        lblDate = new javax.swing.JLabel();
        txtExpDate = new javax.swing.JTextField();
        lblTime = new javax.swing.JLabel();
        txtExpTime = new javax.swing.JTextField();
        lblDesc = new javax.swing.JLabel();
        txtExpDesc = new javax.swing.JTextField();
        btnSaveExpense = new javax.swing.JButton();
        btnClearExpense = new javax.swing.JButton();
        receiptScannerCard = new javax.swing.JPanel();
        scannerTopBox = new javax.swing.JPanel();
        lblScanTitle = new javax.swing.JLabel();
        lblScanStatus = new javax.swing.JLabel();
        scannerBtnRow = new javax.swing.JPanel();
        btnScanReceipt = new javax.swing.JButton();
        btnDemoReceipt = new javax.swing.JButton();
        scrollOcrPreview = new javax.swing.JScrollPane();
        txtOcrPreview = new javax.swing.JTextArea();
        tabManageExpenses = new javax.swing.JPanel();
        manageFilterBar = new javax.swing.JPanel();
        filterRow1 = new javax.swing.JPanel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        lblCatFilter = new javax.swing.JLabel();
        cmbFilterCategory = new javax.swing.JComboBox<>();
        lblPayFilter = new javax.swing.JLabel();
        cmbFilterPayment = new javax.swing.JComboBox<>();
        filterRow2 = new javax.swing.JPanel();
        lblFromDate = new javax.swing.JLabel();
        txtFromDate = new javax.swing.JTextField();
        lblToDate = new javax.swing.JLabel();
        txtToDate = new javax.swing.JTextField();
        lblMinAmt = new javax.swing.JLabel();
        txtMinAmount = new javax.swing.JTextField();
        lblMaxAmt = new javax.swing.JLabel();
        txtMaxAmount = new javax.swing.JTextField();
        btnApplyFilter = new javax.swing.JButton();
        btnResetFilter = new javax.swing.JButton();
        scrollManageTable = new javax.swing.JScrollPane();
        tblManageExpenses = new javax.swing.JTable();
        manageActionsBar = new javax.swing.JPanel();
        lblManageSummary = new javax.swing.JLabel();
        manageBtnGroup = new javax.swing.JPanel();
        btnEditExpense = new javax.swing.JButton();
        btnDeleteExpense = new javax.swing.JButton();
        tabIncome = new javax.swing.JPanel();
        incomeFormCard = new javax.swing.JPanel();
        lblIncHeading = new javax.swing.JLabel();
        lblIncAmt = new javax.swing.JLabel();
        txtIncAmount = new javax.swing.JTextField();
        lblIncSrc = new javax.swing.JLabel();
        cmbIncSource = new javax.swing.JComboBox<>();
        lblIncPay = new javax.swing.JLabel();
        cmbIncPayment = new javax.swing.JComboBox<>();
        lblIncDate = new javax.swing.JLabel();
        txtIncDate = new javax.swing.JTextField();
        lblIncDesc = new javax.swing.JLabel();
        txtIncDesc = new javax.swing.JTextField();
        btnSaveIncome = new javax.swing.JButton();
        btnDeleteIncome = new javax.swing.JButton();
        scrollIncomeTable = new javax.swing.JScrollPane();
        tblIncomes = new javax.swing.JTable();
        tabReports = new javax.swing.JPanel();
        reportsTopBar = new javax.swing.JPanel();
        lblReportsTitle = new javax.swing.JLabel();
        btnExportReport = new javax.swing.JButton();
        reportsGridPanel = new javax.swing.JPanel();
        reportsPieHost = new javax.swing.JPanel();
        lblRepPie = new javax.swing.JLabel();
        reportsBarHost = new javax.swing.JPanel();
        lblRepBar = new javax.swing.JLabel();
        scrollRepCat = new javax.swing.JScrollPane();
        tblReportCategory = new javax.swing.JTable();
        scrollRepMonth = new javax.swing.JScrollPane();
        tblReportMonth = new javax.swing.JTable();
        tabInsights = new javax.swing.JPanel();
        burnRateCard = new javax.swing.JPanel();
        lblBurnTitle = new javax.swing.JLabel();
        lblDailyBurn = new javax.swing.JLabel();
        lblProjectedSpend = new javax.swing.JLabel();
        prgProjectedBudget = new javax.swing.JProgressBar();
        lblBurnWarning = new javax.swing.JLabel();
        nudgesCard = new javax.swing.JPanel();
        lblNudgesTitle = new javax.swing.JLabel();
        scrollNudges = new javax.swing.JScrollPane();
        txtSmartNudges = new javax.swing.JTextArea();
        tabRecurring = new javax.swing.JPanel();
        lblRecurringSummary = new javax.swing.JLabel();
        scrollRecurring = new javax.swing.JScrollPane();
        tblRecurringBills = new javax.swing.JTable();
        tabSavingsGoals = new javax.swing.JPanel();
        goalFormCard = new javax.swing.JPanel();
        lblGoalName = new javax.swing.JLabel();
        txtGoalName = new javax.swing.JTextField();
        lblGoalTarget = new javax.swing.JLabel();
        txtGoalTarget = new javax.swing.JTextField();
        lblGoalSaved = new javax.swing.JLabel();
        txtGoalSaved = new javax.swing.JTextField();
        btnAddGoal = new javax.swing.JButton();
        scrollGoalsList = new javax.swing.JScrollPane();
        goalsListPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SpendWise - Personal Expense Tracker");

        sidebarPanel.setBackground(new java.awt.Color(30, 27, 75));
        sidebarPanel.setPreferredSize(new java.awt.Dimension(235, 750));

        lblBrand.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblBrand.setForeground(new java.awt.Color(255, 255, 255));
        lblBrand.setText("₹  SpendWise");

        userCardPanel.setBackground(new java.awt.Color(49, 46, 129));
        userCardPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(67, 56, 202), 1, true));

        lblUserName.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblUserName.setForeground(new java.awt.Color(255, 255, 255));
        lblUserName.setText("Gomini Bennur");

        lblUserHandle.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblUserHandle.setForeground(new java.awt.Color(199, 210, 254));
        lblUserHandle.setText("@Gomini • Active");

        javax.swing.GroupLayout userCardPanelLayout = new javax.swing.GroupLayout(userCardPanel);
        userCardPanel.setLayout(userCardPanelLayout);
        userCardPanelLayout.setHorizontalGroup(
            userCardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userCardPanelLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(userCardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblUserName, javax.swing.GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE)
                    .addComponent(lblUserHandle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );
        userCardPanelLayout.setVerticalGroup(
            userCardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userCardPanelLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(lblUserName)
                .addGap(2, 2, 2)
                .addComponent(lblUserHandle)
                .addGap(8, 8, 8))
        );

        btnNavDashboard.setBackground(new java.awt.Color(199, 210, 254));
        btnNavDashboard.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNavDashboard.setForeground(new java.awt.Color(15, 23, 42));
        btnNavDashboard.setText("Dashboard");
        btnNavDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavDashboardActionPerformed(evt);
            }
        });

        btnNavAddExpense.setBackground(new java.awt.Color(238, 242, 255));
        btnNavAddExpense.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNavAddExpense.setForeground(new java.awt.Color(15, 23, 42));
        btnNavAddExpense.setText("Add Expense & Scan");
        btnNavAddExpense.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavAddExpense.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavAddExpenseActionPerformed(evt);
            }
        });

        btnNavManage.setBackground(new java.awt.Color(238, 242, 255));
        btnNavManage.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNavManage.setForeground(new java.awt.Color(15, 23, 42));
        btnNavManage.setText("Manage Expenses");
        btnNavManage.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavManage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavManageActionPerformed(evt);
            }
        });

        btnNavIncome.setBackground(new java.awt.Color(238, 242, 255));
        btnNavIncome.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNavIncome.setForeground(new java.awt.Color(15, 23, 42));
        btnNavIncome.setText("Income Management");
        btnNavIncome.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavIncome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavIncomeActionPerformed(evt);
            }
        });

        btnNavReports.setBackground(new java.awt.Color(238, 242, 255));
        btnNavReports.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNavReports.setForeground(new java.awt.Color(15, 23, 42));
        btnNavReports.setText("Reports & Charts");
        btnNavReports.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavReports.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavReportsActionPerformed(evt);
            }
        });

        btnNavInsights.setBackground(new java.awt.Color(238, 242, 255));
        btnNavInsights.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNavInsights.setForeground(new java.awt.Color(15, 23, 42));
        btnNavInsights.setText("AI Insights & Forecast");
        btnNavInsights.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavInsights.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavInsightsActionPerformed(evt);
            }
        });

        btnNavRecurring.setBackground(new java.awt.Color(238, 242, 255));
        btnNavRecurring.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNavRecurring.setForeground(new java.awt.Color(15, 23, 42));
        btnNavRecurring.setText("Recurring Bills");
        btnNavRecurring.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavRecurring.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavRecurringActionPerformed(evt);
            }
        });

        btnNavGoals.setBackground(new java.awt.Color(238, 242, 255));
        btnNavGoals.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNavGoals.setForeground(new java.awt.Color(15, 23, 42));
        btnNavGoals.setText("Savings Goals");
        btnNavGoals.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavGoals.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavGoalsActionPerformed(evt);
            }
        });

        btnLogout.setBackground(new java.awt.Color(254, 226, 226));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(153, 27, 27));
        btnLogout.setText("Sign Out / Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout sidebarPanelLayout = new javax.swing.GroupLayout(sidebarPanel);
        sidebarPanel.setLayout(sidebarPanelLayout);
        sidebarPanelLayout.setHorizontalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBrand, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(userCardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNavDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNavAddExpense, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNavManage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNavIncome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNavReports, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNavInsights, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNavRecurring, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNavGoals, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(14, 14, 14))
        );
        sidebarPanelLayout.setVerticalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblBrand, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(userCardPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(btnNavDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavAddExpense, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavManage, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavIncome, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavReports, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavInsights, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavRecurring, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavGoals, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 170, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        getContentPane().add(sidebarPanel, java.awt.BorderLayout.WEST);

        centerShellPanel.setBackground(new java.awt.Color(248, 250, 252));
        centerShellPanel.setLayout(new java.awt.BorderLayout());

        quickAddBarPanel.setBackground(new java.awt.Color(255, 255, 255));
        quickAddBarPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 18, 10, 18));
        quickAddBarPanel.setLayout(new java.awt.BorderLayout(10, 4));

        lblQuickAdd.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblQuickAdd.setForeground(new java.awt.Color(79, 70, 229));
        lblQuickAdd.setText("Smart Quick-Add:");
        quickAddBarPanel.add(lblQuickAdd, java.awt.BorderLayout.WEST);

        txtQuickAdd.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtQuickAdd.setToolTipText("Try: Paid 450 for pizza yesterday OR 200 uber today");
        txtQuickAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQuickAddActionPerformed(evt);
            }
        });
        quickAddBarPanel.add(txtQuickAdd, java.awt.BorderLayout.CENTER);

        quickAddButtonsPanel.setOpaque(false);
        quickAddButtonsPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));

        btnQuickAdd.setBackground(new java.awt.Color(255, 107, 74));
        btnQuickAdd.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnQuickAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnQuickAdd.setText("Add");
        btnQuickAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuickAddActionPerformed(evt);
            }
        });
        quickAddButtonsPanel.add(btnQuickAdd);

        btnEnlargeWindow.setBackground(new java.awt.Color(238, 242, 255));
        btnEnlargeWindow.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEnlargeWindow.setForeground(new java.awt.Color(15, 23, 42));
        btnEnlargeWindow.setText("Restore Size");
        btnEnlargeWindow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnlargeWindowActionPerformed(evt);
            }
        });
        quickAddButtonsPanel.add(btnEnlargeWindow);

        quickAddBarPanel.add(quickAddButtonsPanel, java.awt.BorderLayout.EAST);

        lblQuickAddStatus.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblQuickAddStatus.setForeground(new java.awt.Color(100, 116, 139));
        lblQuickAddStatus.setText("Tip: Type \"Paid 450 for pizza yesterday\" or \"200 uber today\" and click Add.");
        quickAddBarPanel.add(lblQuickAddStatus, java.awt.BorderLayout.SOUTH);

        centerShellPanel.add(quickAddBarPanel, java.awt.BorderLayout.NORTH);

        mainTabbedPane.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        tabDashboard.setBackground(new java.awt.Color(248, 250, 252));
        tabDashboard.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 16, 18));
        tabDashboard.setLayout(new java.awt.BorderLayout(0, 14));

        dashTopSection.setOpaque(false);
        dashTopSection.setLayout(new java.awt.BorderLayout(0, 12));

        kpiGridPanel.setOpaque(false);
        kpiGridPanel.setLayout(new java.awt.GridLayout(1, 4, 12, 0));

        cardIncome.setBackground(new java.awt.Color(255, 255, 255));
        cardIncome.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(226, 232, 240), 1, true));
        cardIncome.setLayout(new java.awt.GridLayout(3, 1));

        lblKpiIncomeTitle.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblKpiIncomeTitle.setForeground(new java.awt.Color(16, 185, 129));
        lblKpiIncomeTitle.setText("  Total Income");
        cardIncome.add(lblKpiIncomeTitle);

        lblKpiIncomeVal.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblKpiIncomeVal.setForeground(new java.awt.Color(5, 150, 105));
        lblKpiIncomeVal.setText("  ₹ 0.00");
        cardIncome.add(lblKpiIncomeVal);

        lblKpiIncomeSub.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblKpiIncomeSub.setForeground(new java.awt.Color(100, 116, 139));
        lblKpiIncomeSub.setText("  All-time recorded earnings");
        cardIncome.add(lblKpiIncomeSub);

        kpiGridPanel.add(cardIncome);

        cardExpense.setBackground(new java.awt.Color(255, 255, 255));
        cardExpense.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(226, 232, 240), 1, true));
        cardExpense.setLayout(new java.awt.GridLayout(3, 1));

        lblKpiExpTitle.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblKpiExpTitle.setForeground(new java.awt.Color(239, 68, 68));
        lblKpiExpTitle.setText("  Total Expenses");
        cardExpense.add(lblKpiExpTitle);

        lblKpiExpVal.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblKpiExpVal.setForeground(new java.awt.Color(220, 38, 38));
        lblKpiExpVal.setText("  ₹ 0.00");
        cardExpense.add(lblKpiExpVal);

        lblKpiExpSub.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblKpiExpSub.setForeground(new java.awt.Color(100, 116, 139));
        lblKpiExpSub.setText("  All-time spending");
        cardExpense.add(lblKpiExpSub);

        kpiGridPanel.add(cardExpense);

        cardBalance.setBackground(new java.awt.Color(255, 255, 255));
        cardBalance.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(226, 232, 240), 1, true));
        cardBalance.setLayout(new java.awt.GridLayout(3, 1));

        lblKpiBalTitle.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblKpiBalTitle.setForeground(new java.awt.Color(37, 99, 235));
        lblKpiBalTitle.setText("  Remaining Balance");
        cardBalance.add(lblKpiBalTitle);

        lblKpiBalVal.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblKpiBalVal.setForeground(new java.awt.Color(29, 78, 216));
        lblKpiBalVal.setText("  ₹ 0.00");
        cardBalance.add(lblKpiBalVal);

        lblKpiBalSub.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblKpiBalSub.setForeground(new java.awt.Color(100, 116, 139));
        lblKpiBalSub.setText("  Net Savings Surplus");
        cardBalance.add(lblKpiBalSub);

        kpiGridPanel.add(cardBalance);

        cardMonthly.setBackground(new java.awt.Color(255, 255, 255));
        cardMonthly.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(226, 232, 240), 1, true));
        cardMonthly.setLayout(new java.awt.GridLayout(3, 1));

        lblKpiMonthTitle.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblKpiMonthTitle.setForeground(new java.awt.Color(245, 158, 11));
        lblKpiMonthTitle.setText("  This Month's Spending");
        cardMonthly.add(lblKpiMonthTitle);

        lblKpiMonthVal.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblKpiMonthVal.setForeground(new java.awt.Color(245, 158, 11));
        lblKpiMonthVal.setText("  ₹ 0.00");
        cardMonthly.add(lblKpiMonthVal);

        lblKpiMonthSub.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblKpiMonthSub.setForeground(new java.awt.Color(100, 116, 139));
        lblKpiMonthSub.setText("  Current calendar month");
        cardMonthly.add(lblKpiMonthSub);

        kpiGridPanel.add(cardMonthly);

        dashTopSection.add(kpiGridPanel, java.awt.BorderLayout.NORTH);

        budgetCardPanel.setBackground(new java.awt.Color(255, 255, 255));
        budgetCardPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14));
        budgetCardPanel.setLayout(new java.awt.BorderLayout(12, 6));

        lblBudgetHeader.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblBudgetHeader.setText("Monthly Budget Tracking");
        budgetCardPanel.add(lblBudgetHeader, java.awt.BorderLayout.NORTH);

        prgBudget.setStringPainted(true);
        budgetCardPanel.add(prgBudget, java.awt.BorderLayout.CENTER);

        btnSetBudget.setBackground(new java.awt.Color(238, 242, 255));
        btnSetBudget.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSetBudget.setForeground(new java.awt.Color(15, 23, 42));
        btnSetBudget.setText("Set Target");
        btnSetBudget.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetBudgetActionPerformed(evt);
            }
        });
        budgetCardPanel.add(btnSetBudget, java.awt.BorderLayout.EAST);

        lblBudgetStatus.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblBudgetStatus.setText("Within Budget");
        budgetCardPanel.add(lblBudgetStatus, java.awt.BorderLayout.SOUTH);

        dashTopSection.add(budgetCardPanel, java.awt.BorderLayout.SOUTH);

        tabDashboard.add(dashTopSection, java.awt.BorderLayout.NORTH);

        dashBottomSplit.setOpaque(false);
        dashBottomSplit.setLayout(new java.awt.GridLayout(1, 2, 14, 0));

        recentTableCard.setBackground(new java.awt.Color(255, 255, 255));
        recentTableCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        recentTableCard.setLayout(new java.awt.BorderLayout(0, 8));

        lblRecentHeader.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblRecentHeader.setText("Recent Expenses (Date & Timings)");
        recentTableCard.add(lblRecentHeader, java.awt.BorderLayout.NORTH);

        tblRecentExpenses.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date & Time", "Category", "Payment", "Amount (₹)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollRecentTable.setViewportView(tblRecentExpenses);

        recentTableCard.add(scrollRecentTable, java.awt.BorderLayout.CENTER);

        dashBottomSplit.add(recentTableCard);

        dashboardPieHost.setBackground(new java.awt.Color(255, 255, 255));
        dashboardPieHost.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        dashboardPieHost.setLayout(new java.awt.BorderLayout(0, 8));

        lblPieHeader.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblPieHeader.setText("Category Spending Breakdown");
        dashboardPieHost.add(lblPieHeader, java.awt.BorderLayout.NORTH);

        dashBottomSplit.add(dashboardPieHost);

        tabDashboard.add(dashBottomSplit, java.awt.BorderLayout.CENTER);

        scrollDashboard.setViewportView(tabDashboard);

        mainTabbedPane.addTab("Dashboard", scrollDashboard);

        tabAddExpense.setBackground(new java.awt.Color(248, 250, 252));
        tabAddExpense.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 18, 22));
        tabAddExpense.setLayout(new java.awt.GridLayout(1, 2, 18, 0));

        addFormCard.setBackground(new java.awt.Color(255, 255, 255));
        addFormCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 18, 16, 18));

        lblAddExpTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblAddExpTitle.setText("Record New Expense");

        lblAmt.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblAmt.setText("Amount (₹) *");

        lblCat.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCat.setText("Category *");

        lblPay.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPay.setText("Payment Method *");

        lblDate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDate.setText("Date (yyyy-MM-dd) *");

        lblTime.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTime.setText("Timing (HH:mm) *");

        lblDesc.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDesc.setText("Description");

        btnSaveExpense.setBackground(new java.awt.Color(255, 107, 74));
        btnSaveExpense.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSaveExpense.setForeground(new java.awt.Color(255, 255, 255));
        btnSaveExpense.setText("Add Expense");
        btnSaveExpense.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveExpenseActionPerformed(evt);
            }
        });

        btnClearExpense.setBackground(new java.awt.Color(238, 242, 255));
        btnClearExpense.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClearExpense.setForeground(new java.awt.Color(15, 23, 42));
        btnClearExpense.setText("Clear");
        btnClearExpense.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearExpenseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout addFormCardLayout = new javax.swing.GroupLayout(addFormCard);
        addFormCard.setLayout(addFormCardLayout);
        addFormCardLayout.setHorizontalGroup(
            addFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblAddExpTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txtExpAmount)
            .addComponent(cmbExpCategory, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(cmbExpPayment, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txtExpDate)
            .addComponent(txtExpTime)
            .addComponent(txtExpDesc)
            .addGroup(addFormCardLayout.createSequentialGroup()
                .addGroup(addFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAmt)
                    .addComponent(lblCat)
                    .addComponent(lblPay)
                    .addComponent(lblDate)
                    .addComponent(lblTime)
                    .addComponent(lblDesc))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(addFormCardLayout.createSequentialGroup()
                .addComponent(btnSaveExpense, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnClearExpense, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        addFormCardLayout.setVerticalGroup(
            addFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addFormCardLayout.createSequentialGroup()
                .addComponent(lblAddExpTitle)
                .addGap(14, 14, 14)
                .addComponent(lblAmt)
                .addGap(4, 4, 4)
                .addComponent(txtExpAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblCat)
                .addGap(4, 4, 4)
                .addComponent(cmbExpCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblPay)
                .addGap(4, 4, 4)
                .addComponent(cmbExpPayment, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblDate)
                .addGap(4, 4, 4)
                .addComponent(txtExpDate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblTime)
                .addGap(4, 4, 4)
                .addComponent(txtExpTime, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblDesc)
                .addGap(4, 4, 4)
                .addComponent(txtExpDesc, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(addFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSaveExpense, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClearExpense, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        tabAddExpense.add(addFormCard);

        receiptScannerCard.setBackground(new java.awt.Color(255, 255, 255));
        receiptScannerCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 18, 16, 18));
        receiptScannerCard.setLayout(new java.awt.BorderLayout(0, 10));

        scannerTopBox.setOpaque(false);
        scannerTopBox.setLayout(new java.awt.GridLayout(3, 1, 0, 6));

        lblScanTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblScanTitle.setForeground(new java.awt.Color(79, 70, 229));
        lblScanTitle.setText("Receipt Scanner (Offline OCR)");
        scannerTopBox.add(lblScanTitle);

        lblScanStatus.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblScanStatus.setForeground(new java.awt.Color(100, 116, 139));
        lblScanStatus.setText("Upload a receipt photo (.png/.jpg) to auto-fill Total Amount, Date & Category.");
        scannerTopBox.add(lblScanStatus);

        scannerBtnRow.setOpaque(false);
        scannerBtnRow.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        btnScanReceipt.setBackground(new java.awt.Color(79, 70, 229));
        btnScanReceipt.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnScanReceipt.setForeground(new java.awt.Color(255, 255, 255));
        btnScanReceipt.setText("Upload Receipt Photo");
        btnScanReceipt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnScanReceiptActionPerformed(evt);
            }
        });
        scannerBtnRow.add(btnScanReceipt);

        btnDemoReceipt.setBackground(new java.awt.Color(238, 242, 255));
        btnDemoReceipt.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDemoReceipt.setForeground(new java.awt.Color(15, 23, 42));
        btnDemoReceipt.setText("Scan Demo Bill (Live Test)");
        btnDemoReceipt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDemoReceiptActionPerformed(evt);
            }
        });
        scannerBtnRow.add(btnDemoReceipt);

        scannerTopBox.add(scannerBtnRow);

        receiptScannerCard.add(scannerTopBox, java.awt.BorderLayout.NORTH);

        txtOcrPreview.setEditable(false);
        txtOcrPreview.setColumns(20);
        txtOcrPreview.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        txtOcrPreview.setLineWrap(true);
        txtOcrPreview.setRows(10);
        txtOcrPreview.setText("Scanned OCR text and extracted amount will appear here...");
        txtOcrPreview.setWrapStyleWord(true);
        scrollOcrPreview.setViewportView(txtOcrPreview);

        receiptScannerCard.add(scrollOcrPreview, java.awt.BorderLayout.CENTER);

        tabAddExpense.add(receiptScannerCard);

        scrollAddExpense.setViewportView(tabAddExpense);

        mainTabbedPane.addTab("Add Expense & Scan", scrollAddExpense);

        tabManageExpenses.setBackground(new java.awt.Color(248, 250, 252));
        tabManageExpenses.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));
        tabManageExpenses.setLayout(new java.awt.BorderLayout(0, 10));

        manageFilterBar.setBackground(new java.awt.Color(255, 255, 255));
        manageFilterBar.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 10, 8, 10));
        manageFilterBar.setLayout(new java.awt.GridLayout(2, 1, 0, 4));

        filterRow1.setOpaque(false);
        filterRow1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 2));

        lblSearch.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSearch.setText("Search Description:");
        filterRow1.add(lblSearch);

        txtSearch.setColumns(16);
        filterRow1.add(txtSearch);

        lblCatFilter.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCatFilter.setText("Category:");
        filterRow1.add(lblCatFilter);
        filterRow1.add(cmbFilterCategory);

        lblPayFilter.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPayFilter.setText("Payment:");
        filterRow1.add(lblPayFilter);
        filterRow1.add(cmbFilterPayment);

        manageFilterBar.add(filterRow1);

        filterRow2.setOpaque(false);
        filterRow2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 2));

        lblFromDate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFromDate.setText("From (yyyy-MM-dd):");
        filterRow2.add(lblFromDate);

        txtFromDate.setColumns(9);
        filterRow2.add(txtFromDate);

        lblToDate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblToDate.setText("To:");
        filterRow2.add(lblToDate);

        txtToDate.setColumns(9);
        filterRow2.add(txtToDate);

        lblMinAmt.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblMinAmt.setText("Min ₹:");
        filterRow2.add(lblMinAmt);

        txtMinAmount.setColumns(6);
        filterRow2.add(txtMinAmount);

        lblMaxAmt.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblMaxAmt.setText("Max ₹:");
        filterRow2.add(lblMaxAmt);

        txtMaxAmount.setColumns(6);
        filterRow2.add(txtMaxAmount);

        btnApplyFilter.setBackground(new java.awt.Color(79, 70, 229));
        btnApplyFilter.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnApplyFilter.setForeground(new java.awt.Color(255, 255, 255));
        btnApplyFilter.setText("Filter");
        btnApplyFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApplyFilterActionPerformed(evt);
            }
        });
        filterRow2.add(btnApplyFilter);

        btnResetFilter.setBackground(new java.awt.Color(238, 242, 255));
        btnResetFilter.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnResetFilter.setForeground(new java.awt.Color(15, 23, 42));
        btnResetFilter.setText("Reset");
        btnResetFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetFilterActionPerformed(evt);
            }
        });
        filterRow2.add(btnResetFilter);

        manageFilterBar.add(filterRow2);

        tabManageExpenses.add(manageFilterBar, java.awt.BorderLayout.NORTH);

        tblManageExpenses.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Date", "Timing", "Category", "Payment", "Description", "Amount (₹)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollManageTable.setViewportView(tblManageExpenses);

        tabManageExpenses.add(scrollManageTable, java.awt.BorderLayout.CENTER);

        manageActionsBar.setOpaque(false);
        manageActionsBar.setLayout(new java.awt.BorderLayout());

        lblManageSummary.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblManageSummary.setText("Showing 0 records");
        manageActionsBar.add(lblManageSummary, java.awt.BorderLayout.WEST);

        manageBtnGroup.setOpaque(false);
        manageBtnGroup.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        btnEditExpense.setBackground(new java.awt.Color(238, 242, 255));
        btnEditExpense.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditExpense.setForeground(new java.awt.Color(15, 23, 42));
        btnEditExpense.setText("Edit Selected");
        btnEditExpense.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditExpenseActionPerformed(evt);
            }
        });
        manageBtnGroup.add(btnEditExpense);

        btnDeleteExpense.setBackground(new java.awt.Color(239, 68, 68));
        btnDeleteExpense.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDeleteExpense.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteExpense.setText("Delete Selected");
        btnDeleteExpense.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteExpenseActionPerformed(evt);
            }
        });
        manageBtnGroup.add(btnDeleteExpense);

        manageActionsBar.add(manageBtnGroup, java.awt.BorderLayout.EAST);

        tabManageExpenses.add(manageActionsBar, java.awt.BorderLayout.SOUTH);

        mainTabbedPane.addTab("Manage Expenses", tabManageExpenses);

        tabIncome.setBackground(new java.awt.Color(248, 250, 252));
        tabIncome.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));
        tabIncome.setLayout(new java.awt.BorderLayout(14, 10));

        incomeFormCard.setBackground(new java.awt.Color(255, 255, 255));
        incomeFormCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 14, 14, 14));
        incomeFormCard.setPreferredSize(new java.awt.Dimension(320, 400));
        incomeFormCard.setLayout(new java.awt.GridLayout(13, 1, 0, 4));

        lblIncHeading.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblIncHeading.setText("Add New Income");
        incomeFormCard.add(lblIncHeading);

        lblIncAmt.setText("Amount (₹):");
        incomeFormCard.add(lblIncAmt);
        incomeFormCard.add(txtIncAmount);

        lblIncSrc.setText("Source:");
        incomeFormCard.add(lblIncSrc);

        cmbIncSource.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Parents / Allowance", "Salary / Stipend", "Freelance Tutoring", "Scholarship", "Other Income" }));
        incomeFormCard.add(cmbIncSource);

        lblIncPay.setText("Received Via:");
        incomeFormCard.add(lblIncPay);
        incomeFormCard.add(cmbIncPayment);

        lblIncDate.setText("Date (yyyy-MM-dd):");
        incomeFormCard.add(lblIncDate);
        incomeFormCard.add(txtIncDate);

        lblIncDesc.setText("Notes:");
        incomeFormCard.add(lblIncDesc);
        incomeFormCard.add(txtIncDesc);

        btnSaveIncome.setBackground(new java.awt.Color(16, 185, 129));
        btnSaveIncome.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSaveIncome.setForeground(new java.awt.Color(255, 255, 255));
        btnSaveIncome.setText("Save Income");
        btnSaveIncome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveIncomeActionPerformed(evt);
            }
        });
        incomeFormCard.add(btnSaveIncome);

        btnDeleteIncome.setBackground(new java.awt.Color(254, 226, 226));
        btnDeleteIncome.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDeleteIncome.setForeground(new java.awt.Color(153, 27, 27));
        btnDeleteIncome.setText("Delete Selected Income");
        btnDeleteIncome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteIncomeActionPerformed(evt);
            }
        });
        incomeFormCard.add(btnDeleteIncome);

        tabIncome.add(incomeFormCard, java.awt.BorderLayout.WEST);

        tblIncomes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Date", "Timing", "Source", "Method", "Amount (₹)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollIncomeTable.setViewportView(tblIncomes);

        tabIncome.add(scrollIncomeTable, java.awt.BorderLayout.CENTER);

        mainTabbedPane.addTab("Income", tabIncome);

        tabReports.setBackground(new java.awt.Color(248, 250, 252));
        tabReports.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));
        tabReports.setLayout(new java.awt.BorderLayout(0, 10));

        reportsTopBar.setBackground(new java.awt.Color(255, 255, 255));
        reportsTopBar.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14));
        reportsTopBar.setLayout(new java.awt.BorderLayout());

        lblReportsTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblReportsTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblReportsTitle.setText("Monthly & Category Expense Reports");
        reportsTopBar.add(lblReportsTitle, java.awt.BorderLayout.WEST);

        btnExportReport.setBackground(new java.awt.Color(79, 70, 229));
        btnExportReport.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnExportReport.setForeground(new java.awt.Color(255, 255, 255));
        btnExportReport.setText("Export Report");
        btnExportReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportReportActionPerformed(evt);
            }
        });
        reportsTopBar.add(btnExportReport, java.awt.BorderLayout.EAST);

        tabReports.add(reportsTopBar, java.awt.BorderLayout.NORTH);

        reportsGridPanel.setOpaque(false);
        reportsGridPanel.setLayout(new java.awt.GridLayout(2, 2, 14, 14));

        reportsPieHost.setBackground(new java.awt.Color(255, 255, 255));
        reportsPieHost.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        reportsPieHost.setLayout(new java.awt.BorderLayout());

        lblRepPie.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblRepPie.setText("Category-wise Pie Chart");
        reportsPieHost.add(lblRepPie, java.awt.BorderLayout.NORTH);

        reportsGridPanel.add(reportsPieHost);

        reportsBarHost.setBackground(new java.awt.Color(255, 255, 255));
        reportsBarHost.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        reportsBarHost.setLayout(new java.awt.BorderLayout());

        lblRepBar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblRepBar.setText("Monthly Spending Bar Chart");
        reportsBarHost.add(lblRepBar, java.awt.BorderLayout.NORTH);

        reportsGridPanel.add(reportsBarHost);

        tblReportCategory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Category", "Total Spent (₹)", "Share (%)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollRepCat.setViewportView(tblReportCategory);

        reportsGridPanel.add(scrollRepCat);

        tblReportMonth.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Month", "Expenses (₹)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollRepMonth.setViewportView(tblReportMonth);

        reportsGridPanel.add(scrollRepMonth);

        tabReports.add(reportsGridPanel, java.awt.BorderLayout.CENTER);

        mainTabbedPane.addTab("Reports & Charts", tabReports);

        tabInsights.setBackground(new java.awt.Color(248, 250, 252));
        tabInsights.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 18, 16, 18));
        tabInsights.setLayout(new java.awt.BorderLayout(0, 14));

        burnRateCard.setBackground(new java.awt.Color(255, 255, 255));
        burnRateCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));
        burnRateCard.setLayout(new java.awt.GridLayout(5, 1, 0, 6));

        lblBurnTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblBurnTitle.setForeground(new java.awt.Color(79, 70, 229));
        lblBurnTitle.setText("Month-End Burn Rate & Spending Forecaster");
        burnRateCard.add(lblBurnTitle);

        lblDailyBurn.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDailyBurn.setText("Daily Burn Rate: ₹ 0.00 / day");
        burnRateCard.add(lblDailyBurn);

        lblProjectedSpend.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblProjectedSpend.setForeground(new java.awt.Color(255, 107, 74));
        lblProjectedSpend.setText("Projected Month-End Spend: ₹ 0.00");
        burnRateCard.add(lblProjectedSpend);

        prgProjectedBudget.setStringPainted(true);
        burnRateCard.add(prgProjectedBudget);

        lblBurnWarning.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBurnWarning.setText("Analyzing spending trajectory...");
        burnRateCard.add(lblBurnWarning);

        tabInsights.add(burnRateCard, java.awt.BorderLayout.NORTH);

        nudgesCard.setBackground(new java.awt.Color(255, 255, 255));
        nudgesCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));
        nudgesCard.setLayout(new java.awt.BorderLayout(0, 8));

        lblNudgesTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblNudgesTitle.setText("Smart Nudges (This Week vs Last Week)");
        nudgesCard.add(lblNudgesTitle, java.awt.BorderLayout.NORTH);

        txtSmartNudges.setEditable(false);
        txtSmartNudges.setColumns(20);
        txtSmartNudges.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSmartNudges.setLineWrap(true);
        txtSmartNudges.setRows(8);
        txtSmartNudges.setWrapStyleWord(true);
        scrollNudges.setViewportView(txtSmartNudges);

        nudgesCard.add(scrollNudges, java.awt.BorderLayout.CENTER);

        tabInsights.add(nudgesCard, java.awt.BorderLayout.CENTER);

        mainTabbedPane.addTab("AI Insights & Forecast", tabInsights);

        tabRecurring.setBackground(new java.awt.Color(248, 250, 252));
        tabRecurring.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 18, 16, 18));
        tabRecurring.setLayout(new java.awt.BorderLayout(0, 10));

        lblRecurringSummary.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblRecurringSummary.setForeground(new java.awt.Color(79, 70, 229));
        lblRecurringSummary.setText("Detected Subscriptions & Recurring Monthly Bills");
        tabRecurring.add(lblRecurringSummary, java.awt.BorderLayout.NORTH);

        tblRecurringBills.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Bill / Subscription", "Category", "Amount (₹)", "Repeats", "Last Paid", "Next Est. Due", "Detection Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollRecurring.setViewportView(tblRecurringBills);

        tabRecurring.add(scrollRecurring, java.awt.BorderLayout.CENTER);

        mainTabbedPane.addTab("Recurring Bills", tabRecurring);

        tabSavingsGoals.setBackground(new java.awt.Color(248, 250, 252));
        tabSavingsGoals.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 18, 16, 18));
        tabSavingsGoals.setLayout(new java.awt.BorderLayout(0, 14));

        goalFormCard.setBackground(new java.awt.Color(255, 255, 255));
        goalFormCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14));
        goalFormCard.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 6));

        lblGoalName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblGoalName.setText("Goal Name:");
        goalFormCard.add(lblGoalName);

        txtGoalName.setColumns(16);
        goalFormCard.add(txtGoalName);

        lblGoalTarget.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblGoalTarget.setText("Target Amount (₹):");
        goalFormCard.add(lblGoalTarget);

        txtGoalTarget.setColumns(9);
        goalFormCard.add(txtGoalTarget);

        lblGoalSaved.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblGoalSaved.setText("Saved So Far (₹):");
        goalFormCard.add(lblGoalSaved);

        txtGoalSaved.setColumns(8);
        txtGoalSaved.setText("0");
        goalFormCard.add(txtGoalSaved);

        btnAddGoal.setBackground(new java.awt.Color(16, 185, 129));
        btnAddGoal.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddGoal.setForeground(new java.awt.Color(255, 255, 255));
        btnAddGoal.setText("Add Goal");
        btnAddGoal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddGoalActionPerformed(evt);
            }
        });
        goalFormCard.add(btnAddGoal);

        tabSavingsGoals.add(goalFormCard, java.awt.BorderLayout.NORTH);

        goalsListPanel.setBackground(new java.awt.Color(248, 250, 252));
        goalsListPanel.setLayout(new javax.swing.BoxLayout(goalsListPanel, javax.swing.BoxLayout.Y_AXIS));
        scrollGoalsList.setViewportView(goalsListPanel);

        tabSavingsGoals.add(scrollGoalsList, java.awt.BorderLayout.CENTER);

        mainTabbedPane.addTab("Savings Goals", tabSavingsGoals);

        centerShellPanel.add(mainTabbedPane, java.awt.BorderLayout.CENTER);

        getContentPane().add(centerShellPanel, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNavDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavDashboardActionPerformed
        mainTabbedPane.setSelectedIndex(0);
    }//GEN-LAST:event_btnNavDashboardActionPerformed

    private void btnNavAddExpenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavAddExpenseActionPerformed
        mainTabbedPane.setSelectedIndex(1);
    }//GEN-LAST:event_btnNavAddExpenseActionPerformed

    private void btnNavManageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavManageActionPerformed
        mainTabbedPane.setSelectedIndex(2);
    }//GEN-LAST:event_btnNavManageActionPerformed

    private void btnNavIncomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavIncomeActionPerformed
        mainTabbedPane.setSelectedIndex(3);
    }//GEN-LAST:event_btnNavIncomeActionPerformed

    private void btnNavReportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavReportsActionPerformed
        mainTabbedPane.setSelectedIndex(4);
    }//GEN-LAST:event_btnNavReportsActionPerformed

    private void btnNavInsightsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavInsightsActionPerformed
        mainTabbedPane.setSelectedIndex(5);
    }//GEN-LAST:event_btnNavInsightsActionPerformed

    private void btnNavRecurringActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavRecurringActionPerformed
        mainTabbedPane.setSelectedIndex(6);
    }//GEN-LAST:event_btnNavRecurringActionPerformed

    private void btnNavGoalsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavGoalsActionPerformed
        mainTabbedPane.setSelectedIndex(7);
    }//GEN-LAST:event_btnNavGoalsActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        int choice = JOptionPane.showConfirmDialog(this,
                "Sign out of SpendWise?", "Confirm Logout", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            SwingUtilities.invokeLater(() -> new Loginpage(userManager, expenseManager).setVisible(true));
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void txtQuickAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQuickAddActionPerformed
        handleNaturalLanguageQuickAdd();
    }//GEN-LAST:event_txtQuickAddActionPerformed

    private void btnQuickAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuickAddActionPerformed
        handleNaturalLanguageQuickAdd();
    }//GEN-LAST:event_btnQuickAddActionPerformed

    private void btnEnlargeWindowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnlargeWindowActionPerformed
        if ((getExtendedState() & JFrame.MAXIMIZED_BOTH) == JFrame.MAXIMIZED_BOTH) {
            setExtendedState(JFrame.NORMAL);
            btnEnlargeWindow.setText("Enlarge Window");
        } else {
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            btnEnlargeWindow.setText("Restore Size");
        }
    }//GEN-LAST:event_btnEnlargeWindowActionPerformed

    private void btnSetBudgetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetBudgetActionPerformed
        String input = JOptionPane.showInputDialog(this,
                "Enter Monthly Budget Limit (₹):",
                String.format("%.0f", budgetManager.getMonthlyBudget()));
        if (input != null && !input.trim().isEmpty()) {
            try {
                double val = Double.parseDouble(input.trim());
                if (val <= 0) throw new NumberFormatException();
                budgetManager.setMonthlyBudget(val);
                refreshAllData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid positive number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnSetBudgetActionPerformed

    private void btnSaveExpenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveExpenseActionPerformed
        try {
            double amount = Double.parseDouble(txtExpAmount.getText().trim());
            if (amount <= 0) throw new NumberFormatException();

            Category cat = (Category) cmbExpCategory.getSelectedItem();
            PaymentMethod pm = (PaymentMethod) cmbExpPayment.getSelectedItem();
            LocalDate date = LocalDate.parse(txtExpDate.getText().trim(), Expense.DATE_ISO_FORMATTER);
            LocalTime time = LocalTime.parse(txtExpTime.getText().trim(), Expense.TIME_24_FORMATTER);
            String desc = txtExpDesc.getText().trim();
            if (desc.isEmpty()) desc = cat != null ? cat.getDisplayName() : "Expense";

            Expense exp = new Expense(null, currentUser.getUsername(), amount, cat, pm, date, time, desc);
            expenseManager.addExpense(exp);
            resetExpenseFormDefaults();
            refreshAllData();
            JOptionPane.showMessageDialog(this,
                    "Expense saved to CSV (" + exp.getId() + ")!",
                    "Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid Amount, Date (yyyy-MM-dd), and Timing (HH:mm).",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnSaveExpenseActionPerformed

    private void btnClearExpenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearExpenseActionPerformed
        resetExpenseFormDefaults();
        txtOcrPreview.setText("Scanned OCR text and extracted amount will appear here...");
        lblScanStatus.setText("Upload a receipt photo (.png/.jpg) to auto-fill Total Amount, Date & Category.");
    }//GEN-LAST:event_btnClearExpenseActionPerformed

    private void btnScanReceiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnScanReceiptActionPerformed
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Receipt / Bill Image");
        chooser.setFileFilter(new FileNameExtensionFilter("Receipt Images (PNG, JPG, JPEG, BMP)", "png", "jpg", "jpeg", "bmp"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            runReceiptScanAsync(chooser.getSelectedFile());
        }
    }//GEN-LAST:event_btnScanReceiptActionPerformed

    private void btnDemoReceiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDemoReceiptActionPerformed
        try {
            File demoFile = new File("data" + File.separator + "demo_receipt.png");
            ReceiptScannerService.generateSampleReceiptImage(demoFile);
            runReceiptScanAsync(demoFile);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Could not create demo receipt: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnDemoReceiptActionPerformed

    private void btnApplyFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApplyFilterActionPerformed
        refreshManageTable();
    }//GEN-LAST:event_btnApplyFilterActionPerformed

    private void btnResetFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetFilterActionPerformed
        txtSearch.setText("");
        txtFromDate.setText("");
        txtToDate.setText("");
        txtMinAmount.setText("");
        txtMaxAmount.setText("");
        cmbFilterCategory.setSelectedIndex(0);
        cmbFilterPayment.setSelectedIndex(0);
        refreshManageTable();
    }//GEN-LAST:event_btnResetFilterActionPerformed

    private void btnEditExpenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditExpenseActionPerformed
        int row = tblManageExpenses.getSelectedRow();
        if (row < 0 || currentFilteredExpenses == null || row >= currentFilteredExpenses.size()) {
            JOptionPane.showMessageDialog(this, "Please select an expense row to edit.");
            return;
        }
        Expense selected = currentFilteredExpenses.get(row);
        String newAmtStr = JOptionPane.showInputDialog(this, "Update Amount (₹):", String.format("%.2f", selected.getAmount()));
        if (newAmtStr == null) return;
        String newDesc = JOptionPane.showInputDialog(this, "Update Description:", selected.getDescription());
        if (newDesc == null) return;
        try {
            double newAmt = Double.parseDouble(newAmtStr.trim());
            if (newAmt <= 0) throw new NumberFormatException();
            selected.setAmount(newAmt);
            selected.setDescription(newDesc.trim());
            expenseManager.updateExpense(selected);
            refreshAllData();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount entered.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditExpenseActionPerformed

    private void btnDeleteExpenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteExpenseActionPerformed
        int row = tblManageExpenses.getSelectedRow();
        if (row < 0 || currentFilteredExpenses == null || row >= currentFilteredExpenses.size()) {
            JOptionPane.showMessageDialog(this, "Please select an expense row to delete.");
            return;
        }
        Expense selected = currentFilteredExpenses.get(row);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete expense " + selected.getId() + " (" + UITheme.formatCurrency(selected.getAmount()) + ")?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            expenseManager.deleteExpense(selected.getId());
            refreshAllData();
        }
    }//GEN-LAST:event_btnDeleteExpenseActionPerformed

    private void btnSaveIncomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveIncomeActionPerformed
        try {
            double amount = Double.parseDouble(txtIncAmount.getText().trim());
            if (amount <= 0) throw new NumberFormatException();
            String source = (String) cmbIncSource.getSelectedItem();
            PaymentMethod pm = (PaymentMethod) cmbIncPayment.getSelectedItem();
            LocalDate date = LocalDate.parse(txtIncDate.getText().trim(), Expense.DATE_ISO_FORMATTER);
            String desc = txtIncDesc.getText().trim();

            Income inc = new Income(null, currentUser.getUsername(), amount, source, pm, date, LocalTime.now(), desc);
            expenseManager.addIncome(inc);
            txtIncAmount.setText("");
            txtIncDesc.setText("");
            refreshAllData();
            JOptionPane.showMessageDialog(this, "Income saved to CSV (" + inc.getId() + ")!", "Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid positive amount and date (yyyy-MM-dd).", "Validation Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnSaveIncomeActionPerformed

    private void btnDeleteIncomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteIncomeActionPerformed
        int row = tblIncomes.getSelectedRow();
        if (row < 0 || currentIncomes == null || row >= currentIncomes.size()) {
            JOptionPane.showMessageDialog(this, "Please select an income row to delete.");
            return;
        }
        Income selected = currentIncomes.get(row);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete income " + selected.getId() + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            expenseManager.deleteIncome(selected.getId());
            refreshAllData();
        }
    }//GEN-LAST:event_btnDeleteIncomeActionPerformed

    private void btnExportReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportReportActionPerformed
        String[] options = {"Excel / CSV (.csv)", "PDF Document (.pdf)"};
        int choice = JOptionPane.showOptionDialog(this,
                "Choose the format to export your monthly expenses report:",
                "Export Monthly Report",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);
        if (choice < 0) return;

        boolean asPdf = (choice == 1);
        int year = LocalDate.now().getYear();
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Monthly Expense Report");
        chooser.setSelectedFile(new File("Monthly_Expense_Report_" + year + (asPdf ? ".pdf" : ".csv")));
        if (asPdf) {
            chooser.setFileFilter(new FileNameExtensionFilter("PDF Documents (*.pdf)", "pdf"));
        } else {
            chooser.setFileFilter(new FileNameExtensionFilter("Excel CSV Files (*.csv)", "csv"));
        }

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File target = chooser.getSelectedFile();
            String ext = asPdf ? ".pdf" : ".csv";
            if (!target.getName().toLowerCase().endsWith(ext)) {
                target = new File(target.getAbsolutePath() + ext);
            }
            try {
                if (asPdf) {
                    ReportExporter.exportMonthlyReportToPdf(target, currentUser.getUsername(), year, expenseManager);
                } else {
                    ReportExporter.exportMonthlyReportToCsv(target, currentUser.getUsername(), year, expenseManager);
                }
                JOptionPane.showMessageDialog(this,
                        "Monthly Expense Report exported successfully!\nSaved to: " + target.getAbsolutePath(),
                        "Export Complete", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Failed to export report: " + ex.getMessage(),
                        "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnExportReportActionPerformed

    private void btnAddGoalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddGoalActionPerformed
        String name = txtGoalName.getText().trim();
        String targetStr = txtGoalTarget.getText().trim();
        String savedStr = txtGoalSaved.getText().trim();

        if (name.isEmpty() || targetStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Goal Name and Target Amount.");
            return;
        }
        try {
            double target = Double.parseDouble(targetStr);
            double saved = savedStr.isEmpty() ? 0.0 : Double.parseDouble(savedStr);
            if (target <= 0 || saved < 0) throw new NumberFormatException();

            SavingsGoal goal = new SavingsGoal(null, currentUser.getUsername(), name, target, saved);
            savingsGoalManager.addGoal(goal);
            txtGoalName.setText("");
            txtGoalTarget.setText("");
            txtGoalSaved.setText("0");
            refreshSavingsGoals();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric amounts.", "Validation Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnAddGoalActionPerformed

    // =========================================================================
    // FEATURE 1: NATURAL LANGUAGE "QUICK-ADD" HANDLER
    // =========================================================================

    private void handleNaturalLanguageQuickAdd() {
        String sentence = txtQuickAdd.getText().trim();
        try {
            NaturalLanguageParser.ParsedExpense parsed = NaturalLanguageParser.parse(sentence);
            Expense exp = new Expense(null, currentUser.getUsername(), parsed.amount,
                    parsed.category, parsed.paymentMethod, parsed.date, parsed.time, parsed.description);
            expenseManager.addExpense(exp);
            txtQuickAdd.setText("");
            lblQuickAddStatus.setForeground(new Color(5, 150, 105));
            lblQuickAddStatus.setText("Added " + UITheme.formatCurrency(exp.getAmount())
                    + " | " + exp.getCategory().getDisplayName()
                    + " | " + exp.getFormattedDate()
                    + " | \"" + exp.getDescription() + "\"");
            refreshAllData();
        } catch (IllegalArgumentException ex) {
            lblQuickAddStatus.setForeground(new Color(220, 38, 38));
            lblQuickAddStatus.setText("Quick-Add: " + ex.getMessage());
        }
    }

    // =========================================================================
    // FEATURE 2: OFFLINE RECEIPT SCANNER (OCR) HANDLER
    // =========================================================================

    private void runReceiptScanAsync(File file) {
        lblScanStatus.setText("Scanning receipt image (" + file.getName() + ")...");
        btnScanReceipt.setEnabled(false);
        btnDemoReceipt.setEnabled(false);

        SwingWorker<ReceiptScannerService.ScanResult, Void> worker = new SwingWorker<>() {
            @Override
            protected ReceiptScannerService.ScanResult doInBackground() throws Exception {
                return ReceiptScannerService.scanReceiptImage(file);
            }

            @Override
            protected void done() {
                btnScanReceipt.setEnabled(true);
                btnDemoReceipt.setEnabled(true);
                try {
                    ReceiptScannerService.ScanResult res = get();
                    txtExpAmount.setText(String.format(java.util.Locale.US, "%.2f", Math.max(0.0, res.detectedAmount)));
                    cmbExpCategory.setSelectedItem(res.detectedCategory);
                    txtExpDate.setText(res.detectedDate.format(Expense.DATE_ISO_FORMATTER));
                    txtExpDesc.setText(res.detectedDescription);

                    txtOcrPreview.setText("=== SCANNED FILE: " + file.getName() + " ===\n"
                            + "OCR Engine: " + res.detectedLanguageInfo + "\n\n"
                            + res.rawText + "\n\n"
                            + "-----------------------------------\n"
                            + "Auto-Detected Total   : " + UITheme.formatCurrency(res.detectedAmount) + "\n"
                            + "Auto-Detected Category: " + res.detectedCategory.getDisplayName() + "\n"
                            + "Auto-Detected Date    : " + res.detectedDate);
                    lblScanStatus.setText("Receipt scanned! Review auto-filled fields on the left and click Add Expense.");
                } catch (Exception ex) {
                    lblScanStatus.setText("Scan failed: " + ex.getMessage());
                }
            }
        };
        worker.execute();
    }

    // =========================================================================
    // DATA REFRESH & SAVINGS GOALS + AI INSIGHTS
    // =========================================================================

    private void refreshAllData() {
        String user = currentUser.getUsername();

        double totalInc = expenseManager.getTotalIncome(user);
        double totalExp = expenseManager.getTotalExpenses(user);
        double balance = totalInc - totalExp;
        double monthExp = expenseManager.getCurrentMonthExpenses(user);

        lblKpiIncomeVal.setText("  " + UITheme.formatCurrency(totalInc));
        lblKpiExpVal.setText("  " + UITheme.formatCurrency(totalExp));
        lblKpiBalVal.setText("  " + UITheme.formatCurrency(balance));
        lblKpiBalVal.setForeground(balance >= 0 ? new Color(29, 78, 216) : new Color(220, 38, 38));
        lblKpiMonthVal.setText("  " + UITheme.formatCurrency(monthExp));

        // Budget Bar
        double pct = budgetManager.getBudgetPercentageUsed(monthExp);
        prgBudget.setValue((int) Math.min(100, Math.round(pct)));
        prgBudget.setString(String.format("%.1f%% of %s target", pct, UITheme.formatCurrency(budgetManager.getMonthlyBudget())));
        prgBudget.setForeground(pct >= 100 ? new Color(239, 68, 68) : (pct >= 80 ? new Color(245, 158, 11) : new Color(16, 185, 129)));
        lblBudgetStatus.setText(budgetManager.getBudgetStatus(monthExp)
                + " | Remaining: " + UITheme.formatCurrency(budgetManager.getRemainingBudget(monthExp)));

        // Recent Expenses Table
        DefaultTableModel recentModel = (DefaultTableModel) tblRecentExpenses.getModel();
        recentModel.setRowCount(0);
        List<Expense> allExp = expenseManager.getUserExpenses(user);
        for (int i = 0; i < Math.min(8, allExp.size()); i++) {
            Expense e = allExp.get(i);
            recentModel.addRow(new Object[]{
                e.getFormattedDateTime(), e.getCategory().getDisplayName(),
                e.getPaymentMethod().getDisplayName(), UITheme.formatCurrency(e.getAmount())
            });
        }

        // Charts & Reports
        Map<Category, Double> catTotals = expenseManager.getCategoryTotals(user);
        dashboardPieChart.setData(catTotals);
        reportsPieChart.setData(catTotals);

        int currentYear = LocalDate.now().getYear();
        Map<String, Double> monthlyTotals = expenseManager.getMonthlyTotals(user, currentYear);
        reportsBarChart.setData(monthlyTotals, currentYear);

        DefaultTableModel repCatModel = (DefaultTableModel) tblReportCategory.getModel();
        repCatModel.setRowCount(0);
        for (Map.Entry<Category, Double> entry : catTotals.entrySet()) {
            if (entry.getValue() > 0) {
                double share = totalExp > 0 ? (entry.getValue() / totalExp) * 100.0 : 0.0;
                repCatModel.addRow(new Object[]{
                    entry.getKey().getDisplayName(),
                    UITheme.formatCurrency(entry.getValue()),
                    String.format("%.1f%%", share)
                });
            }
        }

        DefaultTableModel repMonthModel = (DefaultTableModel) tblReportMonth.getModel();
        repMonthModel.setRowCount(0);
        for (Map.Entry<String, Double> entry : monthlyTotals.entrySet()) {
            if (entry.getValue() > 0) {
                repMonthModel.addRow(new Object[]{entry.getKey(), UITheme.formatCurrency(entry.getValue())});
            }
        }

        refreshManageTable();
        refreshIncomeTable();
        refreshInsightsAndRecurring();
        refreshSavingsGoals();
    }

    private void refreshManageTable() {
        String q = txtSearch.getText();
        String catStr = (String) cmbFilterCategory.getSelectedItem();
        Category cat = (catStr != null && !catStr.equals("All Categories")) ? Category.fromString(catStr) : null;
        String payStr = (String) cmbFilterPayment.getSelectedItem();
        PaymentMethod pm = (payStr != null && !payStr.equals("All Payments")) ? PaymentMethod.fromString(payStr) : null;

        LocalDate fromDate = null;
        LocalDate toDate = null;
        Double minAmt = null;
        Double maxAmt = null;

        try {
            String fStr = txtFromDate.getText().trim();
            if (!fStr.isEmpty()) fromDate = LocalDate.parse(fStr, Expense.DATE_ISO_FORMATTER);
            String tStr = txtToDate.getText().trim();
            if (!tStr.isEmpty()) toDate = LocalDate.parse(tStr, Expense.DATE_ISO_FORMATTER);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter dates in yyyy-MM-dd format (e.g. 2026-12-01).", "Invalid Date", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String minStr = txtMinAmount.getText().trim();
            if (!minStr.isEmpty()) minAmt = Double.parseDouble(minStr);
            String maxStr = txtMaxAmount.getText().trim();
            if (!maxStr.isEmpty()) maxAmt = Double.parseDouble(maxStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Min/Max amount must be valid numbers.", "Invalid Amount", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Expense> baseFiltered = expenseManager.searchAndFilter(currentUser.getUsername(), q, cat, pm, fromDate, toDate);
        currentFilteredExpenses = new java.util.ArrayList<>();
        for (Expense e : baseFiltered) {
            if (minAmt != null && e.getAmount() < minAmt) continue;
            if (maxAmt != null && e.getAmount() > maxAmt) continue;
            currentFilteredExpenses.add(e);
        }

        DefaultTableModel model = (DefaultTableModel) tblManageExpenses.getModel();
        model.setRowCount(0);
        double sum = 0;
        for (Expense e : currentFilteredExpenses) {
            sum += e.getAmount();
            model.addRow(new Object[]{
                e.getId(), e.getFormattedDate(), e.getFormattedTime(),
                e.getCategory().getDisplayName(), e.getPaymentMethod().getDisplayName(),
                e.getDescription(), UITheme.formatCurrency(e.getAmount())
            });
        }
        lblManageSummary.setText("Showing " + currentFilteredExpenses.size() + " records | Total: " + UITheme.formatCurrency(sum));
    }

    private void refreshIncomeTable() {
        currentIncomes = expenseManager.getUserIncomes(currentUser.getUsername());
        DefaultTableModel model = (DefaultTableModel) tblIncomes.getModel();
        model.setRowCount(0);
        for (Income i : currentIncomes) {
            model.addRow(new Object[]{
                i.getId(), i.getFormattedDate(), i.getFormattedTime(),
                i.getSource(), i.getPaymentMethod().getDisplayName(),
                UITheme.formatCurrency(i.getAmount())
            });
        }
    }

    private void refreshInsightsAndRecurring() {
        String user = currentUser.getUsername();

        // 1. Month-End Burn Rate
        InsightsEngine.BurnRateForecast forecast = InsightsEngine.calculateBurnRate(user, expenseManager, budgetManager);
        lblDailyBurn.setText(String.format("Daily Burn Rate (Day %d of %d): %s / day",
                forecast.dayOfMonth, forecast.totalDaysInMonth, UITheme.formatCurrency(forecast.dailyBurnRate)));
        lblProjectedSpend.setText("Projected Month-End Spend: " + UITheme.formatCurrency(forecast.projectedMonthEndSpend)
                + "  (Budget: " + UITheme.formatCurrency(forecast.monthlyBudget) + ")");

        int projPct = forecast.monthlyBudget > 0
                ? (int) Math.min(100, Math.round((forecast.projectedMonthEndSpend / forecast.monthlyBudget) * 100)) : 0;
        prgProjectedBudget.setValue(projPct);
        prgProjectedBudget.setString(projPct + "% of monthly budget projected");
        prgProjectedBudget.setForeground(forecast.overBudgetWarning ? new Color(239, 68, 68) : new Color(16, 185, 129));
        lblBurnWarning.setForeground(forecast.overBudgetWarning ? new Color(220, 38, 38) : new Color(5, 150, 105));
        lblBurnWarning.setText(forecast.summaryText);

        // 2. Smart Nudges (This Week vs Last Week)
        List<String> nudges = InsightsEngine.generateSmartNudges(user, expenseManager);
        StringBuilder sb = new StringBuilder();
        for (String n : nudges) {
            sb.append(n).append("\n\n");
        }
        txtSmartNudges.setText(sb.toString().trim());
        txtSmartNudges.setCaretPosition(0);

        // 3. Recurring Bills Detector
        List<InsightsEngine.RecurringBill> recurring = InsightsEngine.detectRecurringBills(user, expenseManager);
        DefaultTableModel recModel = (DefaultTableModel) tblRecurringBills.getModel();
        recModel.setRowCount(0);
        double recurringMonthlyTotal = 0;
        for (InsightsEngine.RecurringBill rb : recurring) {
            recurringMonthlyTotal += rb.amount;
            recModel.addRow(new Object[]{
                rb.title, rb.category.getDisplayName(),
                UITheme.formatCurrency(rb.amount), rb.occurrences + "x",
                rb.lastPaidDate.format(Expense.DATE_DISPLAY_FORMATTER),
                rb.estimatedNextDate.format(Expense.DATE_DISPLAY_FORMATTER),
                rb.frequencyLabel
            });
        }
        lblRecurringSummary.setText("Detected " + recurring.size()
                + " Subscriptions / Recurring Bills  |  Est. Monthly Commitment: "
                + UITheme.formatCurrency(recurringMonthlyTotal));
    }

    private void refreshSavingsGoals() {
        goalsListPanel.removeAll();
        List<SavingsGoal> userGoals = savingsGoalManager.getUserGoals(currentUser.getUsername());

        for (SavingsGoal g : userGoals) {
            JPanel card = new JPanel(new BorderLayout(12, 8));
            card.setBackground(Color.WHITE);
            card.setBorder(new CompoundBorder(
                    new LineBorder(new Color(226, 232, 240), 1, true),
                    new EmptyBorder(12, 16, 12, 16)));
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));

            JPanel topRow = new JPanel(new BorderLayout());
            topRow.setOpaque(false);
            JLabel nameLbl = new JLabel(g.getGoalName());
            nameLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
            nameLbl.setForeground(new Color(15, 23, 42));

            JLabel amtLbl = new JLabel(UITheme.formatCurrency(g.getSavedAmount())
                    + "  /  " + UITheme.formatCurrency(g.getTargetAmount()));
            amtLbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
            amtLbl.setForeground(new Color(5, 150, 105));
            topRow.add(nameLbl, BorderLayout.WEST);
            topRow.add(amtLbl, BorderLayout.EAST);

            JProgressBar bar = new JProgressBar(0, 100);
            int pct = g.getProgressPercent();
            bar.setValue(pct);
            bar.setStringPainted(true);
            bar.setString(pct + "% Completed");
            bar.setPreferredSize(new Dimension(200, 22));
            bar.setForeground(pct >= 100 ? new Color(16, 185, 129) : new Color(79, 70, 229));

            JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
            actionRow.setOpaque(false);

            JButton addBtn = new JButton("+ Add Savings");
            addBtn.setUI(new BasicButtonUI());
            addBtn.setOpaque(true);
            addBtn.setBackground(new Color(79, 70, 229));
            addBtn.setForeground(Color.WHITE);
            addBtn.setFont(new Font("Segoe UI", Font.BOLD, 11));
            addBtn.setBorder(new EmptyBorder(6, 12, 6, 12));
            addBtn.addActionListener(e -> {
                String amtStr = JOptionPane.showInputDialog(this, "Add savings toward \"" + g.getGoalName() + "\" (₹):");
                if (amtStr != null && !amtStr.trim().isEmpty()) {
                    try {
                        double addAmt = Double.parseDouble(amtStr.trim());
                        if (addAmt <= 0) throw new NumberFormatException();
                        savingsGoalManager.addSavingsToGoal(g.getId(), addAmt);
                        refreshSavingsGoals();
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Enter a valid positive amount.");
                    }
                }
            });

            JButton delBtn = new JButton("Delete");
            delBtn.setUI(new BasicButtonUI());
            delBtn.setOpaque(true);
            delBtn.setBackground(new Color(254, 226, 226));
            delBtn.setForeground(new Color(153, 27, 27));
            delBtn.setFont(new Font("Segoe UI", Font.BOLD, 11));
            delBtn.setBorder(new EmptyBorder(6, 12, 6, 12));
            delBtn.addActionListener(e -> {
                savingsGoalManager.deleteGoal(g.getId());
                refreshSavingsGoals();
            });

            actionRow.add(addBtn);
            actionRow.add(delBtn);

            card.add(topRow, BorderLayout.NORTH);
            card.add(bar, BorderLayout.CENTER);
            card.add(actionRow, BorderLayout.EAST);

            goalsListPanel.add(card);
            goalsListPanel.add(Box.createVerticalStrut(10));
        }
        goalsListPanel.revalidate();
        goalsListPanel.repaint();
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        java.awt.EventQueue.invokeLater(() -> new MainAppFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel addFormCard;
    private javax.swing.JButton btnAddGoal;
    private javax.swing.JButton btnApplyFilter;
    private javax.swing.JButton btnClearExpense;
    private javax.swing.JButton btnDeleteExpense;
    private javax.swing.JButton btnDeleteIncome;
    private javax.swing.JButton btnDemoReceipt;
    private javax.swing.JButton btnEditExpense;
    private javax.swing.JButton btnEnlargeWindow;
    private javax.swing.JButton btnExportReport;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnNavAddExpense;
    private javax.swing.JButton btnNavDashboard;
    private javax.swing.JButton btnNavGoals;
    private javax.swing.JButton btnNavIncome;
    private javax.swing.JButton btnNavInsights;
    private javax.swing.JButton btnNavManage;
    private javax.swing.JButton btnNavRecurring;
    private javax.swing.JButton btnNavReports;
    private javax.swing.JButton btnQuickAdd;
    private javax.swing.JButton btnResetFilter;
    private javax.swing.JButton btnSaveExpense;
    private javax.swing.JButton btnSaveIncome;
    private javax.swing.JButton btnScanReceipt;
    private javax.swing.JButton btnSetBudget;
    private javax.swing.JPanel budgetCardPanel;
    private javax.swing.JPanel burnRateCard;
    private javax.swing.JPanel cardBalance;
    private javax.swing.JPanel cardExpense;
    private javax.swing.JPanel cardIncome;
    private javax.swing.JPanel cardMonthly;
    private javax.swing.JPanel centerShellPanel;
    private javax.swing.JComboBox<Category> cmbExpCategory;
    private javax.swing.JComboBox<PaymentMethod> cmbExpPayment;
    private javax.swing.JComboBox<String> cmbFilterCategory;
    private javax.swing.JComboBox<String> cmbFilterPayment;
    private javax.swing.JComboBox<PaymentMethod> cmbIncPayment;
    private javax.swing.JComboBox<String> cmbIncSource;
    private javax.swing.JPanel dashBottomSplit;
    private javax.swing.JPanel dashTopSection;
    private javax.swing.JPanel dashboardPieHost;
    private javax.swing.JPanel filterRow1;
    private javax.swing.JPanel filterRow2;
    private javax.swing.JPanel goalFormCard;
    private javax.swing.JPanel goalsListPanel;
    private javax.swing.JPanel incomeFormCard;
    private javax.swing.JPanel kpiGridPanel;
    private javax.swing.JLabel lblAddExpTitle;
    private javax.swing.JLabel lblAmt;
    private javax.swing.JLabel lblBrand;
    private javax.swing.JLabel lblBudgetHeader;
    private javax.swing.JLabel lblBudgetStatus;
    private javax.swing.JLabel lblBurnTitle;
    private javax.swing.JLabel lblBurnWarning;
    private javax.swing.JLabel lblCat;
    private javax.swing.JLabel lblCatFilter;
    private javax.swing.JLabel lblDailyBurn;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblDesc;
    private javax.swing.JLabel lblFromDate;
    private javax.swing.JLabel lblGoalName;
    private javax.swing.JLabel lblGoalSaved;
    private javax.swing.JLabel lblGoalTarget;
    private javax.swing.JLabel lblIncAmt;
    private javax.swing.JLabel lblIncDate;
    private javax.swing.JLabel lblIncDesc;
    private javax.swing.JLabel lblIncHeading;
    private javax.swing.JLabel lblIncPay;
    private javax.swing.JLabel lblIncSrc;
    private javax.swing.JLabel lblKpiBalSub;
    private javax.swing.JLabel lblKpiBalTitle;
    private javax.swing.JLabel lblKpiBalVal;
    private javax.swing.JLabel lblKpiExpSub;
    private javax.swing.JLabel lblKpiExpTitle;
    private javax.swing.JLabel lblKpiExpVal;
    private javax.swing.JLabel lblKpiIncomeSub;
    private javax.swing.JLabel lblKpiIncomeTitle;
    private javax.swing.JLabel lblKpiIncomeVal;
    private javax.swing.JLabel lblKpiMonthSub;
    private javax.swing.JLabel lblKpiMonthTitle;
    private javax.swing.JLabel lblKpiMonthVal;
    private javax.swing.JLabel lblManageSummary;
    private javax.swing.JLabel lblMaxAmt;
    private javax.swing.JLabel lblMinAmt;
    private javax.swing.JLabel lblNudgesTitle;
    private javax.swing.JLabel lblPay;
    private javax.swing.JLabel lblPayFilter;
    private javax.swing.JLabel lblPieHeader;
    private javax.swing.JLabel lblProjectedSpend;
    private javax.swing.JLabel lblQuickAdd;
    private javax.swing.JLabel lblQuickAddStatus;
    private javax.swing.JLabel lblRecentHeader;
    private javax.swing.JLabel lblRecurringSummary;
    private javax.swing.JLabel lblRepBar;
    private javax.swing.JLabel lblRepPie;
    private javax.swing.JLabel lblReportsTitle;
    private javax.swing.JLabel lblScanStatus;
    private javax.swing.JLabel lblScanTitle;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblTime;
    private javax.swing.JLabel lblToDate;
    private javax.swing.JLabel lblUserHandle;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JTabbedPane mainTabbedPane;
    private javax.swing.JPanel manageActionsBar;
    private javax.swing.JPanel manageBtnGroup;
    private javax.swing.JPanel manageFilterBar;
    private javax.swing.JPanel nudgesCard;
    private javax.swing.JProgressBar prgBudget;
    private javax.swing.JProgressBar prgProjectedBudget;
    private javax.swing.JPanel quickAddBarPanel;
    private javax.swing.JPanel quickAddButtonsPanel;
    private javax.swing.JPanel receiptScannerCard;
    private javax.swing.JPanel recentTableCard;
    private javax.swing.JPanel reportsBarHost;
    private javax.swing.JPanel reportsGridPanel;
    private javax.swing.JPanel reportsPieHost;
    private javax.swing.JPanel reportsTopBar;
    private javax.swing.JPanel scannerBtnRow;
    private javax.swing.JPanel scannerTopBox;
    private javax.swing.JScrollPane scrollAddExpense;
    private javax.swing.JScrollPane scrollDashboard;
    private javax.swing.JScrollPane scrollGoalsList;
    private javax.swing.JScrollPane scrollIncomeTable;
    private javax.swing.JScrollPane scrollManageTable;
    private javax.swing.JScrollPane scrollNudges;
    private javax.swing.JScrollPane scrollOcrPreview;
    private javax.swing.JScrollPane scrollRecentTable;
    private javax.swing.JScrollPane scrollRecurring;
    private javax.swing.JScrollPane scrollRepCat;
    private javax.swing.JScrollPane scrollRepMonth;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JPanel tabAddExpense;
    private javax.swing.JPanel tabDashboard;
    private javax.swing.JPanel tabIncome;
    private javax.swing.JPanel tabInsights;
    private javax.swing.JPanel tabManageExpenses;
    private javax.swing.JPanel tabRecurring;
    private javax.swing.JPanel tabReports;
    private javax.swing.JPanel tabSavingsGoals;
    private javax.swing.JTable tblIncomes;
    private javax.swing.JTable tblManageExpenses;
    private javax.swing.JTable tblRecentExpenses;
    private javax.swing.JTable tblRecurringBills;
    private javax.swing.JTable tblReportCategory;
    private javax.swing.JTable tblReportMonth;
    private javax.swing.JTextField txtExpAmount;
    private javax.swing.JTextField txtExpDate;
    private javax.swing.JTextField txtExpDesc;
    private javax.swing.JTextField txtExpTime;
    private javax.swing.JTextField txtFromDate;
    private javax.swing.JTextField txtGoalName;
    private javax.swing.JTextField txtGoalSaved;
    private javax.swing.JTextField txtGoalTarget;
    private javax.swing.JTextField txtIncAmount;
    private javax.swing.JTextField txtIncDate;
    private javax.swing.JTextField txtIncDesc;
    private javax.swing.JTextField txtMaxAmount;
    private javax.swing.JTextField txtMinAmount;
    private javax.swing.JTextArea txtOcrPreview;
    private javax.swing.JTextField txtQuickAdd;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextArea txtSmartNudges;
    private javax.swing.JTextField txtToDate;
    private javax.swing.JPanel userCardPanel;
    // End of variables declaration//GEN-END:variables
}
