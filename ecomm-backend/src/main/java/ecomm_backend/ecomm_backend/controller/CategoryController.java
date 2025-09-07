/**
 * ===========================================================
 * File: CategoryController.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/controller/
 * Author: Kilo Code Assistant
 * Created On: 02-Sep-2025
 *
 * Description:
 * This controller exposes REST API endpoints for managing Product Categories
 * in the eCommerce system. It follows a DTO-based approach to 
 * ensure proper data transfer between layers.
 *
 * Responsibilities:
 * - Create, Read, Update, Delete (CRUD) operations for ProductCategory entity
 * - Handles input via ProductCategory entity
 * - Delegates business logic to CategoryService
 * - Returns standardized API responses
 * ===========================================================
 */

package ecomm_backend.ecomm_backend.controller; 
// Defines this class as part of the controller package inside ecomm_backend project

/* ===========================================================
 * Import Statements (with explanations)
 * ===========================================================
 */

import ecomm_backend.ecomm_backend.entity.product.ProductCategory; 
// ProductCategory entity model

import ecomm_backend.ecomm_backend.service.product.category.CategoryService; 
// Service layer interface handling category-related operations

import org.springframework.beans.factory.annotation.Autowired; 
// Used for dependency injection of CategoryService

import org.springframework.http.HttpStatus; 
// HTTP status codes for responses

import org.springframework.http.ResponseEntity; 
// Standard response wrapper for REST APIs

import org.springframework.web.bind.annotation.*; 
// REST Controller, mapping annotations (GetMapping, PostMapping, etc.)

import java.util.List; 
// Used for returning lists of Categories in API responses

import java.util.Optional;
// Used for handling optional values

/* ===========================================================
 * Class Declaration
 * ===========================================================
 */

/**
 * CategoryController
 *
 * This REST controller provides CRUD operations for product categories.
 * It acts as the entry point for API clients (like frontend React).
 */
@RestController
@RequestMapping("/api/categories") // Base path for all category-related APIs
public class CategoryController {

    /* ===========================================================
     * Field Declarations
     * ===========================================================
     */

    private final CategoryService categoryService;  
    // Service dependency for business logic

    /* ===========================================================
     * Constructor Injection
     * ===========================================================
     */

    /**
     * Constructor-based injection of CategoryService.
     * 
     * @param categoryService - service bean injected by Spring
     */
    @Autowired
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService; 
    }

    /* ===========================================================
     * API Endpoints
     * ===========================================================
     */

    /**
     * Create a new category.
     *
     * @param category ProductCategory entity object
     * @return ResponseEntity with created ProductCategory and HTTP 201 Created
     */
    @PostMapping
    public ResponseEntity<ProductCategory> createCategory(@RequestBody ProductCategory category) {
        // Call service layer to create new category
        ProductCategory createdCategory = categoryService.saveCategory(category);
        // Return newly created category with HTTP status 201
        return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
    }

    /**
     * Get all categories.
     *
     * @return ResponseEntity containing list of ProductCategories and HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<ProductCategory>> getAllCategories() {
        // Retrieve all categories
        List<ProductCategory> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories); // Return HTTP 200 response
    }

    /**
     * Get category by ID.
     *
     * @param categoryId ID of the category to fetch
     * @return ResponseEntity containing ProductCategory or throws exception if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductCategory> getCategoryById(@PathVariable("id") Long categoryId) {
        // Retrieve category by ID
        Optional<ProductCategory> category = categoryService.getCategoryById(categoryId);
        if (category.isPresent()) {
            return ResponseEntity.ok(category.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Update category details by ID.
     *
     * @param categoryId ID of the category to update
     * @param updatedCategory ProductCategory object with updated fields
     * @return ResponseEntity containing updated ProductCategory
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductCategory> updateCategory(
            @PathVariable("id") Long categoryId,
            @RequestBody ProductCategory updatedCategory) {
        // Set the ID to ensure we're updating the correct entity
        updatedCategory.setId(categoryId);
        // Update category via service
        ProductCategory category = categoryService.saveCategory(updatedCategory);
        return ResponseEntity.ok(category);
    }

    /**
     * Delete category by ID.
     *
     * @param categoryId ID of the category to delete
     * @return ResponseEntity with HTTP 204 No Content if successful
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("id") Long categoryId) {
        // Delete category via service
        categoryService.deleteCategory(categoryId);
        // Return empty response with status 204
        return ResponseEntity.noContent().build();
    }
}
