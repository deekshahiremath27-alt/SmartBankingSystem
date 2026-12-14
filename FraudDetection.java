import java.math.BigDecimal;

public class FraudDetection {

    private static final BigDecimal LIMIT =
            new BigDecimal("50000");

    public static boolean checkFraud(BigDecimal amount) {

        if (amount.compareTo(LIMIT) > 0) {

            System.out.println("\n FRAUD ALERT!");
            System.out.println("Suspicious transaction detected.");
            System.out.println("Reason: Transaction exceeds Rs. 50,000.");

            return true;
        }

        return false;
    }
}