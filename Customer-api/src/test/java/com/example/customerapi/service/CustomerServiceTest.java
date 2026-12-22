package com.example.customerapi.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.customerapi.dto.CustomerRequest;
import com.example.customerapi.dto.CustomerResponse;
import com.example.customerapi.dto.PageResponse;
import com.example.customerapi.exception.CustomerNotFoundException;
import com.example.customerapi.model.Customer;
import com.example.customerapi.repository.CustomerRepository;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository repository;

    @InjectMocks
    private CustomerService service;

    private final Customer ravi = new Customer(1L, "Ravi", "ravi@mail.com", "9999999999");
    private final Customer rajesh = new Customer(2L, "Rajesh", "rajesh@work.com", "8888888888");
    private final Customer ananya = new Customer(3L, "Ananya", "ananya@mail.com", "7777777777");

    @Test
    void shouldReturnCustomerWhenIdExists() {
        when(repository.findById(1L)).thenReturn(Optional.of(ravi));

        CustomerResponse result = service.findById(1L);

        assertThat(result.name()).isEqualTo("Ravi");
    }

    @Test
    void shouldThrowNotFoundWhenIdMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(99L))
                .isInstanceOf(CustomerNotFoundException.class);
    }

    @Test
    void shouldSaveAndReturnCreatedCustomer() {
        when(repository.save(any(Customer.class))).thenReturn(ravi);

        CustomerResponse result = service.create(new CustomerRequest("Ravi", "ravi@mail.com", "9999999999"));

        assertThat(result.id()).isEqualTo(1L);
        verify(repository).save(any(Customer.class));
    }

    @Test
    void shouldThrowNotFoundWhenDeletingMissingCustomer() {
        when(repository.deleteById(99L)).thenReturn(false);

        assertThatThrownBy(() -> service.delete(99L))
                .isInstanceOf(CustomerNotFoundException.class);
    }

    @Test
    void shouldFilterByNameIgnoringCase() {
        when(repository.findAll()).thenReturn(List.of(ravi, rajesh, ananya));

        PageResponse<CustomerResponse> result = service.search("RAJ", null, null, 0, 10);

        assertThat(result.content()).hasSize(1);
        assertThat(result.content().get(0).name()).isEqualTo("Rajesh");
    }

    @Test
    void shouldFilterByEmail() {
        when(repository.findAll()).thenReturn(List.of(ravi, rajesh, ananya));

        PageResponse<CustomerResponse> result = service.search(null, "work.com", null, 0, 10);

        assertThat(result.content()).extracting(CustomerResponse::name).containsExactly("Rajesh");
    }

    @Test
    void shouldReturnEmptyContentWhenNothingMatches() {
        when(repository.findAll()).thenReturn(List.of(ravi, rajesh, ananya));

        PageResponse<CustomerResponse> result = service.search("zzz", null, null, 0, 10);

        assertThat(result.content()).isEmpty();
        assertThat(result.totalPages()).isZero();
    }

    @Test
    void shouldPaginateResults() {
        when(repository.findAll()).thenReturn(List.of(ravi, rajesh, ananya));

        PageResponse<CustomerResponse> secondPage = service.search(null, null, null, 1, 2);

        assertThat(secondPage.content()).hasSize(1);
        assertThat(secondPage.content().get(0).name()).isEqualTo("Ananya");
        assertThat(secondPage.totalPages()).isEqualTo(2);
    }

    @Test
    void shouldReturnEmptyContentWhenPageIsBeyondTheEnd() {
        when(repository.findAll()).thenReturn(List.of(ravi, rajesh, ananya));

        PageResponse<CustomerResponse> result = service.search(null, null, null, 5, 10);

        assertThat(result.content()).isEmpty();
    }

    @Test
    void shouldFilterByPhone(){
        when(repository.findAll()).thenReturn(List.of(ravi, rajesh, ananya));

        PageResponse<CustomerResponse> result = service.search(null, null, "8888", 0, 10);

        assertThat(result.content()).extracting(CustomerResponse::name).containsExactly("Rajesh");
    }
}