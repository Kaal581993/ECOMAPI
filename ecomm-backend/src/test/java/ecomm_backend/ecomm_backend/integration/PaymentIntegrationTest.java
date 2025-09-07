/*
 * File: PaymentIntegrationTest.java
 * Location: src/test/java/ecomm_backend/ecomm_backend/integration
 * Purpose: Basic payment processing test (mock / sandbox flow).
 */

package ecomm_backend.ecomm_backend.integration;

import ecomm_backend.ecomm_backend.BaseIntegrationTest;
import org.springframework.test.context.TestPropertySource;
import com.fasterxml.jackson.databind.ObjectMapper;
import ecomm_backend.ecomm_backend.util.logging.ApplicationLogger;
import ecomm_backend.ecomm_backend.util.logging.IntegrationLogger;
import ecomm_backend.ecomm_backend.util.logging.ErrorLogger;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * PaymentIntegrationTest
 * Tests a basic payment submission endpoint. Adjust endpoint path and body as your API requires.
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
    "spring.flyway.enabled=false",
    "stripe.secret.key=sk_test_1234567890abcdefghijklmnop"
})
public class PaymentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private ApplicationLogger appLogger;

    @Autowired
    private IntegrationLogger integrationLogger;

    @Autowired
    private ErrorLogger errorLogger;

    /**
     * Simulate a payment request for a given order.
     */
    @Test
    void testProcessPayment() throws Exception {
        Map<String, Object> paymentRequest = Map.of(
                "orderId", 1,
                "amount", BigDecimal.valueOf(19.99),
                "currency", "USD",
                "paymentMethod", Map.of(
                        "type", "CARD",
                        "cardNumber", "4111111111111111",
                        "expiry", "12/30",
                        "cvc", "123"
                )
        );

        String json = mapper.writeValueAsString(paymentRequest);

        mockMvc.perform(post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().is2xxSuccessful());

        integrationLogger.outbound("PaymentIntegrationTest.testProcessPayment sent to /api/payments/process");
        appLogger.info("PaymentIntegrationTest.testProcessPayment executed for orderId=1");
    }
}
