/**
 * ==============================================================
 * File: SubCategoryService.java
 * Location: ecomm_backend.ecomm_backend.service.product.category
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * 
 * Description:
 * Service layer for managing SubCategory entity operations.
 * Provides business logic for CRUD operations and acts as 
 * a mediator between controller and repository layer.
 * ==============================================================
 */

package ecomm_backend.ecomm_backend.service.product.category;

// ===============================
// Import Statements
// ===============================

import ecomm_backend.ecomm_backend.entity.product.ProductSubCategory;
// Represents the ProductSubCategory entity class

import ecomm_backend.ecomm_backend.repository.product.SubCategoryRepository;
// Repository interface for CRUD database operations on ProductSubCategory

import java.util.List;
// Provides List data structure for returning multiple ProductSubCategory objects

import java.util.Optional;
// Optional<T> is a container object introduced in Java 8 that may or may not contain a non-null value.
// It helps avoid null pointer exceptions by forcing explicit checks before accessing values.

import org.springframework.beans.factory.annotation.Autowired;
// Used to inject dependencies automatically in Spring

import org.springframework.stereotype.Service;
// Marks the class as a service component in Spring

/**
 * ==============================================================
 * Class: SubCategoryService
 * Purpose: Encapsulates business logic related to ProductSubCategory 
 * entities. Handles communication between controllers and repositories.
 * ==============================================================
 */
@Service
public class SubCategoryService {

    // Injecting SubCategoryRepository dependency
    @Autowired
    private SubCategoryRepository subCategoryRepository;

    /**
     * Fetch all subcategories from the database
     * @return List of ProductSubCategory objects
     */
    public List<ProductSubCategory> getAllSubCategories() {
        // Fetch all subcategories from DB
        return subCategoryRepository.findAll();
    }

    /**
     * Fetch a single subcategory by ID
     * @param id - ProductSubCategory ID
     * @return Optional containing ProductSubCategory if found
     */
    public Optional<ProductSubCategory> getSubCategoryById(Long id) {
        // Find subcategory by primary key
        return subCategoryRepository.findById(id);
    }

    /**
     * Create or update a subcategory
     * @param subCategory - ProductSubCategory object
     * @return Saved ProductSubCategory object
     */
    public ProductSubCategory saveSubCategory(ProductSubCategory subCategory) {
        // Save entity into DB (insert or update)
        return subCategoryRepository.save(subCategory);
    }

    /**
     * Delete a subcategory by ID
     * @param id - ProductSubCategory ID
     */
    public void deleteSubCategory(Long id) {
        // Delete subcategory from DB
        subCategoryRepository.deleteById(id);
    }
}
