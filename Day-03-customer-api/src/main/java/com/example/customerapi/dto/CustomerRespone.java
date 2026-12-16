package com.example.customerapi.dto;

import com.example.customerapi.model.Customer;

public record CustomerRespone(Long id, String name, String email, String phone) {
    public static CustomerRespone from (Customer c){
        return new CustomerRespone(c.id(), c.name(), c.email(), c.phone());
    }
}
