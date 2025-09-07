/**
 * =====================================================================
 * File: Product.java
 * Location:src/main/java/ecomm_backend/ecomm_backend/entity/product/
 * 
 * Author: Viral Prajapati
 * Description: A detailed Flyway table initialization for SpecHeader    Table
 * ======================================================================
 * Code reviewed on: Sept 4, Thurs, 11:48 AM
 */





package ecomm_backend.ecomm_backend.entity.product;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(
    name = "spec_headers",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_spec_headers_name_per_product", columnNames = {"product_id", "name"})
    },
    indexes = {
        @Index(name = "ix_spec_headers_product", columnList = "product_id")
    }
)
@SequenceGenerator(name = "spec_header_seq", sequenceName = "spec_header_seq", allocationSize = 1)
public class SpecHeader extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "spec_header_seq")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false, length = 120)
    private String name; // e.g., "Display", "Fabric"

    @Column(nullable = false)
    private Integer sortOrder = 0;

    @OneToMany(mappedBy = "header", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<SpecItem> items = new LinkedHashSet<>();

    // Helpers
    public void addItem(SpecItem item) {
        if (item == null) return;
        items.add(item);
        item.setHeader(this);
        item.setProduct(this.product); // keep product sync
    }

    public void removeItem(SpecItem item) {
        if (item == null) return;
        items.remove(item);
        item.setHeader(null);
        item.setProduct(null);
    }

    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
    public Set<SpecItem> getItems() { return items; }
    public void setItems(Set<SpecItem> items) { this.items = items; }
}
