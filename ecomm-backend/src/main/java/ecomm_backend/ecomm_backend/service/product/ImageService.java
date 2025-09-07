/**
 * ================================================================
 * File: ImageService.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/service/product
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description: Service layer class for handling business logic 
 * related to Product Images in the eCommerce system.
 * Provides CRUD operations, validations, and interaction with
 * ProductImageRepository for persistence.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.service.product;

// ================================================================
// Import Statements
// ================================================================

import ecomm_backend.ecomm_backend.entity.product.ProductImage;
// Correct entity import

import ecomm_backend.ecomm_backend.repository.product.ProductImageRepository;
// Repository for ProductImage entity

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// ================================================================
// Class Declaration
// ================================================================

/**
 * ImageService class provides business logic for managing
 * product images including CRUD operations.
 */
@Service
public class ImageService {

    private final ProductImageRepository productImageRepository;

    @Autowired
    public ImageService(ProductImageRepository productImageRepository) {
        this.productImageRepository = productImageRepository;
    }

    // Create or Save a new product image
    public ProductImage saveImage(ProductImage image) {
        return productImageRepository.save(image);
    }

    // Get all product images
    public List<ProductImage> getAllImages() {
        return productImageRepository.findAll();
    }

    // Get a single product image by ID
    public Optional<ProductImage> getImageById(Long id) {
        return productImageRepository.findById(id);
    }

    // Update a product image
    public ProductImage updateImage(Long id, ProductImage updatedImage) {
        return productImageRepository.findById(id).map(existingImage -> {
            existingImage.setUrl(updatedImage.getUrl());
            existingImage.setAltText(updatedImage.getAltText());
            existingImage.setProduct(updatedImage.getProduct());
            return productImageRepository.save(existingImage);
        }).orElse(null);
    }

    // Delete a product image
    public boolean deleteImage(Long id) {
        if (productImageRepository.existsById(id)) {
            productImageRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
