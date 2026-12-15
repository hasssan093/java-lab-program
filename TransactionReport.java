package reports;

import transaction.Account;
import transaction.TransactionRecord;

/** Generates a statement/report for an Account. */
public class TransactionReport {
    public static void generate(Account acc) {
        System.out.println("\n================ TRANSACTION REPORT ================");
        System.out.println("Account No : " + acc.getAccountNumber());
        System.out.println("Holder     : " + acc.getHolderName());
        System.out.println("----------------------------------------------------");
        System.out.printf("%-20s %-20s %12s %12s%n", "Date/Time", "Type", "Amount", "Balance");
        System.out.println("----------------------------------------------------");
        double totalDeposits = 0, totalWithdrawals = 0;
        for (TransactionRecord t : acc.getHistory()) {
            System.out.printf("%-20s %-20s %12.2f %12.2f%n",
                    t.getTimestamp(), t.getType(), t.getAmount(), t.getBalanceAfter());
            if (t.getType().equals("DEPOSIT")) totalDeposits += t.getAmount();
            if (t.getType().equals("WITHDRAWAL")) totalWithdrawals += t.getAmount();
        }
        System.out.println("----------------------------------------------------");
        System.out.println("Total Deposits    : " + totalDeposits);
        System.out.println("Total Withdrawals : " + totalWithdrawals);
        System.out.println("Closing Balance   : " + acc.getBalance());
        System.out.println("====================================================");
    }
}
