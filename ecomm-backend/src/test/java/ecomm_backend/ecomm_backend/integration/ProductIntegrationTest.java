/*
 * File: ProductIntegrationTest.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/integration
 * Purpose: Basic product CRUD and search/filter tests.
 */

package ecomm_backend.ecomm_backend.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import ecomm_backend.ecomm_backend.BaseIntegrationTest;
import org.springframework.test.context.TestPropertySource;
import com.fasterxml.jackson.databind.ObjectMapper;
import ecomm_backend.ecomm_backend.util.logging.ApplicationLogger;
import ecomm_backend.ecomm_backend.util.logging.ErrorLogger;
import ecomm_backend.ecomm_backend.util.logging.PerformanceLogger;
import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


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
/**
 * ProductIntegrationTest
 * Simple product creation and list tests against /api/products
 */
public class ProductIntegrationTest extends BaseIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private ApplicationLogger appLogger;

    @Autowired
    private PerformanceLogger perfLogger;

    @Autowired
    private ErrorLogger errorLogger;

    /**
     * Create a product using minimal payload. Adjust field names if your DTO differs.
     */
    @Test
    void testCreateProduct() throws Exception {
        // First, create a category directly in the database
        try {
            var category = new java.util.HashMap<String, Object>();
            category.put("name", "Test Category");
            category.put("description", "Test category for integration tests");
            category.put("active", true);

            String categoryJson = mapper.writeValueAsString(category);

            mockMvc.perform(post("/api/categories")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(categoryJson))
                    .andExpect(status().is2xxSuccessful());
        } catch (Exception e) {
            // Category might already exist, continue with product creation
        }

        var product = new java.util.HashMap<String, Object>();
        product.put("sku", "SKU-001");
        product.put("name", "Integration Product");
        product.put("description", "Test product for integration");
        product.put("price", BigDecimal.valueOf(19.99));
        product.put("categoryId", 1);

        String json = mapper.writeValueAsString(product);

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().is2xxSuccessful());

        appLogger.info("ProductIntegrationTest.testCreateProduct created SKU-001");
    }

    /**
     * List or search products.
     */
    @Test
    void testListProducts() throws Exception {
        long start = System.currentTimeMillis();
        mockMvc.perform(get("/api/products")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
        long end = System.currentTimeMillis();

        perfLogger.record(String.format("Product list endpoint responded in %d ms", (end - start)));
        appLogger.info("ProductIntegrationTest.testListProducts executed");
    }
}
