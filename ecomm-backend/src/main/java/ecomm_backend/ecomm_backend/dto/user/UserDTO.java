/**
 * ================================================================
 * File: UserDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/UserDTO.java
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 *
 * Description:
 * This is the Data Transfer Object (DTO) used to safely expose User data
 * in API responses without exposing sensitive information such as passwords.
 *
 * Fields like id, username, email, roles, and audit fields are included.
 * Passwords or sensitive security details are intentionally excluded.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.user;
// Package declaration: Organizes this DTO under the dto package, as per project structure

import java.time.LocalDateTime;
// LocalDateTime: Java 8+ date-time API used for audit fields like createdAt, modifiedAt, lastLoginAt

import java.util.Set;
// Set: Used for storing roles associated with the user, ensures uniqueness

/**
 * UserDTO Class
 * ------------------------------------------------
 * A safe response DTO for returning User data to clients.
 * Excludes sensitive fields like password while including
 * necessary identification and role-based information.
 */
public class UserDTO {

    // ==============================
    // Field Declarations
    // ==============================

    private Long id;                        // Unique identifier of the user
    private String username;                // Chosen username (unique)
    private String email;                   // User email (unique)
    private String name;                    // Full name of the user
    private Set<String> roles;              // Set of role names assigned to the user
    private LocalDateTime createdAt;        // Timestamp when the user was created
    private LocalDateTime modifiedAt;       // Timestamp when the user was last updated
    private LocalDateTime lastLoginAt;      // Timestamp when the user last logged in
    private boolean enabled;                // Account status (enabled/disabled)

    // ==============================
    // Constructors
    // ==============================

    /**
     * Default Constructor
     * ---------------------
     * Used for object initialization without parameters.
     */
    public UserDTO() {
        // No-args constructor
    }

    /**
     * Parameterized Constructor
     * --------------------------
     * Initializes all fields of UserDTO in one go.
     */
    public UserDTO(Long id, String username, String email, String name,
                   Set<String> roles, LocalDateTime createdAt,
                   LocalDateTime modifiedAt, LocalDateTime lastLoginAt, boolean enabled) {
        this.id = id;                         // Assigning user id
        this.username = username;             // Assigning username
        this.email = email;                   // Assigning email
        this.name = name;                     // Assigning full name
        this.roles = roles;                   // Assigning roles
        this.createdAt = createdAt;           // Assigning creation time
        this.modifiedAt = modifiedAt;         // Assigning modification time
        this.lastLoginAt = lastLoginAt;       // Assigning last login time
        this.enabled = enabled;               // Assigning account status
    }

    // ==============================
    // Getter and Setter Methods
    // ==============================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<String> getRoles() { return roles; }
    public void setRoles(Set<String> roles) { this.roles = roles; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getModifiedAt() { return modifiedAt; }
    public void setModifiedAt(LocalDateTime modifiedAt) { this.modifiedAt = modifiedAt; }

    public LocalDateTime getLastLoginAt() { return lastLoginAt; }
    public void setLastLoginAt(LocalDateTime lastLoginAt) { this.lastLoginAt = lastLoginAt; }
    
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}
