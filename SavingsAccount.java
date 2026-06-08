import java.time.LocalDateTime;

class SavingsAccount extends BankAccount {
    private double interestRate;
    private LocalDateTime nextInterestTime;
    private final double MINIMUM_BALANCE = 500.0;
    private final int INTEREST_INTERVAL_MINUTES = 3;

    public SavingsAccount(String name, double initialDeposit, double interestRate, int pin) {
        super(name, initialDeposit, pin);
        this.interestRate = interestRate;
        this.nextInterestTime = LocalDateTime.now().plusMinutes(INTEREST_INTERVAL_MINUTES);
    }

    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= MINIMUM_BALANCE) {
            balance -= amount;
            addTransaction("Withdrawn from Savings Account: " + amount + " TK");
            System.out.println("\n" + amount + " TK withdraw from Savings Account.");
        } else {
            System.out.println("\nTransaction Failed! Minimum balance of " + MINIMUM_BALANCE + " TK must be maintained.");
        }
    }

    protected boolean canTrasfer(double amount) {
        return amount > 0 && (balance - amount) >= MINIMUM_BALANCE;
    }

    public void applyAutoInterest() {
        LocalDateTime now = LocalDateTime.now();
        if (!now.isBefore(nextInterestTime)) {
            double interest = balance * (interestRate / 100);
            balance += interest;
            addTransaction("Interest added: " + interest + " TK at " + interestRate + "%");
            nextInterestTime = now.plusMinutes(INTEREST_INTERVAL_MINUTES);
            System.out.println("Interest of " + interest + " TK added at " + interestRate + "%.");
        }
    }

    public void displayBalance() {
        System.out.print("\n[Savings Account]");
        super.displayBalance();
        System.out.println("Next interest time: " + nextInterestTime);
    }
}