import java.util.Scanner;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankingService service = new BankingService();

        service.addAccount(new BankAccount(
                "SB1001", "Deeksha",
                new BigDecimal("100000")));

        service.addAccount(new BankAccount(
                "SB1002", "Rakib",
                new BigDecimal("50000")));

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     SMART BANKING SYSTEM");
            System.out.println("================================");

            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            String account;
            BigDecimal amount;

            switch (choice) {

                case 1:
                    System.out.print("Account Number: ");
                    account = sc.next();

                    System.out.print("Enter Amount: ");
                    amount = sc.nextBigDecimal();

                    service.deposit(account, amount);
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    account = sc.next();

                    System.out.print("Enter Amount: ");
                    amount = sc.nextBigDecimal();

                    service.withdraw(account, amount);
                    break;

                case 3:
                    System.out.print("Sender Account: ");
                    String sender = sc.next();

                    System.out.print("Receiver Account: ");
                    String receiver = sc.next();

                    System.out.print("Enter Amount: ");
                    amount = sc.nextBigDecimal();

                    service.transfer(sender, receiver, amount);
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    account = sc.next();

                    service.checkBalance(account);
                    break;

                case 5:
                    service.showTransactions();
                    break;

                case 6:
                    System.out.println("Thank you for using Smart Banking!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}