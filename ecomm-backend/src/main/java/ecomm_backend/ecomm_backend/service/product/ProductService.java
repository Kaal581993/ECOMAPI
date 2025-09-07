/**
 * File: ProductService.java
 * Location: ecomm_backend/ecomm_backend/service/product/
 * Author: Viral Prajapati
 * Date: 2025-08-30
 * Description: Service class for managing CRUD operations related to Product entity.
 *              Provides methods for creating, reading, updating, and deleting products.
 */

package ecomm_backend.ecomm_backend.service.product; 
// Service layer package for product module

// ================================
// Import Statements
// ================================
import org.springframework.beans.factory.annotation.Autowired; 
// Autowiring dependency injection

import org.springframework.stereotype.Service; 
// Marks this class as a Spring service component

import java.util.List; 
// Provides List interface for returning multiple entities

import java.util.Optional; 
// Represents optional values to avoid NullPointerException

import ecomm_backend.ecomm_backend.entity.product.Product; 
// Product entity model

import ecomm_backend.ecomm_backend.repository.product.ProductRepository; 
// Repository interface for Product entity


/**
 * ProductService
 * -------------------
 * Provides business logic implementation for Product entity.
 */
@Service
public class ProductService {

    // Injecting ProductRepository to access DB layer
    @Autowired
    private ProductRepository productRepository;

    /**
     * Create a new product
     * @param product Product entity object
     * @return Saved Product
     */
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    /**
     * Fetch all products
     * @return List of Product
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Fetch a product by ID
     * @param id Product ID
     * @return Optional<Product>
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    /**
     * Update existing product
     * @param id Product ID
     * @param updatedProduct Product object with updated fields
     * @return Updated Product
     */
    public Product updateProduct(Long id, Product updatedProduct) {
        return productRepository.findById(id)
                .map(existingProduct -> {
                    existingProduct.setName(updatedProduct.getName());
                    existingProduct.setDescription(updatedProduct.getDescription());
                    existingProduct.setPrice(updatedProduct.getPrice());
                    existingProduct.setCategory(updatedProduct.getCategory());
                    existingProduct.setSubCategory(updatedProduct.getSubCategory());
                    existingProduct.setActive(updatedProduct.getActive());
                    existingProduct.setTaxClass(updatedProduct.getTaxClass());
                    return productRepository.save(existingProduct);
                }).orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }

    /**
     * Delete a product by ID
     * @param id Product ID
     */
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
