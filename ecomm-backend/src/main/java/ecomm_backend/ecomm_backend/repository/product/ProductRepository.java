/**
 * ================================================================
 * File: ProductRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/product/
 * Author: Viral Prajapati
 * Description:
 * Repository for managing Product entities in DB.
 * Provides CRUD + finder methods.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.repository.product;

import ecomm_backend.ecomm_backend.entity.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActiveTrue();
    Optional<Product> findBySku(String sku);
}