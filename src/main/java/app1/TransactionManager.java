package app1;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TransactionManager {
    private List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public BigDecimal getBalance() {
        BigDecimal balance = BigDecimal.ZERO;
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.INCOMING) {
                balance = transaction.getAmount().add(balance);
            } else {
                balance = balance.subtract(transaction.getAmount());
            }
        }
        return balance;
    }
}
