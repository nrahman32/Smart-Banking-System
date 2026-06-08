# Smart Bank System 🏦

A comprehensive, console-based Banking Application built using **Core Java**. The system implements Object-Oriented Programming (OOP) principles to simulate real-world banking operations, featuring automated interest calculation for savings and overdraft limits for current accounts.

## 🚀 Features

### 👤 User Operations
- **Account Creation:** Support for two distinct account types (Savings and Current).
- **Secure Login:** Access accounts safely using a unique Account Number and a 4-digit security PIN.
- **Deposit & Withdrawal:** Smooth balance updates with real-time validation checks.
- **Fund Transfer:** Secure peer-to-peer money transfers between registered accounts.
- **Mini Statement & History:** View the last 5 transactions or a complete detailed statement history with timestamps.

### 🏢 Admin Capabilities
- **View All Accounts:** Monitor all registered users and their current balances.
- **Bank System Report:** View total active accounts and the cumulative funds held within the entire bank.
- **Search Account:** Look up specific accounts instantly to view balances and dynamic mini-statements.

### ⚙️ Account Specifications
- **Savings Account:** Requires a minimum balance of 500 TK. Features an automated interest calculation simulation.
- **Current Account:** Includes an Overdraft Limit of 20,000 TK, allowing transactions even with a negative balance.

---

## 📂 Project Structure

```text
├── BankingApp.java        # Main entry point with interactive menus
├── BankAdmin.java         # Administrative control and account database management
├── BankAccount.java       # Abstract base class defining fundamental account attributes
├── SavingsAccount.java    # Child class handling savings features and interests
└── CurrentAccount.java    # Child class enforcing overdraft structures
