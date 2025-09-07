/**
 * ================================================================
 * File: SpecItem.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/entity/product/
 *
 * Description:
 * Represents an individual specification item for a product.
 * Belongs to a Product and a SpecHeader.
 * Stores a key/value pair with sort order.
 *
 * Extends: AuditableEntity (for createdAt, updatedAt, etc.)
 * ================================================================
 */
package ecomm_backend.ecomm_backend.entity.product;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import jakarta.persistence.*;

@Entity
@Table(
    name = "spec_items",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uq_spec_items_key_per_header_product",
            columnNames = {"product_id", "header_id", "spec_key"}
        )
    },
    indexes = {
        @Index(name = "ix_spec_items_product", columnList = "product_id"),
        @Index(name = "ix_spec_items_header", columnList = "header_id")
    }
)
@SequenceGenerator(
    name = "spec_item_seq",
    sequenceName = "spec_item_seq",
    allocationSize = 1
)
public class SpecItem extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "spec_item_seq")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "header_id", nullable = false)
    private SpecHeader header;

    @Column(name = "spec_key", nullable = false, length = 120)
    private String specKey;

    @Column(name = "spec_value", nullable = false, length = 1000)
    private String specValue;

    @Column(nullable = false)
    private Integer sortOrder = 0;

    // ==========================
    // Getters & Setters
    // ==========================
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public SpecHeader getHeader() { return header; }
    public void setHeader(SpecHeader header) { this.header = header; }

    public String getSpecKey() { return specKey; }
    public void setSpecKey(String specKey) { this.specKey = specKey; }

    public String getSpecValue() { return specValue; }
    public void setSpecValue(String specValue) { this.specValue = specValue; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
}
