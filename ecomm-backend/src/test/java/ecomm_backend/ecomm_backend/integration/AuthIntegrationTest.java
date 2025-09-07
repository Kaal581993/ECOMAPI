/**
 * ================================================================
 * File: AuthIntegrationTest.java
 * Location: ecomm_backend/ecomm_backend/integration/
 * Author: Viral Prajapati
 * Date: 02-Sep-2025
 * Description: Integration tests for authentication APIs.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.integration;

// Import JUnit and Spring Boot testing utilities
import ecomm_backend.ecomm_backend.BaseIntegrationTest;
import org.springframework.test.context.TestPropertySource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Import custom loggers
import ecomm_backend.ecomm_backend.util.logging.ApplicationLogger;

/**
 * ================================================================
 * Class: AuthIntegrationTest
 * Purpose: Verifies login, registration, and token APIs.
 * ================================================================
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
public class AuthIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ApplicationLogger applicationLogger;


    /**
     * Test: User login should succeed with valid credentials
     */
    @Test
    void testLoginSuccess() throws Exception {
        String requestBody = "{\"username\":\"testuser\",\"password\":\"password123\"}";

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isOk());

        applicationLogger.info("Login success test executed for testuser");
    }

    /**
     * Test: User login should fail with invalid credentials
     */
    @Test
    void testLoginFailure() throws Exception {
        String requestBody = "{\"username\":\"testuser\",\"password\":\"wrongpass\"}";

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isUnauthorized());

        applicationLogger.error("Login failed test executed for testuser");
    }
}
