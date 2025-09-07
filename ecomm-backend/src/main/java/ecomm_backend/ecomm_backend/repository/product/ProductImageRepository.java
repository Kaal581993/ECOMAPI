/**
 * ================================================================
 * File: ProductImageRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/product/
 * 
 * Description:
 * Repository for managing ProductImage entities in DB.
 * Provides CRUD + finder methods.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.repository.product;

import ecomm_backend.ecomm_backend.entity.product.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
    List<ProductImage> findByProductId(Long productId);
}