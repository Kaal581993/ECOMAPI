/**
 * ==============================================================
 * File: SecurityConfig.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/config/
 * Author: Viral Prajapati
 * Date: 02-Sep-2025
 * Description:
 *   Security configuration class for the eCommerce backend.
 *   This class configures Spring Security, integrates JWT-based
 *   authentication, and exposes AuthenticationManager as a bean.
 *
 * Change History:
 *   - Initial implementation with JWT filter integration.
 *   - Refactored to ensure AuthenticationManager is properly exposed.
 *   - Added explicit import for CustomUserDetailsService to avoid
 *     missed dependency issues during refactor.
 * ==============================================================
 */

package ecomm_backend.ecomm_backend.config.security; // Package declaration

/* ==============================================================
   Import Statements
   ============================================================== */
import ecomm_backend.ecomm_backend.service.auth.CustomerDetailService; 
// CustomUserDetailsService is our implementation of UserDetailsService
// It fetches user details (username, roles, permissions) from the database.

import org.springframework.context.annotation.Bean; 
// @Bean annotation is used to define beans in the Spring container.

import org.springframework.context.annotation.Configuration; 
// @Configuration marks this class as a source of bean definitions.

import org.springframework.security.authentication.AuthenticationManager; 
// AuthenticationManager is the main entry point for Spring Security authentication.

import org.springframework.security.authentication.dao.DaoAuthenticationProvider; 
// DaoAuthenticationProvider is an AuthenticationProvider that retrieves user details via UserDetailsService.

import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration; 
// Provides access to the AuthenticationManager built by Spring Boot.

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; 
// BCryptPasswordEncoder is used to hash and verify passwords securely.

import org.springframework.security.crypto.password.PasswordEncoder; 
// PasswordEncoder interface defines how passwords are encoded.

/* ==============================================================
   Class Declaration
   ============================================================== */
@Configuration
// Marks this class as a configuration class for Spring Security
public class SecurityConfig {

    private final CustomerDetailService customerDetailService;
    // CustomerDetailService dependency is injected to fetch user-specific data

    /* ==============================================================
       Constructor Injection
       ============================================================== */
    public SecurityConfig(CustomerDetailService customerDetailService) {
        // Injects CustomerDetailService instance into SecurityConfig
        this.customerDetailService = customerDetailService;
    }

    /* ==============================================================
       Bean Definitions
       ============================================================== */

    /**
     * Defines the PasswordEncoder bean.
     * Uses BCrypt hashing algorithm to securely store and validate passwords.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCryptPasswordEncoder is the recommended encoder for strong password hashing
        return new BCryptPasswordEncoder();
    }

    /**
     * Defines DaoAuthenticationProvider bean.
     * Connects the CustomerDetailService with the PasswordEncoder.
     */
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        
        // Set the service responsible for loading user details
        authProvider.setUserDetailsService(customerDetailService);
        
        // Set the password encoder for validating passwords
        authProvider.setPasswordEncoder(passwordEncoder());
        
        return authProvider;
    }

    /**
     * Exposes AuthenticationManager bean.
     * Required for authentication operations across the application.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        // Retrieve AuthenticationManager from Spring Boot’s AuthenticationConfiguration
        return authConfig.getAuthenticationManager();
    }
}
