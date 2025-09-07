/**
 * ================================================================
 * File: SubCategoryDTO.java
 * Location: src/main/java/com/ecomm/dto
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 * 
 * Description:
 * This class represents the Data Transfer Object (DTO) for SubCategory.
 * It is used to expose only necessary information about SubCategory 
 * entities in API responses while hiding sensitive/internal details.
 * 
 * SubCategoryDTO contains:
 * - Unique identifier of the subcategory
 * - Name of the subcategory
 * - Reference to its parent Category (through CategoryDTO)
 * 
 * DTOs are lightweight objects designed for data exchange between 
 * the backend and the frontend without exposing the actual entity 
 * implementation.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.category; 
// Package where all DTO classes are placed

import jakarta.validation.constraints.NotBlank; 
// Ensures that the subcategory name is not null or empty

import jakarta.validation.constraints.NotNull; 
// Ensures that the parent category reference is always provided

/**
 * ================================================================
 * Class: SubCategoryDTO
 * Purpose:
 * Represents a simplified version of the SubCategory entity, 
 * designed to transfer data across different application layers. 
 * It avoids exposing entity-level details like relationships, 
 * lazy loading, or persistence annotations.
 * ================================================================
 */
public class SubCategoryDTO {

    // ================================================================
    // Field Declarations
    // ================================================================

    private Long id;  
    // Unique identifier for the SubCategory (DTO level)

    @NotBlank(message = "SubCategory name cannot be blank")
    private String name;  
    // Name of the SubCategory, must not be empty

    @NotNull(message = "Parent Category cannot be null")
    private CategoryDTO category;  
    // Parent category reference, always required

    // ================================================================
    // Constructors
    // ================================================================

    /**
     * Default constructor.
     * Required for frameworks (e.g., Jackson) that use reflection
     * for object creation.
     */
    public SubCategoryDTO() {}

    /**
     * Parameterized constructor to create a SubCategoryDTO 
     * with all required fields.
     *
     * @param id       Unique identifier for SubCategory
     * @param name     Name of the SubCategory
     * @param category Parent CategoryDTO object
     */
    public SubCategoryDTO(Long id, String name, CategoryDTO category) {
        this.id = id;
        this.name = name;
        this.category = category;
    }

    // ================================================================
    // Getter and Setter Methods
    // ================================================================

    public Long getId() {
        return id;  
        // Returns the SubCategory unique identifier
    }

    public void setId(Long id) {
        this.id = id;  
        // Sets the SubCategory unique identifier
    }

    public String getName() {
        return name;  
        // Returns the SubCategory name
    }

    public void setName(String name) {
        this.name = name;  
        // Sets the SubCategory name
    }

    public CategoryDTO getCategory() {
        return category;  
        // Returns the parent CategoryDTO
    }

    public void setCategory(CategoryDTO category) {
        this.category = category;  
        // Sets the parent CategoryDTO
    }
}
