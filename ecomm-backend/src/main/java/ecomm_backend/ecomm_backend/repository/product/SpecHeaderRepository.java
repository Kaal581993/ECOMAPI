/**
 * ================================================================
 * File: SpecHeaderRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/product/
 * 
 * Description:
 * Repository for managing SpecHeader entities in DB.
 * Provides CRUD + finder methods.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.repository.product;

import ecomm_backend.ecomm_backend.entity.product.SpecHeader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpecHeaderRepository extends JpaRepository<SpecHeader, Long> {
    List<SpecHeader> findByProductId(Long productId);
    List<SpecHeader> findByProductIdOrderBySortOrder(Long productId);
}