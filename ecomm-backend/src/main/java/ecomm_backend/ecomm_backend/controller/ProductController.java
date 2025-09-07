/**
 * ===========================================================
 * File: ProductController.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/controller/
 * Author: Kilo Code Assistant
 * Created On: 02-Sep-2025
 *
 * Description:
 * This controller exposes REST API endpoints for managing Products
 * in the eCommerce system. It follows a DTO-based approach to 
 * ensure proper data transfer between layers.
 *
 * Responsibilities:
 * - Create, Read, Update, Delete (CRUD) operations for Product entity
 * - Handles input via Product entity
 * - Delegates business logic to ProductService
 * - Returns standardized API responses
 * ===========================================================
 */

package ecomm_backend.ecomm_backend.controller; 
// Defines this class as part of the controller package inside ecomm_backend project

/* ===========================================================
 * Import Statements (with explanations)
 * ===========================================================
 */

import ecomm_backend.ecomm_backend.entity.product.Product; 
// Product entity model

import ecomm_backend.ecomm_backend.service.product.ProductService; 
// Service layer interface handling product-related operations

import org.springframework.beans.factory.annotation.Autowired; 
// Used for dependency injection of ProductService

import org.springframework.http.HttpStatus; 
// HTTP status codes for responses

import org.springframework.http.ResponseEntity; 
// Standard response wrapper for REST APIs

import org.springframework.web.bind.annotation.*; 
// REST Controller, mapping annotations (GetMapping, PostMapping, etc.)

import java.util.List; 
// Used for returning lists of Products in API responses

import java.util.Optional;
// Used for handling optional values

/* ===========================================================
 * Class Declaration
 * ===========================================================
 */

/**
 * ProductController
 *
 * This REST controller provides CRUD operations for products.
 * It acts as the entry point for API clients (like frontend React).
 */
@RestController
@RequestMapping("/api/products") // Base path for all product-related APIs
public class ProductController {

    /* ===========================================================
     * Field Declarations
     * ===========================================================
     */

    private final ProductService productService;  
    // Service dependency for business logic

    /* ===========================================================
     * Constructor Injection
     * ===========================================================
     */

    /**
     * Constructor-based injection of ProductService.
     * 
     * @param productService - service bean injected by Spring
     */
    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService; 
    }

    /* ===========================================================
     * API Endpoints
     * ===========================================================
     */

    /**
     * Create a new product.
     *
     * @param product Product entity object
     * @return ResponseEntity with created Product and HTTP 201 Created
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        // Call service layer to create new product
        Product createdProduct = productService.createProduct(product);
        // Return newly created product with HTTP status 201
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    /**
     * Get all products.
     *
     * @return ResponseEntity containing list of Products and HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        // Retrieve all products
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products); // Return HTTP 200 response
    }

    /**
     * Get product by ID.
     *
     * @param productId ID of the product to fetch
     * @return ResponseEntity containing Product or throws exception if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") Long productId) {
        // Retrieve product by ID
        Optional<Product> product = productService.getProductById(productId);
        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Update product details by ID.
     *
     * @param productId ID of the product to update
     * @param updatedProduct Product object with updated fields
     * @return ResponseEntity containing updated Product
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable("id") Long productId,
            @RequestBody Product updatedProduct) {
        // Update product via service
        try {
            Product product = productService.updateProduct(productId, updatedProduct);
            return ResponseEntity.ok(product);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Delete product by ID.
     *
     * @param productId ID of the product to delete
     * @return ResponseEntity with HTTP 204 No Content if successful
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable("id") Long productId) {
        // Delete product via service
        productService.deleteProduct(productId);
        // Return empty response with status 204
        return ResponseEntity.noContent().build();
    }
}
