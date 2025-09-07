/*
 * File: OrderIntegrationTest.java
 * Location: src/test/java/ecomm_backend/ecomm_backend/integration
 * Purpose: Basic order flow: create cart, add item, checkout (minimal smoke tests).
 */

package ecomm_backend.ecomm_backend.integration;

import ecomm_backend.ecomm_backend.BaseIntegrationTest;
import org.springframework.test.context.TestPropertySource;
import com.fasterxml.jackson.databind.ObjectMapper;
import ecomm_backend.ecomm_backend.util.logging.ApplicationLogger;
import ecomm_backend.ecomm_backend.util.logging.TransactionLogger;
import ecomm_backend.ecomm_backend.util.logging.ErrorLogger;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * OrderIntegrationTest
 * Smoke test for creating an order via checkout endpoint.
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
public class OrderIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private ApplicationLogger appLogger;

    @Autowired
    private TransactionLogger txLogger;

    @Autowired
    private ErrorLogger errorLogger;

    /**
     * Checkout test — constructs a minimal checkout request and posts to checkout API endpoint.
     * If your checkout endpoint route is different, edit accordingly.
     */
    @Test
    void testCheckout() throws Exception {
        var checkout = new java.util.HashMap<String, Object>();
        checkout.put("cartId", 1); // assumes a cart seeded with ID 1 exists; otherwise build cart programmatically.
        checkout.put("paymentMethod", "TEST");
        checkout.put("shippingAddress", new java.util.HashMap<String, Object>() {{
            put("line1", "123 Main St");
            put("city", "TestCity");
            put("postalCode", "12345");
            put("country", "TestLand");
        }});

        String json = mapper.writeValueAsString(checkout);

        mockMvc.perform(post("/api/orders/checkout")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().is2xxSuccessful());

        txLogger.info("OrderIntegrationTest.testCheckout created checkout for cartId=1");
        appLogger.info("OrderIntegrationTest.testCheckout executed");
    }
}
