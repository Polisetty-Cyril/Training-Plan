package com.example.customerapi.repository;

import com.example.customerapi.model.Customer;

import java.util.List;
import java.util.Optional;


public interface CustomerRepository {
    Customer save(Customer customer);
    Optional<Customer> findById(Long id);
    List<Customer> findAll();
    boolean deleteById(Long id);
}
