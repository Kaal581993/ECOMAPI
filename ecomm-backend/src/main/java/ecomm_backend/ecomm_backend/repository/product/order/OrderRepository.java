/**
 * ================================================================
 * File: OrderRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/product/order/
 * 
 * Description:
 * Repository for managing Order entities in DB.
 * Provides CRUD operations for Order entities.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.repository.product.order;

import ecomm_backend.ecomm_backend.entity.product.order.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Additional finder methods can be added here as needed
}