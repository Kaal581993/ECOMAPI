/**
 * ============================================================
 * File: UserRoleId.java
 * Location: ecomm-backend/src/main/java/com/ecomm/entity
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 * 
 * Description:
 * -------------
 * This class represents the COMPOSITE PRIMARY KEY for the 
 * UserRole entity. Since UserRole acts as a join table between 
 * User and Role, its primary key is a combination of:
 * 
 *  - userId (FK → User)
 *  - roleId (FK → Role)
 * 
 * Notes:
 * -------
 * - Annotated with @Embeddable so it can be embedded in UserRole.
 * - Must implement Serializable to allow JPA to handle it properly.
 * - Must override equals() and hashCode() for entity identity checks.
 * 
 * ============================================================
 */

package ecomm_backend.ecomm_backend.entity.user; // package where entities are stored

// ===============================
// Import Statements
// ===============================

import jakarta.persistence.Column;  
// @Column → defines database column mapping

import jakarta.persistence.Embeddable;  
// @Embeddable → marks this class as composite key holder

import java.io.Serializable;  
// Serializable → required for composite keys in JPA

import java.util.Objects;  
// Objects → utility for equals() and hashCode()

// ============================================================
// Class Declaration
// ============================================================

@Embeddable
public class UserRoleId implements Serializable {

    // ===============================
    // Field Declarations
    // ===============================

    @Column(name = "user_id")  
    // Maps to USER table's PK (id)
    private Long userId;

    @Column(name = "role_id")  
    // Maps to ROLE table's PK (id)
    private Long roleId;

    // ===============================
    // Constructors
    // ===============================

    public UserRoleId() {
        // Default constructor required by JPA
    }

    public UserRoleId(Long userId, Long roleId) {
        this.userId = userId;
        this.roleId = roleId;
    }

    // ===============================
    // Getters and Setters
    // ===============================

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    // ===============================
    // equals() and hashCode()
    // ===============================
    // These are mandatory for composite keys.
    // JPA uses them to identify entity uniqueness.

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserRoleId)) return false;
        UserRoleId that = (UserRoleId) o;
        return Objects.equals(userId, that.userId) &&
               Objects.equals(roleId, that.roleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, roleId);
    }
}
