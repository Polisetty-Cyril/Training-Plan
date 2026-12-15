package com.example.bank.model;

public record Customer(String id, String name, String email) {
    public Customer {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("Customer id is required");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Customer name is required");
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Valid email is required");
    }
}
