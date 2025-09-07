/*
 * ============================================================================
 * File Name   : OrderItem.java
 * Location    : src/main/java/ecomm_backend/ecomm_backend/entity/product/order/OrderItem.java
 * Author      : Viral Prajapati
 * Created On  : 04-Sep-2025
 * Description : Represents a line item in an order. Each order can have multiple
 *               items linked to products. Extends AuditableEntity for audit fields.
 * ============================================================================
 */

package ecomm_backend.ecomm_backend.entity.product.order;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import ecomm_backend.ecomm_backend.entity.product.Product;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(
    name = "order_items",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_order_item", columnNames = {"order_id", "product_id"})
    },
    indexes = {
        @Index(name = "idx_order_item_order", columnList = "order_id"),
        @Index(name = "idx_order_item_product", columnList = "product_id"),
        @Index(name = "idx_order_item_total_price", columnList = "total_price")
    }
)
@SequenceGenerator(name = "order_items_seq", sequenceName = "order_items_seq", allocationSize = 1)
public class OrderItem extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "order_items_seq")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "unit_price", nullable = false, precision = 19, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "total_price", nullable = false, precision = 19, scale = 2)
    private BigDecimal totalPrice;

    // ---- Getters & Setters ----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
}
