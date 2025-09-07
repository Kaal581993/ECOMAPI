/*
 * Filename: User.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/entity/user/
 * Author: Viral Prajapati
 * Date: 2025-08-27
 * Description:
 *   Entity class representing application users in the eCommerce system.
 *   Stores authentication details, personal identifiers, and auditing metadata.
 *   Connected to roles via a join entity (UserRole).
 *
 *   Following strict documentation protocol: file-level, class-level, field-level,
 *   and method-level comments.
 */

package ecomm_backend.ecomm_backend.entity.user;

// JPA annotations for ORM mapping
import jakarta.persistence.*;                     // For @Entity, @Table, @Column, etc.

// Validation annotations for input validation
import jakarta.validation.constraints.Email;      // Validate email field format
import jakarta.validation.constraints.NotBlank;   // Ensure required fields are not blank

// Java utility imports
import java.time.LocalDateTime;                   // For lastLoginAt timestamp
import java.util.HashSet;                         // To initialize roles set
import java.util.Set;                             // For storing role relationships

// Import auditing base entity
import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;

/**
 * Represents a user of the eCommerce application.
 *
 * Responsibilities:
 *  - Store authentication credentials (username, password).
 *  - Store identifiers (email, display name).
 *  - Track login and account status.
 *  - Maintain association with roles (through UserRole).
 *  - Inherit auditing fields (createdBy, modifiedBy, etc.) from AuditableEntity.
 */
@Entity
@Table(name = "users") // Table name in OracleDB
public class User extends AuditableEntity {

    /**
     * Primary key for User table.
     * Generation strategy uses database sequence for uniqueness.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Unique username chosen by the user.
     */
    @NotBlank(message = "Username is mandatory")
    @Column(nullable = false, unique = true)
    private String username;

    /**
     * Email address of the user, validated for format.
     */
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is mandatory")
    @Column(nullable = false, unique = true)
    private String email;

    /**
     * Full display name of the user.
     */
    @NotBlank(message = "Name is mandatory")
    @Column(nullable = false)
    private String name;

    /**
     * Hashed password of the user.
     * Stored securely using BCrypt via PasswordEncoderConfig.
     */
    @NotBlank(message = "Password is mandatory")
    @Column(nullable = false)
    private String password;

    /**
     * Tracks if the account is enabled (active) or disabled.
     */
    @Column(nullable = false)
    private boolean enabled = true;

    /**
     * Timestamp of last login.
     */
    private LocalDateTime lastLoginAt;

    /**
     * Roles associated with the user.
     * Many-to-many relationship implemented via join entity UserRole.
     */
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserRole> roles = new HashSet<>();

    // ==================== Getters and Setters ====================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public LocalDateTime getLastLoginAt() {
        return lastLoginAt;
    }

    public void setLastLoginAt(LocalDateTime lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
    }

    public Set<UserRole> getRoles() {
        return roles;
    }

    public void setRoles(Set<UserRole> roles) {
        this.roles = roles;
    }
}