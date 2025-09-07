/**
 * ================================================================
 * File: UserCreateRequestDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/UserCreateRequestDTO.java
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * 
 * Description:
 * DTO used for creating new users via the API.
 * Accepts fields such as username, email, password, and name.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.user;

import jakarta.validation.constraints.Email;   
// @Email: Ensures email format validation

import jakarta.validation.constraints.NotBlank;  
// @NotBlank: Ensures field is not empty or null

import jakarta.validation.constraints.Size;  
// @Size: Used for password length validation

/**
 * UserCreateRequestDTO Class
 * ------------------------------------------------
 * Represents incoming data required for creating a new user.
 * Includes validations for required fields and password policies.
 */
public class UserCreateRequestDTO {

    @NotBlank(message = "Username is required")  
    private String username;                 // Chosen username

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;                    // User email

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;                 // User password (validated, not exposed later)

    @NotBlank(message = "Name is required")
    private String name;                     // Full name

    // ==============================
    // Constructors
    // ==============================
    public UserCreateRequestDTO() {}

    public UserCreateRequestDTO(String username, String email, String password, String name) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.name = name;
    }

    // ==============================
    // Getters and Setters
    // ==============================
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
