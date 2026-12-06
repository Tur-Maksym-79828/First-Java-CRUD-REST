package com.mtrxxp.firstjavacrud;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class CustomerControllerTests {

    private static final String JOHN =
            "{\"firstName\":\"John\",\"lastName\":\"Smith\",\"email\":\"john@example.com\"}";

    @Autowired
    WebApplicationContext context;

    @Autowired
    CustomerRepository repository;

    MockMvc mvc;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    private int createJohn() throws Exception {
        String body = mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON).content(JOHN))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(body, "$.id");
    }

    @Test
    void crudLifecycle() throws Exception {
        int id = createJohn();

        mvc.perform(get("/api/customers/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John"));

        mvc.perform(put("/api/customers/{id}", id).contentType(MediaType.APPLICATION_JSON)
                        .content(JOHN.replace("Smith", "Brown")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Brown"));

        mvc.perform(delete("/api/customers/{id}", id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/customers/{id}", id)).andExpect(status().isNotFound());
    }

    @Test
    void filtersByName() throws Exception {
        createJohn();

        mvc.perform(get("/api/customers").param("name", "joh"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        mvc.perform(get("/api/customers").param("name", "Anna"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void rejectsInvalidRequests() throws Exception {
        mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"\",\"lastName\":\"Smith\",\"email\":\"wrong\"}"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/customers/abc")).andExpect(status().isBadRequest());
        mvc.perform(put("/api/customers/999").contentType(MediaType.APPLICATION_JSON).content(JOHN))
                .andExpect(status().isNotFound());
        mvc.perform(delete("/api/customers/999")).andExpect(status().isNotFound());
    }

    @Test
    void returnsApplicationInfo() throws Exception {
        mvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value("79828"))
                .andExpect(jsonPath("$.version").value("1.0.0"));
    }
}
