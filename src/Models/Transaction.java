package Models;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String type;
    private final double amount;
    private final LocalDateTime dateTime;
    private final double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
        this.balanceAfter = balanceAfter;
    }

    public String String() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String sign = (type.equalsIgnoreCase("Deposit") || type.contains("Received")) ? "+" : "-";
        return "[" + dateTime.format(formatter) + "] " + type + " " + sign + amount + " EGP | Balance: " + balanceAfter + " EGP";
    }
}