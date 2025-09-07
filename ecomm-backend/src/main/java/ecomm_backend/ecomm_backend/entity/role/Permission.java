// ============================================================================
// File: Permission.java
// Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/entity/role
// Author: Viral Prajapati
// Date: 2025-08-27
// Description:
//   The Permission entity represents fine-grained actions that can be granted
//   to Roles. This is part of our Hybrid RBAC implementation, where Roles are
//   assigned to Users, and Permissions are assigned to Roles via RolePermission.
//   Benefits of this approach:
//     - Allows scalable authorization (e.g., PRODUCT_CREATE, PRODUCT_DELETE).
//     - Roles are "collections of permissions".
//     - Enables flexibility if business needs change in future.
// ============================================================================

package ecomm_backend.ecomm_backend.entity.role; // Package for role-based entities

// =========================== Import Statements ==============================
import jakarta.persistence.Entity;          // Marks this class as a JPA entity
import jakarta.persistence.Id;              // Marks primary key field
import jakarta.persistence.GeneratedValue;  // Specifies how PK values are generated
import jakarta.persistence.GenerationType;  // Defines generation strategies
import jakarta.persistence.Table;           // Maps entity to DB table
import jakarta.persistence.Column;          // Detailed column definitions
import java.time.LocalDateTime;             // To track auditing timestamps

// =========================== Class Declaration ==============================
/**
 * The Permission entity defines an atomic action in the system.
 * Examples:
 *   - "PRODUCT_CREATE"
 *   - "PRODUCT_UPDATE"
 *   - "VIEW_REPORTS"
 * Roles can have multiple permissions, and permissions can be reused
 * across roles. This ensures scalability in large systems.
 */
@Entity
@Table(name = "permissions")
public class Permission {

    // ======================= Field Declarations =============================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    // Primary key of Permission table
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 100)
    // Unique name of the permission (e.g., "PRODUCT_CREATE")
    private String name;

    @Column(name = "description", length = 255)
    // Optional description explaining what this permission means
    private String description;

    @Column(name = "created_at", nullable = false)
    // Timestamp of when this permission was created
    private LocalDateTime createdAt;

    @Column(name = "created_by", nullable = false)
    // Tracks who created the permission (e.g., admin username)
    private String createdBy;

    @Column(name = "modified_at")
    // Timestamp of when this permission was last updated
    private LocalDateTime modifiedAt;

    @Column(name = "modified_by")
    // Tracks who last updated the permission
    private String modifiedBy;

    // ======================= Constructors ==================================

    public Permission() {
        // Default constructor required by JPA
    }

    public Permission(String name, String description, String createdBy) {
        this.name = name;
        this.description = description;
        this.createdBy = createdBy;
        this.createdAt = LocalDateTime.now(); // Auto-assign timestamp
    }

    // ======================= Getters & Setters =============================

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(LocalDateTime modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }
}
