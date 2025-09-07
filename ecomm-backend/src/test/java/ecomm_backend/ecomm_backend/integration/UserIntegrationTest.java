/*
 * File: UserIntegrationTest.java
 * Location: src/test/java/ecomm_backend/ecomm_backend/integration
 * Purpose: Basic user CRUD smoke tests.
 */

package ecomm_backend.ecomm_backend.integration;

//import ecomm_backend.ecomm_backend.BaseIntegrationTest;
import org.springframework.test.context.TestPropertySource;
import com.fasterxml.jackson.databind.ObjectMapper;
import ecomm_backend.ecomm_backend.util.logging.ApplicationLogger;
import ecomm_backend.ecomm_backend.util.logging.ErrorLogger;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * UserIntegrationTest
 * Basic tests for creating and retrieving users via /api/users endpoints.
 * Note: If endpoints require auth, tests must provide tokens or mock security.
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.datasource.driverClassName=org.h2.Driver",
    "spring.datasource.username=sa",
    "spring.datasource.password=password",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
    "jwt.secret=secret",
    "jwt.expiration=86400000",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.flyway.enabled=false"
})
public class UserIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private ApplicationLogger appLogger;

    @Autowired
    private ErrorLogger errorLogger;

    /**
     * Create a user (admin privileges may be required in production).
     */
    @Test
    void testCreateUser() throws Exception {
        var req = new java.util.HashMap<String, Object>();
        req.put("username", "integration_user");
        req.put("email", "integration_user@example.com");
        req.put("name", "Integration User");
        req.put("password", "StrongPass!1");

        String json = mapper.writeValueAsString(req);

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                // Accept 2xx success; adjust to 201 if needed.
                .andExpect(status().is2xxSuccessful());

        appLogger.info("UserIntegrationTest.testCreateUser executed for integration_user");
    }

    /**
     * Basic read/list test for users.
     */
    @Test
    void testListUsers() throws Exception {
        mockMvc.perform(get("/api/users")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        appLogger.info("UserIntegrationTest.testListUsers executed");
    }
}
