/**
 * ================================================================
 * File: CategoryDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/category/
 * Author: Viral Prajapati
 * Created Date: 27-Aug-2025
 * Description: 
 *    Data Transfer Object (DTO) for representing product categories.
 *    Categories group products together for easy organization and 
 *    querying (e.g., Electronics, Clothing, Accessories).
 * 
 * Change History:
 *    1.0 - Initial Version (27-Aug-2025)
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.category; // Package for Category-related DTOs

// ===============================
// Import Statements
// ===============================
import jakarta.validation.constraints.NotBlank; 
// Ensures that string fields like categoryName cannot be null or empty

import jakarta.validation.constraints.Size; 
// Allows us to restrict string length, e.g., max 100 characters

import java.util.List; 
// Used if we want to send a list of sub-categories or product IDs under this category

/**
 * ================================================================
 * Class: CategoryDTO
 * Purpose: 
 *    - Acts as a lightweight object to transfer category data
 *      between backend and frontend.
 *    - Avoids exposing JPA entities directly.
 * ================================================================
 */
public class CategoryDTO {

    // ===============================
    // Field Declarations
    // ===============================

    private Long id;  
    // Unique identifier of the category (Primary Key from DB)

    @NotBlank(message = "Category name is required")
    @Size(max = 100, message = "Category name must not exceed 100 characters")
    private String categoryName;  
    // Human-readable name of the category (e.g., "Electronics")

    @Size(max = 255, message = "Description must not exceed 255 characters")
    private String description;  
    // Optional: description of the category (e.g., "All electronic items")

    private List<Long> productIds;  
    // List of product IDs belonging to this category (instead of full Product entity)

    // ===============================
    // Constructors
    // ===============================

    public CategoryDTO() {
        // Default constructor
    }

    public CategoryDTO(Long id, String categoryName, String description, List<Long> productIds) {
        this.id = id;
        this.categoryName = categoryName;
        this.description = description;
        this.productIds = productIds;
    }

    // ===============================
    // Getters and Setters
    // ===============================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Long> getProductIds() {
        return productIds;
    }

    public void setProductIds(List<Long> productIds) {
        this.productIds = productIds;
    }

    // ===============================
    // toString (For Debugging)
    // ===============================
    @Override
    public String toString() {
        return "CategoryDTO{" +
                "id=" + id +
                ", categoryName='" + categoryName + '\'' +
                ", description='" + description + '\'' +
                ", productIds=" + productIds +
                '}';
    }
}
