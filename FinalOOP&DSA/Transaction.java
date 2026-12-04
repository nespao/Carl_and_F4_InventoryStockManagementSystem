import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String transactionId;
    private final String productId;
    private final String productName;
    private final String type;
    private final int quantity;
    private final LocalDateTime dateTime;

    public Transaction(
        String transactionId,
        String productId,
        String productName,
        String type,
        int quantity
    ) {
        if (transactionId == null || transactionId.trim().isEmpty()) {
            throw new IllegalArgumentException("Transaction ID cannot be empty.");
        }
        if (productId == null || productId.trim().isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be empty.");
        }
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        if (type == null ||
                (!type.trim().equalsIgnoreCase("STOCK IN") &&
                 !type.trim().equalsIgnoreCase("STOCK OUT"))) {
            throw new IllegalArgumentException("Invalid transaction type.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Transaction quantity must be greater than zero.");
        }

        this.transactionId = transactionId.trim();
        this.productId = productId.trim();
        this.productName = productName.trim();
        this.type = type.trim().toUpperCase();
        this.quantity = quantity;
        this.dateTime = LocalDateTime.now();
    }

    public void displayTransaction() {
        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        System.out.println("----------------------------------------");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Transaction Type: " + type);
        System.out.println("Quantity: " + quantity);
        System.out.println("Date: " + dateTime.format(formatter));
        System.out.println("----------------------------------------");
    }
}
