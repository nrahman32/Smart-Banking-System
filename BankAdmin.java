import java.util.*;

class BankAdmin {
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount account) {
        accounts.add(account);
        System.out.println("\nAccount successfully added to the system.");
        System.out.println("Your Account Number is: " + account.getAccountNumber());
    }

    public BankAccount login(int accountNumber, int pin) {
        BankAccount account = findAccount(accountNumber);
        if (account != null && account.verifyPin(pin)) {
            account.applyAutoInterest();
            return account;
        }
        return null;
    }

    public BankAccount findAccount(int accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }

    public void showAllAccounts() {
        System.out.println("\n--- All Registered Accounts ---");
        
        if (accounts.isEmpty()) {
            System.out.println("No account found.");
            return;
        }

        for (BankAccount acc : accounts) {
            acc.displayBalance();
        }
    }

    public void showBankReport() {
        System.out.println("\n--- Bank Report ---");
        System.out.println("Total Acoounts: " + accounts.size());
        System.out.println("Total Bank Balance: " + getTotalBankBalance() + "TK");
    }

    public double getTotalBankBalance() {
        double total = 0;
        for (BankAccount acc : accounts) {
            total += acc.getBalance();
        }
        return total;
    }
}