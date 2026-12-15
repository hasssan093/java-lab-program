import transaction.Account;
import reports.TransactionReport;

/*
 * Program 4: Transaction and Reports Packages for Account Management
 *            with Deposit, Withdrawal and Transaction Report Generation
 *
 * Compile:  javac -d out transaction/*.java reports/*.java AccountManagementDemo.java
 * Run:      java -cp out AccountManagementDemo
 */
public class AccountManagementDemo {
    public static void main(String[] args) {
        Account acc = new Account("SB1001", "Hamdan", 5000);
        acc.deposit(2500);
        acc.withdraw(1200);
        acc.withdraw(10000);   // fails: insufficient balance
        acc.deposit(-50);      // invalid
        acc.deposit(800);
        TransactionReport.generate(acc);
    }
}
