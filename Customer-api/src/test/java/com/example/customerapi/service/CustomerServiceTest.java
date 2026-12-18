package com.example.customerapi.service;

import com.example.customerapi.dto.CustomerRequest;
import com.example.customerapi.dto.CustomerResponse;
import com.example.customerapi.exception.CustomerNotFoundException;
import com.example.customerapi.repository.InMemoryCustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private CustomerService service;

    @BeforeEach
    void setUp() {
        // a fresh, empty service before every test; no Spring needed
        service = new CustomerService(new InMemoryCustomerRepository());
    }

    @Test
    void createAssignsAnId() {
        CustomerResponse created = service.create(new CustomerRequest("Asha", "asha@example.com", "999"));
        assertNotNull(created.id());
        assertEquals("Asha", created.name());
    }

    @Test
    void findByIdReturnsTheCustomer() {
        CustomerResponse created = service.create(new CustomerRequest("Asha", "asha@example.com", "999"));
        assertEquals("Asha", service.findById(created.id()).name());
    }

    @Test
    void findByIdThrowsWhenMissing() {
        assertThrows(CustomerNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void updateChangesTheName() {
        CustomerResponse created = service.create(new CustomerRequest("Asha", "asha@example.com", "999"));
        service.update(created.id(), new CustomerRequest("Asha Rao", "asha@example.com", "999"));
        assertEquals("Asha Rao", service.findById(created.id()).name());
    }

    @Test
    void updateThrowsWhenMissing() {
        assertThrows(CustomerNotFoundException.class,
                () -> service.update(99L, new CustomerRequest("X", "x@example.com", "1")));
    }

    @Test
    void deleteRemovesTheCustomer() {
        CustomerResponse created = service.create(new CustomerRequest("Asha", "asha@example.com", "999"));
        service.delete(created.id());
        assertThrows(CustomerNotFoundException.class, () -> service.findById(created.id()));
    }

    @Test
    void deleteThrowsWhenMissing() {
        assertThrows(CustomerNotFoundException.class, () -> service.delete(99L));
    }
}