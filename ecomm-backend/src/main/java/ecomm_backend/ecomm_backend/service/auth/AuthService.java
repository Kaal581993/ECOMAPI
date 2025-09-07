/**
 * ================================================================
 * File: AuthService.java
 * Location: ecomm-backend/src/main/java/com/ecomm/backend/service/auth/
 * Author: Viral Prajapati
 * Created On: 30-Aug-2025
 * 
 * Description:
 * This service class handles authentication and authorization logic 
 * for the eCommerce backend. It works with JWT tokens, validates user
 * credentials, and integrates with UserRepository and JwtService.
 * 
 * Responsibilities:
 * - Authenticate users via username/email + password.
 * - Generate JWT tokens for authenticated users.
 * - Validate JWT tokens for secure endpoints.
 * - Optionally register new users (e.g., customers).
 * ================================================================
 */

package ecomm_backend.ecomm_backend.service.auth; // Package for authentication services

// ===============================
// Import Statements
// ===============================

import ecomm_backend.ecomm_backend.entity.user.User;
// User entity representing application users stored in the database

import ecomm_backend.ecomm_backend.repository.user.UserRepository;
// Repository interface for performing database operations on User entity

import ecomm_backend.ecomm_backend.config.security.JwtService;
// Service for handling JWT creation and validation

import org.springframework.security.authentication.AuthenticationManager;
// Spring Security’s manager to authenticate user credentials

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// Authentication token containing username and password

import org.springframework.security.core.Authentication;
// Represents the current authentication state of a user

import org.springframework.security.core.userdetails.UsernameNotFoundException;
// Exception thrown when a user is not found during authentication

import org.springframework.security.crypto.password.PasswordEncoder;
// Utility for securely hashing and verifying passwords

import org.springframework.stereotype.Service;
// Marks this class as a Spring-managed service bean

import java.util.Optional;
// Optional<T> is used to safely handle User lookups without risking NullPointerException


/**
 * ================================================================
 * Class: AuthService
 * Purpose: 
 * Provides methods for authenticating users, generating JWT tokens,
 * validating existing tokens, and registering new users.
 * ================================================================
 */
@Service
public class AuthService {

    // ===============================
    // Field Declarations
    // ===============================

    private final AuthenticationManager authenticationManager; 
    // Handles authentication requests using Spring Security

    private final UserRepository userRepository; 
    // Provides DB access to User entity

    private final PasswordEncoder passwordEncoder; 
    // Encodes and verifies passwords securely

    private final JwtService jwtService;
    // Handles JWT creation and validation

    // ===============================
    // Constructor Injection
    // ===============================
    public AuthService(AuthenticationManager authenticationManager,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // ===============================
    // Method: login
    // Purpose:
    // Authenticates user with username/email and password.
    // Returns a JWT token if successful.
    // ===============================
    public String login(String usernameOrEmail, String password) {
        // Create authentication token with user credentials
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(usernameOrEmail, password)
        );

        // Extract user details from the authentication object
        User user = (User) authentication.getPrincipal();

        // Generate JWT token for the authenticated user
        return jwtService.generateToken(user.getUsername());
    }

    // ===============================
    // Method: validateToken
    // Purpose:
    // Validates if the provided JWT token is valid and not expired.
    // ===============================
    public boolean validateToken(String token) {
        try {
            String username = jwtService.extractUsername(token);
            return jwtService.validateToken(token, username);
        } catch (Exception e) {
            return false;
        }
    }

    // ===============================
    // Method: registerUser
    // Purpose:
    // Registers a new user (e.g., customer).
    // Encodes password before saving into DB.
    // ===============================
    public User registerUser(User user) {
        // Encode raw password before storing in DB
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Save new user in database
        return userRepository.save(user);
    }
}
