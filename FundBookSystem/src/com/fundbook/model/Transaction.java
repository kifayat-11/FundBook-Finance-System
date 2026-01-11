package com.fundbook.model;

import java.time.LocalDate;

public abstract class Transaction {
    protected double amount;
    protected String description;
    protected LocalDate date;

    public Transaction(double amount, String description) {
        this.amount = amount;
        this.description = description;
        this.date = LocalDate.now();
    }

    public abstract String getCategoryType();
    public abstract double getSignedAmount();

    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public LocalDate getDate() { return date; }
}