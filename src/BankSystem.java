import java.util.HashMap;
import java.util.Map;
import Models.*;
import Accounts.*;
public class BankSystem {
    private final Map<String, BankAccount> allAccounts = new HashMap<>();
    public void registerAccount(BankAccount account) {
        allAccounts.put(account.getAccountNumber(), account);
    }

    public BankAccount findAccount(String accountNumber) {
        if (!allAccounts.containsKey(accountNumber)) {
            throw new IllegalArgumentException("Error: Account number " + accountNumber + " does not exist.");
        }
        return allAccounts.get(accountNumber);
    }

    public void transfer(String sourceAccNum, String destAccNum, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero.");
        }

        BankAccount source = findAccount(sourceAccNum);
        BankAccount destination = findAccount(destAccNum);

        if (source == destination) {
            throw new IllegalArgumentException("Error: Cannot transfer to the same account.");
        }

        source.withdraw(amount);
        source.addTransaction("Transfer to " + destAccNum, amount);

        destination.deposit(amount);
        destination.addTransaction("Transfer Received from " + sourceAccNum, amount);

        System.out.println("Transfer of " + amount + " EGP completed successfully.");
    }
}