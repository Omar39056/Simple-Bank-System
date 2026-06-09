package Models;
import java.util.ArrayList;
import java.util.List;
import Accounts.*;
public class Customer {
    private final String name;
    private final List<BankAccount> accounts;

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public String getName() { return name; }
    public List<BankAccount> getAccounts() { return accounts; }
}