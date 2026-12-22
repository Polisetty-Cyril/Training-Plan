package com.example.customerapi.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.customerapi.dto.CustomerRequest;
import com.example.customerapi.dto.CustomerResponse;
import com.example.customerapi.dto.PageResponse;
import com.example.customerapi.exception.CustomerNotFoundException;
import com.example.customerapi.service.CustomerService;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CustomerService service;

    @Test
    void shouldReturn200AndCustomerWhenIdExists() throws Exception {
        when(service.findById(1L))
                .thenReturn(new CustomerResponse(1L, "Ravi", "ravi@mail.com", "9999999999"));

        mockMvc.perform(get("/api/customers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ravi"));
    }

    @Test
    void shouldReturn404WhenCustomerMissing() throws Exception {
        when(service.findById(99L)).thenThrow(new CustomerNotFoundException(99L));

        mockMvc.perform(get("/api/customers/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn201AndLocationWhenCreatingValidCustomer() throws Exception {
        when(service.create(any(CustomerRequest.class)))
                .thenReturn(new CustomerResponse(5L, "Ravi", "ravi@mail.com", "9999999999"));

        String body = """
                {"name":"Ravi","email":"ravi@mail.com","phone":"9999999999"}
                """;

        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/customers/5"))
                .andExpect(jsonPath("$.id").value(5));
    }

    @Test
    void shouldReturn400WhenEmailInvalid() throws Exception {
        String badBody = """
                {"name":"Ravi","email":"not-an-email","phone":"9999999999"}
                """;

        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(badBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnMatchesWhenSearchingByName() throws Exception {
        CustomerResponse rajesh = new CustomerResponse(1L, "Rajesh", "r@mail.com", "9999999999");
        when(service.search("raj", null, null, 0, 10))
                .thenReturn(new PageResponse<>(List.of(rajesh), 0, 10, 1, 1));

        mockMvc.perform(get("/api/customers").param("name", "raj"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].name").value("Rajesh"));
    }

    @Test
    void shouldReturnEmptyContentWhenNothingMatches() throws Exception {
        when(service.search("zzz", null, null, 0, 10))
                .thenReturn(new PageResponse<>(List.of(), 0, 10, 0, 0));

        mockMvc.perform(get("/api/customers").param("name", "zzz"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(0));
    }

    @Test
    void shouldReturn400WhenPageSizeIsZero() throws Exception {
        mockMvc.perform(get("/api/customers").param("size", "0"))
                .andExpect(status().isBadRequest());
    }
}