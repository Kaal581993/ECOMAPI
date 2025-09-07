// ============================================================================
// File Name      : RoleDTO.java
// Location       : ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/user/RoleDTO.java
// Author         : Viral Prajapati
// Created Date   : 27-Aug-2025
// Description    : Data Transfer Object (DTO) for Role entity. This class is
//                  used to safely transfer role data between backend layers
//                  (controller → service → repository) and also towards the
//                  frontend (React.js). It prevents exposing the entire entity
//                  object directly and helps in controlling what information
//                  is shared.
// 
// Change History : 
//   - Initial creation of RoleDTO with id, name, and permissions.
//   - Chosen approach: Supports multiple roles per user, with expandable
//     design for permissions.
// ============================================================================

package ecomm_backend.ecomm_backend.dto.user;  
// Package declaration - Defines the namespace for DTOs related to authentication

// =============================== Import Statements ===============================

// Importing List interface to store multiple PermissionDTO objects
import java.util.List;  
// A generic interface in Java representing an ordered collection, used here 
// to maintain multiple permissions linked with a role.
// Importing Serializable interface so RoleDTO objects can be serialized 
// (useful in caching, API responses, distributed systems)
import java.io.Serializable;  

// =============================== Class Declaration ===============================

/**
 * RoleDTO
 * ----------------------------------------------------------------------------
 * This DTO class represents a Role in the system. 
 * Each role can have multiple permissions, which are encapsulated inside
 * PermissionDTO objects. Using DTOs instead of Entities prevents exposing
 * sensitive or unnecessary information to clients.
 */
public class RoleDTO implements Serializable {
    
    // =============================== Field Declarations ===============================
    
    private Long id;  
    // Unique identifier of the role (primary key in DB).
    // Using Long to match database ID type.
    
    private String name;  
    // Name of the role, e.g., "ROLE_ADMIN", "ROLE_CUSTOMER".
    // This is essential for authorization and access control.
    
    private List<PermissionDTO> permissions;  
    // A role can have multiple permissions, e.g., 
    // ROLE_ADMIN may have "ADD_PRODUCT", "DELETE_USER", etc.
    // Represented using PermissionDTO for clean exposure.
    
    // =============================== Constructors ===============================
    
    /**
     * Default no-argument constructor.
     * Required for frameworks like Jackson (JSON serialization/deserialization).
     */
    public RoleDTO() {
    }
    
    /**
     * Parameterized constructor to quickly create a RoleDTO object.
     * @param id          Role ID
     * @param name        Role Name
     * @param permissions List of associated permissions
     */
    public RoleDTO(Long id, String name, List<PermissionDTO> permissions) {
        this.id = id;
        this.name = name;
        this.permissions = permissions;
    }
    
    // =============================== Getter & Setter Methods ===============================
    
    /**
     * Gets the Role ID.
     * @return id of the role
     */
    public Long getId() {
        return id;
    }
    
    /**
     * Sets the Role ID.
     * @param id Role ID to set
     */
    public void setId(Long id) {
        this.id = id;
    }
    
    /**
     * Gets the Role Name.
     * @return name of the role
     */
    public String getName() {
        return name;
    }
    
    /**
     * Sets the Role Name.
     * @param name Role name to set
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Gets the permissions associated with this role.
     * @return list of PermissionDTO objects
     */
    public List<PermissionDTO> getPermissions() {
        return permissions;
    }
    
    /**
     * Sets the permissions for this role.
     * @param permissions List of permissions to set
     */
    public void setPermissions(List<PermissionDTO> permissions) {
        this.permissions = permissions;
    }
    
    // =============================== Utility Methods ===============================
    
    /**
     * Overriding toString() method for debugging/logging purposes.
     * @return string representation of RoleDTO
     */
    @Override
    public String toString() {
        return "RoleDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", permissions=" + permissions +
                '}';
    }
}
