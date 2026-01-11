package com.fundbook.model;

public class Expense extends Transaction {
    private String category;

    public Expense(double amount, String description, String category) {
        super(amount, description);
        this.category = category;
    }

    @Override
    public String getCategoryType() { return category + " EXPENSE"; }

    @Override
    public double getSignedAmount() { return -amount; }
}