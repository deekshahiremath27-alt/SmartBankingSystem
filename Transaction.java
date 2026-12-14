import java.time.LocalDateTime;
import java.util.UUID;
import java.math.BigDecimal;

public class Transaction {

    private String transactionId;
    private String type;
    private String sender;
    private String receiver;
    private BigDecimal amount;
    private LocalDateTime dateTime;
    private String status;

    public Transaction(String type, String sender,
                       String receiver, BigDecimal amount,
                       String status) {

        this.transactionId = UUID.randomUUID().toString();
        this.type = type;
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
        this.status = status;
    }

    public void displayTransaction() {

        System.out.println("\nTransaction ID: " + transactionId);
        System.out.println("Type: " + type);
        System.out.println("Sender: " + sender);
        System.out.println("Receiver: " + receiver);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Date: " + dateTime);
        System.out.println("Status: " + status);
        System.out.println("--------------------------------");
    }
}