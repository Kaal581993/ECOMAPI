/**
 * ================================================================
 * File: CategoryService.java
 * Location: ecomm_backend.ecomm_backend.service.product.category
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description:
 *     Service layer class that handles CRUD operations for ProductCategory entity.
 *     Acts as a bridge between Controller and Repository.
 *     Contains business logic related to product categories.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.service.product.category;

// ======================== Import Statements ========================
import ecomm_backend.ecomm_backend.entity.product.ProductCategory; 
// Entity class representing the product category table

import ecomm_backend.ecomm_backend.repository.product.CategoryRepository; 
// Repository interface for ProductCategory entity (DAO layer)

import org.springframework.stereotype.Service; 
// Marks this class as a Spring service component

import org.springframework.beans.factory.annotation.Autowired; 
// Allows dependency injection of repository

import java.util.List; 
// Used to return list of categories

import java.util.Optional; 
// Optional<T> avoids null pointer exceptions when fetching single entity

/**
 * ================================================================
 * Class: CategoryService
 * Purpose:
 *     Implements business logic and provides CRUD operations for ProductCategory.
 *     Uses CategoryRepository for persistence.
 * ================================================================
 */
@Service
public class CategoryService {

    // ======================== Field Declarations ========================
    private final CategoryRepository categoryRepository; 
    // Repository instance for database operations

    // ======================== Constructor Injection ========================
    @Autowired
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // ======================== CRUD Methods ========================

    /**
     * Create or update a category.
     * @param category The ProductCategory entity to be saved.
     * @return Saved ProductCategory entity.
     */
    public ProductCategory saveCategory(ProductCategory category) {
        // save() handles both insert (if new) and update (if ID exists)
        return categoryRepository.save(category);
    }

    /**
     * Retrieve all categories.
     * @return List of ProductCategory entities.
     */
    public List<ProductCategory> getAllCategories() {
        // findAll() fetches all records from product_category table
        return categoryRepository.findAll();
    }

    /**
     * Retrieve category by ID.
     * @param id Category ID.
     * @return Optional<ProductCategory> (empty if not found).
     */
    public Optional<ProductCategory> getCategoryById(Long id) {
        // findById returns Optional<ProductCategory> (prevents null issues)
        return categoryRepository.findById(id);
    }

    /**
     * Delete category by ID.
     * @param id Category ID to delete.
     */
    public void deleteCategory(Long id) {
        // Deletes category record if present
        categoryRepository.deleteById(id);
    }
}
