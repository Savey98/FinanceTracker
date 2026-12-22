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

    /**
     * Adds a transaction to the system and sets it's ID number
     * @param transaction The transaction to be added
     */
    public void addTransaction(Transaction transaction) {
        transaction.setId(nextId++);
        transactions.add(transaction);
    }

    /**
     * Deletes a transaction from the system
     * @param id The ID of the transaction to be deleted
     * @return True if transaction deleted, false otherwise
     */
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

    /**
     * Find Transactions using their ID number
     * @param id The ID number of the transaction to be found
     * @return A transaction if found or an empty box if not
     */
    public Optional<Transaction> findById(long id) {
        for (Transaction transaction : transactions) {
            if (transaction.getId() == id) {
                return Optional.of(transaction);
            }
        }
        return Optional.empty();
    }

    public boolean editTransaction(long id, Transaction transaction) {
        Optional<Transaction> found = findById(id);
        if (found.isPresent()) {
            Transaction existing = found.get();
            existing.setAmount(transaction.getAmount());
            existing.setCategory(transaction.getCategory());
            existing.setDate(transaction.getDate());
            existing.setNote(transaction.getNote());
            existing.setType(transaction.getType());
            existing.setDescription(transaction.getDescription());
            return true;
        }
        return false;
    }

}
