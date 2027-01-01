package com.saviour.financetracker.service;

import com.saviour.financetracker.model.*;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.*;

public class TransactionManager {
    private long nextId = 1;
    private List<Transaction> transactions = new ArrayList<>();

    /**
     * Adds a transaction to the system and sets its ID number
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

    public boolean editTransaction(long id, Transaction update) {
        Optional<Transaction> found = findById(id);
        if (found.isPresent()) {
            Transaction existing = found.get();
            existing.setAmount(update.getAmount());
            existing.setCategory(update.getCategory());
            existing.setDate(update.getDate());
            existing.setNote(update.getNote());
            existing.setType(update.getType());
            existing.setDescription(update.getDescription());
            return true;
        }
        return false;
    }

    public Map<String, BigDecimal> getSpendingByCategory(){
        Map<String, BigDecimal> spending = new HashMap<>();
        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.OUTGOING) {
                BigDecimal current = spending.getOrDefault(transaction.getCategory(), BigDecimal.ZERO);
                spending.put(transaction.getCategory(), current.add(transaction.getAmount()));
            }
        }
        return spending;
    }

    public BigDecimal getTotal(TransactionType type){
        BigDecimal total = BigDecimal.ZERO;
        for (Transaction transaction : transactions) {
            if (transaction.getType() == type) {
                total = total.add(transaction.getAmount());
            }
        }
        return total;
    }

    public BigDecimal getTotal(TransactionType type, YearMonth month){
        BigDecimal total = BigDecimal.ZERO;
        for (Transaction transaction : transactions) {
            if ((transaction.getType() == type) && (YearMonth.from(transaction.getDate()).equals(month))) {
                total = total.add(transaction.getAmount());
            }
        }
        return total;
    }

    public BigDecimal getBalance() {
        return getTotal(TransactionType.INCOMING).subtract(getTotal(TransactionType.OUTGOING));
    }

    public BigDecimal getBalance(YearMonth month){
        return getTotal(TransactionType.INCOMING, month).subtract(getTotal(TransactionType.OUTGOING, month));
    }

}
