package Accounts;
public class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = -1000.0;

    public CurrentAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance, "Current");
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (balance - amount < OVERDRAFT_LIMIT) {
            throw new IllegalStateException("Error: Cannot exceed overdraft limit (" + OVERDRAFT_LIMIT + " EGP).");
        }
        balance -= amount;
        addTransaction("Withdrawal", amount);
    }
}