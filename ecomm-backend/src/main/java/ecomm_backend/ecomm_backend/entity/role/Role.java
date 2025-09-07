/**
 * =============================================================
 * File: Role.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/entity/role/
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 * Description: Entity class representing the `Role` in the system.
 *              Roles define user access levels (e.g., ADMIN, CUSTOMER).
 *              This entity connects to `UserRole` for users and
 *              `RolePermission` for permissions.
 * =============================================================
 */

// =============================================================
// Import Statements
// =============================================================

package ecomm_backend.ecomm_backend.entity.role;

import jakarta.persistence.*; // JPA annotations for entity mapping
import jakarta.validation.constraints.NotBlank; // Ensures name and description are not blank
import lombok.*; // Lombok annotations for boilerplate reduction
import java.util.HashSet; // For initializing relationships as Set
import java.util.Set; // Collection type for relationships
import ecomm_backend.ecomm_backend.entity.base.AuditableEntity; // Auditing base class
import ecomm_backend.ecomm_backend.entity.user.UserRole; // UserRole join entity
//import ecomm_backend.ecomm_backend.entity.role.RolePermission; // RolePermission join entity

/**
 * =============================================================
 * Class: Role
 * Purpose: Represents different roles in the system.
 *          Examples include `ROLE_ADMIN`, `ROLE_CUSTOMER`, etc.
 *          Each role is associated with many users (via UserRole)
 *          and multiple permissions (via RolePermission).
 * =============================================================
 */
@Entity
@Table(name = "roles")
@Data // Lombok - generates getters, setters, equals, hashCode, toString
@EqualsAndHashCode(callSuper = true)  // ✅ ensures superclass fields included
@NoArgsConstructor // Lombok - no-arg constructor
@AllArgsConstructor // Lombok - all-args constructor
@Builder // Lombok - builder pattern support
public class Role extends AuditableEntity {

    // =============================================================
    // Field Declarations
    // =============================================================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Long id; // Primary Key: Unique identifier for each role

    @NotBlank(message = "Role name cannot be blank")
    @Column(name = "name", nullable = false, unique = true)
    private String name; // Role name (e.g., ROLE_ADMIN, ROLE_CUSTOMER)

    @NotBlank(message = "Description cannot be blank")
    @Column(name = "description", nullable = false)
    private String description; // Role description for clarity

    // =============================================================
    // Relationship Mappings
    // =============================================================

    /**
     * One Role can be associated with many users via UserRole mapping.
     * Bidirectional relationship: UserRole owns the mapping.
     */
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<UserRole> userRoles = new HashSet<>();

    /**
     * One Role can have many permissions via RolePermission mapping.
     * Bidirectional relationship: RolePermission owns the mapping.
     */
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<RolePermission> rolePermissions = new HashSet<>();
}
