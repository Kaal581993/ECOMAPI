/**
 * File: CartItemDTO.java
 * Package: ecomm_backend.ecomm_backend.dto.order
 * Author: Viral Prajapati
 * Date: 2025-08-29
 *
 * Purpose:
 *  - Represents one item inside a shopping cart.
 *  - Lightweight DTO for transport between frontend and backend.
 *  - Includes helper to compute line total from unitPrice * quantity.
 */
package ecomm_backend.ecomm_backend.dto.order;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;

public class CartItemDTO implements Serializable {

    private Long id; // cart-item id (optional, assigned by server)

    @NotNull(message = "productId is required")
    private Long productId;

    @NotNull(message = "quantity is required")
    @Positive(message = "quantity must be > 0")
    private Integer quantity;

    @NotNull(message = "unitPrice is required")
    private BigDecimal unitPrice; // price per unit

    private BigDecimal totalPrice; // computed (unitPrice * quantity)

    public CartItemDTO() {}

    public CartItemDTO(Long id, Long productId, Integer quantity, BigDecimal unitPrice) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        recalculateTotal();
    }

    // Recalculate total price based on quantity & unitPrice
    public void recalculateTotal() {
        if (unitPrice != null && quantity != null) {
            this.totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity));
        } else {
            this.totalPrice = BigDecimal.ZERO;
        }
    }

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
        recalculateTotal();
    }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        recalculateTotal();
    }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    @Override
    public String toString() {
        return "CartItemDTO{" +
                "id=" + id +
                ", productId=" + productId +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", totalPrice=" + totalPrice +
                '}';
    }
}
