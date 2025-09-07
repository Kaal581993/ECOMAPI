/**
 * ============================================================
 * File: TaxTypeDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/accounting/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * ============================================================
 * Description:
 * This class represents the Data Transfer Object (DTO) for TaxType.
 * It is used to transfer tax type data (e.g., VAT, GST, Sales Tax, etc.)
 * between the frontend, backend, and service layers without exposing the
 * actual entity. This helps maintain encapsulation and ensures security.
 *
 * Key Points:
 * - Contains only the required fields for transferring tax type information.
 * - No business logic is implemented here.
 * - Designed to be used alongside entity <TaxType.java>.
 * ============================================================
 */

package ecomm_backend.ecomm_backend.dto.accounting; 
// Defines the package location for Accounting DTOs

// ============================================================
// Import Statements
// ============================================================

import jakarta.validation.constraints.NotBlank;
// Ensures that certain string fields (like name) are not null or empty

import jakarta.validation.constraints.Size;
// Validates maximum or minimum string length to enforce constraints

import java.io.Serializable;
// Serializable is implemented to allow this DTO to be transmitted 
// across different JVMs or stored temporarily if needed

// ============================================================
// Class Declaration
// ============================================================

/**
 * TaxTypeDTO - DTO class for transferring tax type information.
 */
public class TaxTypeDTO implements Serializable {

    // ============================================================
    // Field Declarations
    // ============================================================

    private Long id;  
    // Unique identifier for the tax type (e.g., 1 = VAT, 2 = GST)

    @NotBlank(message = "Tax type name cannot be blank")
    @Size(max = 100, message = "Tax type name cannot exceed 100 characters")
    private String name;  
    // Name of the tax type (e.g., "VAT", "GST")

    @Size(max = 255, message = "Description cannot exceed 255 characters")
    private String description;  
    // Optional description of the tax type

    // ============================================================
    // Constructors
    // ============================================================

    public TaxTypeDTO() {
        // Default constructor for frameworks (Spring, Jackson, etc.)
    }

    public TaxTypeDTO(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // ============================================================
    // Getters and Setters
    // ============================================================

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

    // ============================================================
    // toString Method
    // ============================================================

    @Override
    public String toString() {
        return "TaxTypeDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
