package Accounts;
public class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 500.0;

    public SavingsAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance, "Savings");
        if (initialBalance < MIN_BALANCE) {
            throw new IllegalArgumentException("Initial balance for Savings Account cannot be less than " + MIN_BALANCE + " EGP");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (balance - amount < MIN_BALANCE) {
            throw new IllegalStateException("Error: Cannot go below minimum balance (" + MIN_BALANCE + " EGP).");
        }
        balance -= amount;
        addTransaction("Withdrawal", amount);
    }
}