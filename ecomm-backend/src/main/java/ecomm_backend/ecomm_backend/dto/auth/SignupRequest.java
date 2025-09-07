/**
 * ================================================================
 * File: SignupRequest.java
 * Location: com.ecomm.dto.auth
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 * 
 * Description:
 * This DTO (Data Transfer Object) is used to capture and transfer 
 * user registration (signup) request data from the client (React frontend) 
 * to the backend API (Spring Boot).
 * 
 * Fields included:
 * - name: The full name of the user (mandatory).
 * - username: Unique identifier chosen by the user (mandatory).
 * - email: Email address of the user (mandatory).
 * - password: Password for the account (mandatory).
 * - roles: Optional set of roles (e.g., ROLE_USER, ROLE_ADMIN, etc.)
 *           If not provided, default ROLE_USER will be assigned.
 * 
 * Usage:
 * This class is typically bound to the JSON payload of the signup request
 * in the AuthController (e.g., @RequestBody SignupRequest signupRequest).
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.auth;
// Package declaration: placing this DTO in the auth-specific DTO package

// ===============================
// Import Statements
// ===============================
import jakarta.validation.constraints.Email;  
// @Email annotation is used to validate email format

import jakarta.validation.constraints.NotBlank;  
// @NotBlank ensures that a field is not null and not empty (after trimming spaces)

import jakarta.validation.constraints.Size;  
// @Size validates the length of the field (e.g., password length constraints)

import java.util.Set;  
// Set is used for storing unique role names assigned to the user during signup

/**
 * ================================================================
 * Class: SignupRequest
 * Purpose:
 * A simple DTO that will be serialized/deserialized automatically 
 * by Spring when handling user signup requests.
 * ================================================================
 */
public class SignupRequest {

    // ===============================
    // Field Declarations
    // ===============================

    @NotBlank(message = "Name cannot be blank")  
    // Ensures that 'name' field is not null/empty when provided by client
    private String name;

    @NotBlank(message = "Username cannot be blank")  
    // Ensures username is mandatory
    @Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")  
    // Restricts username length for consistency
    private String username;

    @NotBlank(message = "Email cannot be blank")  
    // Ensures email is provided
    @Email(message = "Invalid email format")  
    // Validates email format
    private String email;

    @NotBlank(message = "Password cannot be blank")  
    // Ensures password is provided
    @Size(min = 8, max = 40, message = "Password must be between 8 and 40 characters")  
    // Enforces basic password policy (min 8 chars, max 40 chars)
    private String password;

    private Set<String> roles;  
    // Optional field: allows admin to assign specific roles during signup
    // If null or empty, system should assign ROLE_USER by default

    // ===============================
    // Getters and Setters
    // ===============================

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}
