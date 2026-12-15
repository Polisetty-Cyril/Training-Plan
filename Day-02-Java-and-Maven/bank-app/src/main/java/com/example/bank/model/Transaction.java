package com.example.bank.model;

public record Transaction(String customerId, TransactionType type, double amount) {
    public Transaction {
        if (customerId == null || customerId.isBlank())
            throw new IllegalArgumentException("Customer id is required");
        if (type == null)
            throw new IllegalArgumentException("Transaction type is required");
        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be greater than 0");
    }
}
