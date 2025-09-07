/**
 * ================================================================
 * File: SpecItemRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/product/
 * 
 * Description:
 * Repository for managing SpecItem entities in DB.
 * Provides CRUD + finder methods.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.repository.product;

import ecomm_backend.ecomm_backend.entity.product.SpecItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpecItemRepository extends JpaRepository<SpecItem, Long> {
    List<SpecItem> findByProductId(Long productId);
    List<SpecItem> findByHeaderId(Long headerId);
    List<SpecItem> findByProductIdAndHeaderId(Long productId, Long headerId);
    List<SpecItem> findByProductIdOrderByHeaderSortOrderAscSortOrderAsc(Long productId);
}