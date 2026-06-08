import java.util.*;

public class BankingApp {
    private static BankAdmin admin = new BankAdmin();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("--- Welcome to Smart Bank System ---");

        while(running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Admin Panel");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    CreateAccount();
                    break;
                case 2:
                    loginAccount();
                    break;
                case 3:
                    adminPanel();
                    break;
                case 4:
                    running = false;
                    System.out.println("\nThank you for using Smart Bank!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Try again.");

            }
        }
        sc.close();
    }

    private static void CreateAccount() {
        System.out.println("1. Savings Account | 2. Current Account");
        System.out.print("Choose Account type: ");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double initialAmount = sc.nextDouble();

        System.out.print("Set a 4-digit PIN: ");
        int userPin = sc.nextInt();

        BankAccount account;
        if (type == 1) {
            account = new SavingsAccount(name, initialAmount, 5.0, userPin);
            System.out.println("\nSavings Account created successfully.");
        } else if (type == 2) {
            account = new CurrentAccount(name, initialAmount, userPin);
            System.out.println("\nCurrent Account created successfully.");
        } else {
            System.out.println("\nInvalid account type.");
            return;
        }

        admin.addAccount(account);
    }

    private static void loginAccount() {
        System.out.print("\nEnter Account Number: ");
        int accountNumber = sc.nextInt();

        System.out.print("Enter 4-digit PIN: ");
        int pin = sc.nextInt();

        BankAccount account = admin.login(accountNumber, pin);
        if (account == null) {
            System.out.println("\nWrong account number or PIN. Access denied.");
            return;
        }

        System.out.println("\nLogin successful. Welcome, " + account.getAccountHolder() + "!");
        accountMenu(account);
    }

    private static void accountMenu(BankAccount account) {
        boolean loggedIn = true;

        while(loggedIn) {
            account.applyAutoInterest();

            System.out.println("\n--- Account Menu ---");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Transfer Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Mini Statement");
            System.out.println("7. Logout");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("\nEnter amount to deposit: ");
                    double dAmount = sc.nextDouble();
                    account.deposit(dAmount);
                    break;
                case 2:
                    System.out.print("\nEnter amount to withdraw: ");
                    double wAmount = sc.nextDouble();
                    account.withdraw(wAmount);
                    break;
                case 3:
                    transferMoney(account);
                    break;
                case 4:
                    account.displayBalance();
                    break;
                case 5:
                    account.showTransactionHistory();
                    break;
                case 6:
                    account.showMiniStatement();
                    break;
                case 7:
                    loggedIn = false;
                    System.out.println("\nLogged out successfully.");
                    break;
                default:
                    System.out.println("\nInvalid choice. Try again.");
            }
        }
    }

    private static void transferMoney(BankAccount sender) {
        System.out.print("\nEnter receiver account number: ");
        int receiverAccountNumber = sc.nextInt();

        BankAccount receiver = admin.findAccount(receiverAccountNumber);
        if (receiver == null) {
            System.out.println("\nReceiver account not found.");
            return;
        }

        if (receiver.getAccountNumber() == sender.getAccountNumber()) {
            System.out.println("\nYou cannot transfer money to your own account.");
            return;
        }

        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();
        sender.transferTo(receiver, amount);
    }

    private static void adminPanel() {
        boolean adminRunning = true;

        while(adminRunning) {
            System.out.println("\n--- Admin Panel ---");
            System.out.println("1. Show All Accounts");
            System.out.println("2. Show Bank Report");
            System.out.println("3. Search Account");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    admin.showAllAccounts();
                    break;
                case 2:
                    admin.showBankReport();
                    break;
                case 3:
                    System.out.print("\nEnter account number: ");
                    int accountNumber = sc.nextInt();
                    BankAccount account = admin.findAccount(accountNumber);
                    if (account != null) {
                        account.displayBalance();
                        account.showMiniStatement();
                    } else {
                        System.out.println("\nAccount not found.");
                    }
                    break;
                case 4:
                    adminRunning = false;
                    break;
                default:
                    System.out.println("\nInvalid choice. Try again.");
            }
        }
    }
}     