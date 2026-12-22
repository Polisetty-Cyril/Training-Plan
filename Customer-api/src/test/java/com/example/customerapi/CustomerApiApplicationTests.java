package com.example.customerapi;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerApiApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void shouldCreateCustomerThenFindItBySearch() throws Exception {
		String body = """
                {"name":"Ananya Rao","email":"ananya.rao@mail.com","phone":"9876543210"}
                """;

		mockMvc.perform(post("/api/customers")
						.contentType(MediaType.APPLICATION_JSON)
						.content(body))
				.andExpect(status().isCreated());

		mockMvc.perform(get("/api/customers").param("name", "ANANYA"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.content[0].email").value("ananya.rao@mail.com"));
	}

	@Test
	void shouldReturn404ForUnknownCustomer() throws Exception {
		mockMvc.perform(get("/api/customers/99999"))
				.andExpect(status().isNotFound());
	}
}