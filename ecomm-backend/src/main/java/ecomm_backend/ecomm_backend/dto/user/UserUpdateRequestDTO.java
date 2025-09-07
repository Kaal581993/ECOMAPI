/**
 * ================================================================
 * File: UserUpdateRequestDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/UserUpdateRequestDTO.java
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * 
 * Description:
 * DTO used for updating existing users.
 * Allows modification of email, name, and password if needed.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

/**
 * UserUpdateRequestDTO Class
 * ------------------------------------------------
 * Represents incoming data required for updating user details.
 * Some fields may be optional (e.g., password change not always required).
 */
public class UserUpdateRequestDTO {

    @Email(message = "Invalid email format")
    private String email;                    // New email if changed

    @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;                 // New password (optional)

    private String name;                     // Updated full name

    // ==============================
    // Constructors
    // ==============================
    public UserUpdateRequestDTO() {}

    public UserUpdateRequestDTO(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    // ==============================
    // Getters and Setters
    // ==============================
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
