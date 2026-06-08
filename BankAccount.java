import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

abstract class BankAccount {
    private static int nextAccountNumber = 1001;

    private final int accountNumber;
    private String accountHolder;
    protected double balance;
    private int pin;
    private ArrayList<String> transactions = new ArrayList();

    public BankAccount(String name, double initialDeposit, int pin) {
        this.accountNumber = nextAccountNumber++;
        this.accountHolder = name;
        this.balance = initialDeposit;
        this.pin = pin;
        addTransaction("Account created with initial deposit " + initialDeposit + " TK");
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public boolean verifyPin(int inputPin) {
        return this.pin == inputPin;
    }

    protected void addTransaction(String message) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        transactions.add(time + " - " + message);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            addTransaction("Deposited: " + amount + " TK");
            System.out.println("\n" + amount + " TK deposited successfully.");
        } else {
            System.out.println("\nInvalid deposit amount.");
        }
    }

    public boolean transferTo(BankAccount receiver, double amount) {
        if (receiver == null) {
            System.out.println("\nReceiver account not found.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("\nInvalid transfer amount.");
            return false;
        }

        if (canTrasfer(amount)) {
            balance -= amount;
            receiver.balance += amount;
            addTransaction("Transferred " + amount + " TK to A/C " + receiver.getAccountNumber());
            receiver.addTransaction("Received " + amount + " TK from A/C " + this.accountNumber);
            System.out.println("\nTransfer successfully.");
            return true;
        }
        System.out.println("\nTransfer failed. Insufficient balance or account limit issue.");
        return false;
    }

    public void showTransactionHistory() {
        System.out.println("\n--- Transaction History for A/C " + accountNumber + " ---");
        if (transactions.isEmpty()) {
            System.out.println("No Transaction Found.");
            return;
        }

        for (String transaction : transactions) {
            System.out.println("transaction");
        }
    }

    public void showMiniStatement() {
        System.out.println("\n--- Mini Statement for A/C " + accountNumber + " ---");
        if (transactions.isEmpty()) {
            System.out.println("No Transaction Found.");
            return;
        }

        int start = Math.max(0, transactions.size() - 5);
        for (int i = start; i < transactions.size(); ++i) {
            System.out.println(transactions.get(i));
        }
    }

    public void displayBalance() {
        System.out.println("\nAccount No: " + accountNumber + " | Account Holder : " + accountHolder + " | Balance: " + balance + " TK");
    }

    public void applyAutoInterest() {

    }

    public abstract void withdraw(double amount);
    protected abstract boolean canTrasfer(double amount);
}