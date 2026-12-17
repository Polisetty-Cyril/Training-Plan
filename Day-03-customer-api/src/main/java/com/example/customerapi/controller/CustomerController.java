package com.example.customerapi.controller;

import com.example.customerapi.dto.CustomerRequest;
import com.example.customerapi.dto.CustomerRespone;
import com.example.customerapi.model.Customer;
import com.example.customerapi.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.net.URI;

@RestController
@RequestMapping("/api/customers")

public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerRespone> create(@Valid @RequestBody CustomerRequest request){
        CustomerRespone created = service.create(request);
        return ResponseEntity.created(URI.create("/api/customers/" + created.id())).body(created);
    }

    @GetMapping
    public List<CustomerRespone> list(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public CustomerRespone get(@PathVariable("id") Long id){
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public CustomerRespone update(@PathVariable("id") Long id, @Valid @RequestBody CustomerRequest request){
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id){
        service.delete(id);
    }
}
