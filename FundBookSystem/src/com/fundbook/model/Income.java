package com.fundbook.model;

public class Income extends Transaction {
    public Income(double amount, String description) {
        super(amount, description);
    }

    @Override
    public String getCategoryType() { return "INCOME"; }

    @Override
    public double getSignedAmount() { return amount; }
}