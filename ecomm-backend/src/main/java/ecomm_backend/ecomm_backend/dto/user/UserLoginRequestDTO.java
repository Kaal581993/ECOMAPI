/**
 * ================================================================
 * File: UserLoginRequestDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/UserLoginRequestDTO.java
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * 
 * Description:
 * DTO used for login requests.
 * Accepts username/email and password from the client.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.user;

import jakarta.validation.constraints.NotBlank;

/**
 * UserLoginRequestDTO Class
 * ------------------------------------------------
 * Represents incoming data required for user login.
 * User may log in using either username or email with password.
 */
public class UserLoginRequestDTO {

    @NotBlank(message = "Username or Email is required")
    private String identifier;               // Can be either username or email

    @NotBlank(message = "Password is required")
    private String password;                 // Password for authentication

    // ==============================
    // Constructors
    // ==============================
    public UserLoginRequestDTO() {}

    public UserLoginRequestDTO(String identifier, String password) {
        this.identifier = identifier;
        this.password = password;
    }

    // ==============================
    // Getters and Setters
    // ==============================
    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
