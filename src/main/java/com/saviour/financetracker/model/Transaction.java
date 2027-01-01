package com.saviour.financetracker.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private TransactionType type;
    private String description, category, note;
    private LocalDate date;
    private BigDecimal amount;
    private long id;

    public Transaction(TransactionType type, String description, String category, String note, LocalDate date, BigDecimal amount) {
        this.description = description;
        this.category = category;
        this.date = date;
        this.amount = amount;
        this.note = note;
        this.type = type;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return String.format("#%d | %s | %s | %s | %.2f | %s | %s", getId(), getType(), getDescription(), getCategory(), getAmount(), getNote(), getDate());
    }
}
