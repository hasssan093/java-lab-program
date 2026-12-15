package transaction;

import java.util.ArrayList;
import java.util.List;

/** Account with deposit and withdrawal; records every transaction. */
public class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<TransactionRecord> history = new ArrayList<>();

    public Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
        history.add(new TransactionRecord("OPENING", openingBalance, balance));
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        history.add(new TransactionRecord("DEPOSIT", amount, balance));
        System.out.println("Deposited " + amount + ". Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance! Withdrawal of " + amount + " failed.");
            history.add(new TransactionRecord("FAILED WITHDRAWAL", amount, balance));
            return;
        }
        balance -= amount;
        history.add(new TransactionRecord("WITHDRAWAL", amount, balance));
        System.out.println("Withdrew " + amount + ". Balance: " + balance);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public List<TransactionRecord> getHistory() { return history; }
}
