package ecomm_backend.ecomm_backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.context.annotation.ComponentScan;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * ================================================================
 * File: ApplicationTests.java
 * Location: ecomm_backend/ecomm_backend/
 * Author: Kilo Code Assistant
 * Date: 03-Sep-2025
 * Description: Main application context tests.
 * ================================================================
//  */

// @SpringBootTest
// class ApplicationTests {
//     @Test
//     void contextLoads() {
//     }
// }



@SpringBootTest
@AutoConfigureMockMvc
@EnableJpaRepositories(basePackages = "ecomm_backend.ecomm_backend.repository")
@EntityScan(basePackages = "ecomm_backend.ecomm_backend.entity")
@TestPropertySource(properties = {
    // H2 In-Memory Database Configuration for Testing
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.datasource.driverClassName=org.h2.Driver",
    "spring.datasource.username=sa",
    "spring.datasource.password=password",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
    
    // JWT Configuration for Testing
    "jwt.secret=testSecretKeyForIntegrationTests12345", // More secure secret for tests
    "jwt.expiration=3600000", // 1 hour in milliseconds for tests (shorter than production)
    
    // Hibernate Configuration for Testing
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.flyway.enabled=false"
})
@ComponentScan(basePackages = "ecomm_backend.ecomm_backend")
public class ApplicationTests {

    @Test
    void contextLoads() {
        // This test verifies that the Spring application context loads successfully
        assertThat(true).isTrue();
    }
    
    @Test
    void optionalResolvesCorrectly() {
        // This test verifies that Optional is correctly resolved
        Optional<String> optional = Optional.of("test");
        assertThat(optional.isPresent()).isTrue();
        assertThat(optional.get()).isEqualTo("test");
    }
}