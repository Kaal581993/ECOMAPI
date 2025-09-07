/**
 * ================================================================
 * File: CategoryRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/product/
 * 
 * Description:
 * Repository for managing ProductCategory entities in DB.
 * Provides CRUD + finder methods.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.repository.product;

import ecomm_backend.ecomm_backend.entity.product.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<ProductCategory, Long> {
    List<ProductCategory> findByActiveTrue();
    ProductCategory findByName(String name);
}