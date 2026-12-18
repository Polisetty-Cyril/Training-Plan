package com.example.customerapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD) // fresh in-memory data per test
class CustomerApiTest {

    @Autowired
    MockMvc mvc;

    private static final String VALID = """
            {"name":"Asha","email":"asha@x.com","phone":"9876543210"}""";

    private void createCustomer(int i) throws Exception {
        mvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {"name":"User%d","email":"user%d@x.com","phone":"9876543210"}""".formatted(i, i)))
                .andExpect(status().isCreated());
    }

    // ---------- create / validation ----------

    @Test
    void createValid_returns201WithLocation() throws Exception {
        mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON).content(VALID))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", startsWith("/api/customers/")))
                .andExpect(jsonPath("$.name").value("Asha"));
    }

    @Test
    void createInvalid_returns400WithAllFieldErrors() throws Exception {
        mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"","email":"nope","phone":"123"}"""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.email").exists())
                .andExpect(jsonPath("$.errors.phone").exists());
    }

    @Test
    void brokenJson_returns400() throws Exception {
        mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON).content("{\"name\":"))
                .andExpect(status().isBadRequest());
    }

    // ---------- 404 / bad id ----------

    @Test
    void getMissing_returns404() throws Exception {
        mvc.perform(get("/api/customers/9999")).andExpect(status().isNotFound());
    }

    @Test
    void getNonNumericId_returns400() throws Exception {
        mvc.perform(get("/api/customers/abc")).andExpect(status().isBadRequest());
    }

    @Test
    void updateMissing_returns404() throws Exception {
        mvc.perform(put("/api/customers/9999").contentType(MediaType.APPLICATION_JSON).content(VALID))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteMissing_returns404() throws Exception {
        mvc.perform(delete("/api/customers/9999")).andExpect(status().isNotFound());
    }

    // ---------- pagination / filters ----------

    @Test
    void pagination_returnsCorrectPagesAndTotals() throws Exception {
        for (int i = 1; i <= 25; i++) createCustomer(i);

        mvc.perform(get("/api/customers?page=0&size=10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(10)))
                .andExpect(jsonPath("$.totalElements").value(25))
                .andExpect(jsonPath("$.totalPages").value(3));

        mvc.perform(get("/api/customers?page=2&size=10"))
                .andExpect(jsonPath("$.content", hasSize(5)));
    }

    @Test
    void pageBeyondEnd_returnsEmptyContentNot_error() throws Exception {
        createCustomer(1);
        mvc.perform(get("/api/customers?page=9"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(0)));
    }

    @Test
    void pagination_isDeterministic() throws Exception {
        for (int i = 1; i <= 25; i++) createCustomer(i);

        String first = mvc.perform(get("/api/customers?page=1&size=5"))
                .andReturn().getResponse().getContentAsString();
        String second = mvc.perform(get("/api/customers?page=1&size=5"))
                .andReturn().getResponse().getContentAsString();

        org.junit.jupiter.api.Assertions.assertEquals(first, second);
    }

    @Test
    void nameFilter_matchesCaseInsensitiveContains() throws Exception {
        for (int i = 1; i <= 25; i++) createCustomer(i);

        mvc.perform(get("/api/customers?name=USER2"))
                .andExpect(jsonPath("$.totalElements").value(7)); // User2, User20..25
    }

    @Test
    void invalidPagingValues_return400() throws Exception {
        mvc.perform(get("/api/customers?size=0")).andExpect(status().isBadRequest());
        mvc.perform(get("/api/customers?size=1000")).andExpect(status().isBadRequest());
        mvc.perform(get("/api/customers?page=-1")).andExpect(status().isBadRequest());
        mvc.perform(get("/api/customers?page=abc")).andExpect(status().isBadRequest());
    }
}