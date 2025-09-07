/*
 * Filename: RolePermission.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/entity/role/
 * Author : Viral Prajapati
 * Date   : 2025-08-27
 *
 * Description:
 *   Join entity between Role and Permission for the Hybrid RBAC model.
 *   - Stores mapping (role <-> permission)
 *   - Includes auditing fields and a DB unique constraint to prevent duplicates
 *
 * Notes:
 *   - Package matches your project base package structure.
 *   - Uses @CreationTimestamp / @UpdateTimestamp for createdAt/updatedAt.
 *   - Table name uses snake_case: role_permissions
 */

package ecomm_backend.ecomm_backend.entity.role;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * RolePermission: explicit join entity between Role and Permission
 */
@Entity
@Table(
    name = "role_permissions",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_role_permission", columnNames = {"role_id", "permission_id"})
    }
)
public class RolePermission {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    // Link to Role
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    // Link to Permission
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "permission_id", nullable = false)
    private Permission permission;

    // Auditing fields
    @Column(name = "created_by", nullable = false, updatable = false)
    private String createdBy;

    @Column(name = "modified_by")
    private String modifiedBy;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ===== Constructors =====
    public RolePermission() {}

    public RolePermission(Role role, Permission permission, String createdBy) {
        this.role = role;
        this.permission = permission;
        this.createdBy = createdBy;
    }

    // ===== Getters & Setters =====

    public Long getId() {
        return id;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Permission getPermission() {
        return permission;
    }

    public void setPermission(Permission permission) {
        this.permission = permission;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
