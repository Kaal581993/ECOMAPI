/**
 * File: CartDTO.java
 * Package: ecomm_backend.ecomm_backend.dto.order
 * Author: Viral Prajapati
 * Date: 2025-08-29
 *
 * Purpose:
 *  - Represents a user's shopping cart.
 *  - Contains a list of CartItemDTO and helper to recalculate totals.
 */
package ecomm_backend.ecomm_backend.dto.order;

import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CartDTO implements Serializable {

    private Long id;

    @NotNull(message = "userId is required")
    private Long userId;

    private List<CartItemDTO> items = new ArrayList<>();

    private BigDecimal totalAmount = BigDecimal.ZERO;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CartDTO() {}

    public CartDTO(Long id, Long userId, List<CartItemDTO> items) {
        this.id = id;
        this.userId = userId;
        this.items = items == null ? new ArrayList<>() : items;
        recalculateTotal();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Recalculate cart total by summing item totals
    public void recalculateTotal() {
        BigDecimal total = BigDecimal.ZERO;
        if (items != null) {
            for (CartItemDTO it : items) {
                if (it.getTotalPrice() == null) it.recalculateTotal();
                total = total.add(it.getTotalPrice() == null ? BigDecimal.ZERO : it.getTotalPrice());
            }
        }
        this.totalAmount = total;
        this.updatedAt = LocalDateTime.now();
    }

    // Utility to add an item and recalc
    public void addItem(CartItemDTO item) {
        if (item != null) {
            item.recalculateTotal();
            this.items.add(item);
            recalculateTotal();
        }
    }

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public List<CartItemDTO> getItems() { return items; }
    public void setItems(List<CartItemDTO> items) { this.items = items; recalculateTotal(); }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "CartDTO{id=" + id + ", userId=" + userId + ", items=" + items + ", totalAmount=" + totalAmount + "}";
    }
}
