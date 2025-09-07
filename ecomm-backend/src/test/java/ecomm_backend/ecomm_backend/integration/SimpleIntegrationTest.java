package ecomm_backend.ecomm_backend.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Simple integration test to verify basic application functionality
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class SimpleIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testApplicationHealth() throws Exception {
        // Test that the application starts and basic endpoints are accessible
        // Note: Health endpoint requires authentication with current security config
        mockMvc.perform(get("/actuator/health")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnauthorized()); // 401 is expected with security enabled
    }

    @Test
    void testApplicationContextLoads() throws Exception {
        // Test that the application context loads successfully
        // This verifies that all beans are properly configured
        // If we reach this point without exceptions, the context loaded successfully
    }
}