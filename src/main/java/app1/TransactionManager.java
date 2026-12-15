package app1;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Remember to change the income and expense methods to make a general calculate method
 * And also change the @getBalance method to just do total income - total expenses
 */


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

    public BigDecimal getTotalIncome() {
        BigDecimal totalIncome = BigDecimal.ZERO;
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.INCOMING) {
                totalIncome = totalIncome.add(transaction.getAmount());
            }
        }
        return totalIncome;
    }

    public BigDecimal getTotalExpenses() {
        BigDecimal totalExpenses = BigDecimal.ZERO;
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.OUTGOING) {
                totalExpenses = totalExpenses.add(transaction.getAmount());
            }
        }
        return totalExpenses;
    }
}
