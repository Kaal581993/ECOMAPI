/*
 * File: OrderDTO.java
 * Location: ecomm_backend/ecomm_backend/entity/product/order
 * Author: Viral Prajapati
 * Date: 02-Sep-2025
 *
 * Description:
 * Base Data Transfer Object (DTO) for Order.
 * Currently contains only the order ID.
 * Will later include product list, user details, total price, status, etc.
 */

package ecomm_backend.ecomm_backend.dto.order;

public class OrderDTO {

    private Long id; // Order identifier
    private Long customerId;
    private String status;

    // ---- Getters and Setters ----
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
