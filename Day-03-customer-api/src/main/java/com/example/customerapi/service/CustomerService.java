package com.example.customerapi.service;

import com.example.customerapi.dto.CustomerRequest;
import com.example.customerapi.dto.CustomerRespone;
import com.example.customerapi.exception.CustomerNotFoundException;
import com.example.customerapi.model.Customer;
import com.example.customerapi.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository){
        this.repository = repository;
    }

    public CustomerRespone create(CustomerRequest request){
        Customer customer = new Customer(null, request.name(), request.email(), request.phone());
        return CustomerRespone.from(repository.save(customer));
    }

    public List<CustomerRespone> findAll(){
        return repository.findAll().stream().map(CustomerRespone::from).toList();
    }

    public CustomerRespone findById(Long id){
        return repository.findById(id).map(CustomerRespone::from).orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public CustomerRespone update(Long id, CustomerRequest request){
        findById(id);
        Customer customer = new Customer(id, request.name(), request.email(), request.phone());
        return CustomerRespone.from(repository.save(customer));
    }

    public void delete(Long id){
        if(!repository.deleteById(id)){
            throw new CustomerNotFoundException(id);
        }
    }
}
