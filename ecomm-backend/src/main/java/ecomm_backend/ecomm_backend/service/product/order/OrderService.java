/**
 * File: OrderService.java
 * Location: ecomm_backend.ecomm_backend.service.product.order
 * Author: Viral Prajapati
 * Date: 2025-09-02
 * 
 * Service interface for handling Orders in the system.
 * Provides CRUD, checkout, and status update operations.
 */

package ecomm_backend.ecomm_backend.service.product.order;

import ecomm_backend.ecomm_backend.dto.order.OrderDTO;
import java.util.List;

public interface OrderService {

    OrderDTO createOrder(OrderDTO orderDTO);

    OrderDTO getOrderById(Long id);

    List<OrderDTO> getAllOrders();

    OrderDTO updateOrder(Long id, OrderDTO orderDTO);

    void deleteOrder(Long id);

    OrderDTO checkout(Long customerId);

    OrderDTO updateStatus(Long orderId, String status);
}
