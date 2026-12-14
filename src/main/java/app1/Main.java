package app1;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    static void main() {
        Transaction apple = new Transaction(
                TransactionType.OUTGOING,
                "Apple from Walmart",
                "Food",
                "Healthy Food Regiment",
                LocalDate.of(2026, 5, 15),
                BigDecimal.valueOf(2.99)
                );

        System.out.printf("Transaction: %s\nItem Description: %s\nCategory: %s\nNote: %s\nTime: %s\nAmount: %.2f",
                apple.getType(), apple.getDescription(), apple.getCategory(), apple.getNote(), apple.getDate(), apple.getAmount());
    }
}
