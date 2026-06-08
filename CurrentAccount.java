class CurrentAccount extends BankAccount {
    private final double OVERDRAFT_LIMIT = 20000.0;

    public CurrentAccount(String name, double initialDeposit, int pin) {
        super(name, initialDeposit, pin);
    }

    public void withdraw(double amount) {
        if (amount > 0 && (balance + OVERDRAFT_LIMIT) >= amount) {
            balance -= amount;
            addTransaction("Withdrawn from Current Account: " + amount + " TK");
            System.out.println("\n" + amount + " TK withdraw from Current Account.");

            if (balance < 0) {
                System.out.println("Warning: You are using Overdraft. Current Balance: " + balance + " TK");
            }
        } else {
            System.out.println("\nTransaction Failed! Overdraft limit exceeded");
        }
    }

    protected boolean canTrasfer(double amount) {
        return amount > 0 && (balance + OVERDRAFT_LIMIT) >= amount;
    }

    public void displayBalance() {
        System.out.print("\n[Current Account]");
        super.displayBalance();
        System.out.println("Overdraft Limit: " + OVERDRAFT_LIMIT + " TK");
    }
}