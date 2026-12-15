package com.example.bank;

import com.example.bank.model.Customer;
import com.example.bank.repository.InMemoryCustomerRepository;
import com.example.bank.repository.Repository;

public class Main {
    public static void main(String[] args) {
        Repository<Customer, String> repo = new InMemoryCustomerRepository();

        repo.save(new Customer("C1", "Asha", "asha@mail.com"));
        repo.save(new Customer("C2", "Ravi", "ravi@mail.com"));

        System.out.println(repo.findById("C1"));
        System.out.println(repo.findById("C99"));
        System.out.println(repo.findAll());
        System.out.println(repo.findById("C2").map(Customer::name).orElse("none"));
    }
}