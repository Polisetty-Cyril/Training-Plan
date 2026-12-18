package com.example.customerapi.dto;

import com.example.customerapi.model.Customer;

public record CustomerResponse(Long id, String name, String email, String phone) {
    public static CustomerResponse from (Customer c){
        return new CustomerResponse(c.id(), c.name(), c.email(), c.phone());
    }
}
