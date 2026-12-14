import java.util.*;
import java.math.BigDecimal;

public class BankingService {

    private HashMap<String, BankAccount> accounts =
            new HashMap<>();

    private ArrayList<Transaction> transactions =
            new ArrayList<>();

    public void addAccount(BankAccount account) {

        if (accounts.containsKey(account.getAccountNumber())) {
            System.out.println("Account already exists!");
            return;
        }

        accounts.put(account.getAccountNumber(), account);
        System.out.println("Account created successfully!");
    }

    public void deposit(String accountNumber, BigDecimal amount) {

        BankAccount account = accounts.get(accountNumber);

        if (account == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid account or amount!");
            return;
        }

        if (FraudDetection.checkFraud(amount)) {
            transactions.add(new Transaction(
                    "DEPOSIT", "-", accountNumber,
                    amount, "FLAGGED"));
            return;
        }

        account.deposit(amount);

        transactions.add(new Transaction(
                "DEPOSIT", "-", accountNumber,
                amount, "SUCCESS"));

        System.out.println("Deposit successful!");
    }

    public void withdraw(String accountNumber, BigDecimal amount) {

        BankAccount account = accounts.get(accountNumber);

        if (account == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid account or amount!");
            return;
        }

        if (account.getBalance().compareTo(amount) < 0) {
            System.out.println("Insufficient balance!");
            return;
        }

        if (FraudDetection.checkFraud(amount)) {
            transactions.add(new Transaction(
                    "WITHDRAWAL", accountNumber, "-",
                    amount, "FLAGGED"));
            return;
        }

        account.withdraw(amount);

        transactions.add(new Transaction(
                "WITHDRAWAL", accountNumber, "-",
                amount, "SUCCESS"));

        System.out.println("Withdrawal successful!");
    }

    public void transfer(String sender, String receiver,
                         BigDecimal amount) {

        BankAccount source = accounts.get(sender);
        BankAccount destination = accounts.get(receiver);

        if (source == null || destination == null ||
                sender.equals(receiver) ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            System.out.println("Invalid transfer details!");
            return;
        }

        if (source.getBalance().compareTo(amount) < 0) {
            System.out.println("Insufficient balance!");
            return;
        }

        if (FraudDetection.checkFraud(amount)) {
            transactions.add(new Transaction(
                    "TRANSFER", sender, receiver,
                    amount, "FLAGGED"));
            return;
        }

        source.withdraw(amount);
        destination.deposit(amount);

        transactions.add(new Transaction(
                "TRANSFER", sender, receiver,
                amount, "SUCCESS"));

        System.out.println("Transfer successful!");
    }

    public void checkBalance(String accountNumber) {

        BankAccount account = accounts.get(accountNumber);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Account Holder: " +
                account.getAccountHolder());

        System.out.println("Available Balance: Rs. " +
                account.getBalance());
    }

    public void showTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }
}