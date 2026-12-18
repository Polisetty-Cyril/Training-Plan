package com.example.customerapi.repository;

import com.example.customerapi.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryCustomerRepository implements CustomerRepository {
    private final Map<Long, Customer> store = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong();

    @Override
    public Customer save(Customer customer){
        Long id = customer.id() != null ? customer.id() : nextId.incrementAndGet();
        Customer saved = new Customer(id, customer.name(), customer.email(), customer.phone());
        store.put(id, saved);
        return saved;

    }

    @Override
    public Optional<Customer> findById(Long id){
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Customer> findAll(){
        return new ArrayList<>(store.values());
    }

    @Override
    public boolean deleteById(Long id){
        return store.remove(id) != null;
    }
}
