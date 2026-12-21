package app1;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Remember to change the income and expense methods to make a general calculate method
 * And also change the @getBalance method to just do total income - total expenses
 */


public class TransactionManager {
    private long nextId = 1;
    private List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction transaction) {
        transaction.setId(nextId++);
        transactions.add(transaction);
    }

    public boolean deleteTransaction(long id){
        return transactions.removeIf(t -> t.getId() == id);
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

    public Optional<Transaction> findById(long id) {
        for (Transaction transaction : transactions) {
            if (transaction.getId() == id) {
                return Optional.of(transaction);
            }
        }
        return Optional.empty();
    }



}
