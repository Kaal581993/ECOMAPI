/**
 * ===========================================================
 * File: AuthController.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/controller/
 * Author: AI Assistant
 * Created On: 01-Sep-2025
 *
 * Description:
 * This controller exposes REST API endpoints for authentication
 * in the eCommerce system. It handles user login and token 
 * generation using JWT.
 *
 * Responsibilities:
 * - Handle user login requests
 * - Authenticate users via AuthService
 * - Generate and return JWT tokens
 * ===========================================================
 */

package ecomm_backend.ecomm_backend.controller;

/* ===========================================================
 * Import Statements
 * ===========================================================
 */

import ecomm_backend.ecomm_backend.dto.auth.LoginRequest;
import ecomm_backend.ecomm_backend.dto.auth.JwtResponse;
import ecomm_backend.ecomm_backend.service.auth.AuthService;
import ecomm_backend.ecomm_backend.entity.user.User;
import ecomm_backend.ecomm_backend.repository.user.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/* ===========================================================
 * Class Declaration
 * ===========================================================
 */

/**
 * AuthController
 *
 * This REST controller provides authentication operations
 * for users. It acts as the entry point for login requests.
 */
@RestController
@RequestMapping("/api/auth") // Base path for all auth-related APIs
public class AuthController {

    /* ===========================================================
     * Field Declarations
     * ===========================================================
     */

    private final AuthService authService;
    private final UserRepository userRepository;

    /* ===========================================================
     * Constructor Injection
     * ===========================================================
     */

    /**
     * Constructor-based injection of AuthService and UserRepository.
     * 
     * @param authService - service bean injected by Spring for authentication
     * @param userRepository - repository bean injected by Spring for user lookup
     */
    @Autowired
    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    /* ===========================================================
     * API Endpoints
     * ===========================================================
     */

    /**
     * Login endpoint.
     *
     * @param loginRequest DTO with username/email and password
     * @return ResponseEntity with JwtResponse containing tokens and user info
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            // Authenticate user and generate JWT token
            String token = authService.login(loginRequest.getUsernameOrEmail(), loginRequest.getPassword());
            
            // Get user details for response
            Optional<User> userOpt = userRepository.findByUsernameOrEmail(
                loginRequest.getUsernameOrEmail(), 
                loginRequest.getUsernameOrEmail()
            );
            
            if (userOpt.isEmpty()) {
                throw new UsernameNotFoundException("User not found with username/email: " + loginRequest.getUsernameOrEmail());
            }
            
            User user = userOpt.get();
            
            // Create JwtResponse with user details and token
            // Note: In a real implementation, you would also include refresh token and roles
            JwtResponse jwtResponse = new JwtResponse(
                token,
                null, // refresh token - not implemented in current AuthService
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                null // roles - would need to be implemented
            );
            
            return ResponseEntity.ok(jwtResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }
}