/**
 * File: OrderStatus.java
 * Location: ecomm_backend.ecomm_backend.entity.product.order
 * Author: Viral Prajapati
 * Date: 2025-09-02
 * 
 * Enum for defining allowed order statuses in the system.
 */

package ecomm_backend.ecomm_backend.entity.product.order;

public enum OrderStatus {
    PENDING,
    PAID,
    SHIPPED,
    DELIVERED,
    CANCELLED,
    REFUNDED
}
