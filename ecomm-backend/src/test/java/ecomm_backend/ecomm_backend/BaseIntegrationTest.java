package ecomm_backend.ecomm_backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import ecomm_backend.ecomm_backend.util.logging.ApplicationLogger;
import ecomm_backend.ecomm_backend.util.logging.ErrorLogger;

/**
 * ================================================================
 * File: BaseIntegrationTest.java
 * Location: ecomm_backend/ecomm_backend/
 * Author: Kilo Code Assistant
 * Date: 03-Sep-2025
 * Description: Base class for all integration tests.
 *              Provides common configuration and utilities for
 *              integration testing across the application.
 * ================================================================
 */
@SpringBootTest
@AutoConfigureMockMvc
@EnableJpaRepositories(basePackages = "ecomm_backend.ecomm_backend.repository")
@EntityScan(basePackages = "ecomm_backend.ecomm_backend.entity")
@ComponentScan(basePackages = "ecomm_backend.ecomm_backend")
@TestPropertySource(locations = "classpath:application-test.properties")
@ActiveProfiles("test")
public abstract class BaseIntegrationTest {

    /**
     * MockMvc instance for testing web endpoints
     */
    @Autowired
    protected MockMvc mockMvc;

    /**
     * ObjectMapper for JSON serialization/deserialization in tests
     */
    @Autowired
    protected ObjectMapper objectMapper;

    /**
     * Application logger for test logging
     */
    @Autowired
    protected ApplicationLogger applicationLogger;

    /**
     * Error logger for test error logging
     */
    @Autowired
    protected ErrorLogger errorLogger;
}
