/**
 * ================================================================
 * File: SubCategoryRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/product/
 * 
 * Description:
 * Repository for managing ProductSubCategory entities in DB.
 * Provides CRUD + finder methods.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.repository.product;

import ecomm_backend.ecomm_backend.entity.product.ProductSubCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubCategoryRepository extends JpaRepository<ProductSubCategory, Long> {
    List<ProductSubCategory> findByActiveTrue();
    List<ProductSubCategory> findByCategoryId(Long categoryId);
    ProductSubCategory findByNameAndCategoryId(String name, Long categoryId);
}