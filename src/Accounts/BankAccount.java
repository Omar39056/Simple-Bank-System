package Accounts;
import java.util.ArrayList;
import java.util.List;
import Models.*;
import Accounts.*;
public abstract class BankAccount {
    private final String accountNumber;
    protected double balance;
    private final String accountType;
    private final List<Transaction> statement;

    public BankAccount(String accountNumber, double initialBalance, String accountType) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.accountType = accountType;
        this.statement = new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        addTransaction("Deposit", amount);
    }

    public abstract void withdraw(double amount);
    public void addTransaction(String type, double amount) {
        statement.add(new Transaction(type, amount, this.balance));
    }

    public void printStatement() {
        System.out.println("--- Statement for " + accountNumber + " (" + accountType + ") ---");
        if (statement.isEmpty()) {
            System.out.println("No transactions recorded yet.");
        } else {
            for (Transaction t : statement) {
                System.out.println(t);
            }
        }
    }

     public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }
}