package ecomm_backend.ecomm_backend.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import ecomm_backend.ecomm_backend.entity.product.ProductCategory;
import ecomm_backend.ecomm_backend.repository.product.CategoryRepository;

/**
 * Test data initializer for integration tests
 * Creates essential test data that tests depend on
 */
@Component
@Profile("test")
public class TestDataInitializer {

    @Autowired
    private CategoryRepository categoryRepository;

    @EventListener(ApplicationReadyEvent.class)
    public void initializeTestData() {
        try {
            // Create a default product category for tests
            if (categoryRepository.count() == 0) {
                ProductCategory category = new ProductCategory();
                category.setId(1L);
                category.setName("Test Category");
                category.setDescription("Default category for integration tests");
                category.setActive(true);
                category.setCreatedBy("test");
                categoryRepository.save(category);
            }
        } catch (Exception e) {
            // Log the error but don't fail the test
            System.err.println("TestDataInitializer: Could not initialize test data: " + e.getMessage());
        }
    }
}