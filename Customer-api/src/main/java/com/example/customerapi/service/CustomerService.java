package com.example.customerapi.service;

import com.example.customerapi.dto.CustomerRequest;
import com.example.customerapi.dto.CustomerResponse;
import com.example.customerapi.dto.PageResponse;
import com.example.customerapi.exception.CustomerNotFoundException;
import com.example.customerapi.model.Customer;
import com.example.customerapi.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository){
        this.repository = repository;
    }

    public CustomerResponse create(CustomerRequest request){
        Customer customer = new Customer(null, request.name(), request.email(), request.phone());
        return CustomerResponse.from(repository.save(customer));
    }

    public List<CustomerResponse> findAll(){
        return repository.findAll().stream().map(CustomerResponse::from).toList();
    }

    public CustomerResponse findById(Long id){
        return repository.findById(id).map(CustomerResponse::from).orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public CustomerResponse update(Long id, CustomerRequest request){
        findById(id);
        Customer customer = new Customer(id, request.name(), request.email(), request.phone());
        return CustomerResponse.from(repository.save(customer));
    }

    public void delete(Long id){
        if(!repository.deleteById(id)){
            throw new CustomerNotFoundException(id);
        }
    }

    public PageResponse<CustomerResponse> search(String name, String email, String phone, int page, int size){
        List<Customer> matches = repository.findAll().stream()
                .filter(c -> matchesText(c.name(), name))
                .filter(c -> matchesText(c.email(), email))
                .filter(c -> matchesText(c.phone(), phone))
                .sorted(Comparator.comparing(Customer::id))
                .toList();

        long total = matches.size();
        int from = (int) Math.min((long) page * size, total);
        int to = (int) Math.min((long) from + size, total);

        List<CustomerResponse> content = matches.subList(from, to).stream()
                .map(CustomerResponse :: from)
                .toList();

        int totalPages = (int) Math.ceil((double) total / size);
        return new PageResponse<>(content, page, size, total, totalPages);
    }

    private boolean matchesText(String value, String filter){
        return filter == null || filter.isBlank() || value.toLowerCase().contains(filter.trim().toLowerCase());
    }
}
