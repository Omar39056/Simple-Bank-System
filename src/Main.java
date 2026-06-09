import java.util.ArrayList;
import java.util.List;
import Models.*;
import Accounts.*;
public class Main {
    public static void main(String[] args) {
        BankSystem bank = new BankSystem();
        Customer omar = new Customer("Omar");
        BankAccount acc1 = new SavingsAccount("ACC-001", 2000.0);
        BankAccount acc2 = new CurrentAccount("ACC-002", 1000.0);

        omar.addAccount(acc1);
        omar.addAccount(acc2);

        bank.registerAccount(acc1);
        bank.registerAccount(acc2);

        System.out.println("=== Bank System Simulation ===");
        System.out.println("Initial Account 1: [" + acc1.getAccountNumber() + " | Balance: " + acc1.getBalance() + " EGP]");
        System.out.println("Initial Account 2: [" + acc2.getAccountNumber() + " | Balance: " + acc2.getBalance() + " EGP]\n");

        try {
            acc1.deposit(500);
            System.out.println("Deposit 500 EGP → Balance: " + acc1.getBalance() + " EGP");
        } catch (Exception e) { System.out.println(e.getMessage()); }

        try {
            acc1.withdraw(2100);
        } catch (Exception e) {
            System.out.println("Withdraw 2100 EGP → " + e.getMessage());
        }

        try {
            acc1.withdraw(1500);
            System.out.println("Withdraw 1500 EGP → Balance: " + acc1.getBalance() + " EGP");
        } catch (Exception e) { System.out.println(e.getMessage()); }

        try {
            bank.transfer("ACC-001", "ACC-002", 600);
        } catch (Exception e) {
            System.out.println("Transfer 600 EGP to ACC-002 → " + e.getMessage() + " (Insufficient funds)");
        }

        System.out.println();

        acc1.printStatement();
    }
}