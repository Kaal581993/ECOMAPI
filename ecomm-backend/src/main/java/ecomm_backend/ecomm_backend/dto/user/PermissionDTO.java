/**
 * ================================================================
 * File: PermissionDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/auth/
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 * Description:
 *   Data Transfer Object (DTO) for transferring Permission data between
 *   backend and frontend layers. Prevents exposing sensitive or unnecessary
 *   internal details of the Permission entity. Used mainly inside RoleDTO.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.user;   // Package location

// Import Statements
import java.io.Serializable;  
// Serializable is implemented so DTOs can be easily transferred over the network if required.

/**
 * Class: PermissionDTO
 * Purpose:
 *   - Represents a simplified view of the Permission entity.
 *   - Contains only required fields for API responses and requests.
 *   - Will be nested inside RoleDTO for user-role-permission mappings.
 */
public class PermissionDTO implements Serializable {

    // ===========================
    // Field Declarations
    // ===========================

    private Long id;                // Unique identifier of the permission
    private String name;            // Name of the permission (e.g., "PRODUCT_CREATE")
    private String description;     // Human-readable explanation of the permission

    // ===========================
    // Constructors
    // ===========================

    /**
     * Default constructor
     */
    public PermissionDTO() {}

    /**
     * Parameterized constructor
     *
     * @param id          unique ID of the permission
     * @param name        name of the permission
     * @param description description of the permission
     */
    public PermissionDTO(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // ===========================
    // Getter and Setter Methods
    // ===========================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    // ===========================
    // Utility Methods
    // ===========================

    @Override
    public String toString() {
        return "PermissionDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
