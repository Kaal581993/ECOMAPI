

/**
 * ================================================================
 * File: ProductDTO.java
 * Location: com.ecomm.dto
 * Author: Viral Prajapati
 * Date: 29-Aug-2025
 * Description: 
 *   - This Data Transfer Object (DTO) is used to carry Product data 
 *     between backend layers (Entities → Services → Controllers → API).
 *   - Unlike the Entity class, this DTO hides database-specific 
 *     annotations and focuses on data representation for REST APIs.
 *   - Includes associated CategoryDTO, SubCategoryDTO, SpecHeaderDTO, 
 *     and SpecItemDTO to provide hierarchical product information.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.product; // Package for all Data Transfer Objects (DTOs)

import java.math.BigDecimal;
// BigDecimal is preferred for money/price to avoid floating-point precision issues

import java.util.List;
// List is used to represent multiple associated DTOs (e.g., specs, items)

import java.time.LocalDateTime;
// LocalDateTime is used for capturing creation and update timestamps

import ecomm_backend.ecomm_backend.dto.category.CategoryDTO;
// CategoryDTO is used to represent the product's category

import ecomm_backend.ecomm_backend.dto.category.SubCategoryDTO;
// SubCategoryDTO is used to represent the product's sub-category

/**
 * ================================================================
 * Class: ProductDTO
 * Purpose:
 *   - Represents the product in API responses and requests.
 *   - Helps avoid exposing Entity details directly to clients.
 *   - Encapsulates relations like Category, SubCategory, Specifications.
 * ================================================================
 */
public class ProductDTO {

    // ---------------------------
    // Basic Product Information
    // ---------------------------

    private Long id; 
    // Unique identifier of the product

    private String name; 
    // Name/title of the product

    private String description; 
    // Detailed description of the product

    private BigDecimal price; 
    // Price of the product, stored as BigDecimal for accuracy

    private Integer stockQuantity; 
    // Quantity available in stock

    private Boolean active; 
    // Whether the product is currently active/listed

    // ---------------------------
    // Associations
    // ---------------------------

    private CategoryDTO category; 
    // Reference to the category DTO (parent category)

    private SubCategoryDTO subCategory; 
    // Reference to the sub-category DTO (child category)

    private List<SpecHeaderDTO> specHeaders; 
    // List of specification headers (e.g., "Display", "Battery")

    private List<SpecItemDTO> specItems; 
    // List of specification items (e.g., "Screen Size: 6.5 inch")

    // ---------------------------
    // Audit Information
    // ---------------------------

    private String createdBy; 
    // User who created the product

    private String modifiedBy; 
    // User who last modified the product

    private LocalDateTime createdAt; 
    // Timestamp of product creation

    private LocalDateTime updatedAt; 
    // Timestamp of last update

    // ---------------------------
    // Constructors
    // ---------------------------

    public ProductDTO() {
        // Default constructor
    }

    public ProductDTO(Long id, String name, String description, BigDecimal price, Integer stockQuantity,
                      Boolean active, CategoryDTO category, SubCategoryDTO subCategory,
                      List<SpecHeaderDTO> specHeaders, List<SpecItemDTO> specItems,
                      String createdBy, String modifiedBy,
                      LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.active = active;
        this.category = category;
        this.subCategory = subCategory;
        this.specHeaders = specHeaders;
        this.specItems = specItems;
        this.createdBy = createdBy;
        this.modifiedBy = modifiedBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // ---------------------------
    // Getters and Setters
    // ---------------------------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public CategoryDTO getCategory() { return category; }
    public void setCategory(CategoryDTO category) { this.category = category; }

    public SubCategoryDTO getSubCategory() { return subCategory; }
    public void setSubCategory(SubCategoryDTO subCategory) { this.subCategory = subCategory; }

    public List<SpecHeaderDTO> getSpecHeaders() { return specHeaders; }
    public void setSpecHeaders(List<SpecHeaderDTO> specHeaders) { this.specHeaders = specHeaders; }

    public List<SpecItemDTO> getSpecItems() { return specItems; }
    public void setSpecItems(List<SpecItemDTO> specItems) { this.specItems = specItems; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getModifiedBy() { return modifiedBy; }
    public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
