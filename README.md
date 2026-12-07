# Personal Expense Tracker (SpendWise)

A database-free, offline-first Java Swing desktop application built in **Apache NetBeans IDE** to track daily expenses, income, budgets, and savings goals in Indian Rupees (`₹`), stored cleanly in flat CSV/text files.

## Key Features
- **Multi-User Login & Security Recovery:** Login, New Account registration, and Forgot Password recovery via `data/users.csv`.
- **Natural Language Quick-Add Bar:** Type sentences like `"Paid 450 for pizza yesterday"` or `"200 uber today"` to auto-log expenses.
- **Multi-Language Offline Receipt Scanner (OCR):** Upload PNG/JPG/BMP receipt photos (English & regional Indian bills such as Kannada/Hindi) to extract Total Amount, Date, and Category automatically.
- **Live Dashboard & Custom Java 2D Charts:** Real-time KPI cards, Category Spending Donut/Pie Chart, Monthly Spending Bar Chart, and exact Date + Timing (`HH:mm`) history.
- **AI Insights & Forecast:** Month-End Burn Rate Forecaster, Week-over-Week Smart Nudges, and Recurring Subscriptions Detector.
- **Savings Goals & Report Export:** Track goal progress bars (`data/goals.csv`) and export reports to **PDF** or **Excel (CSV)**.

## How to Run
- **Option 1 (Windows):** Double-click `run.bat` (or run `compile.bat` then `run.bat`).
- **Option 2 (NetBeans IDE):** Open the project folder in **Apache NetBeans IDE** and click **Run Project (F6)**.

## Project Report
See [Personal_Expense_Tracker_Report.pdf](Personal_Expense_Tracker_Report.pdf) for full documentation, system diagrams, and screenshots.
