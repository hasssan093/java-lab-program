package transaction;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** A single transaction entry. */
public class TransactionRecord {
    private final String type;
    private final double amount;
    private final double balanceAfter;
    private final String timestamp;

    public TransactionRecord(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public double getBalanceAfter() { return balanceAfter; }
    public String getTimestamp() { return timestamp; }
}
