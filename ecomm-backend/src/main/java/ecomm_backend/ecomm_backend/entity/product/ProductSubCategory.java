
/**
 * =====================================================================
 * File: Product.java
 * Location:src/main/java/ecomm_backend/ecomm_backend/entity/product/
 * 
 * Author: Viral Prajapati
 * Description: A detailed Flyway table initialization for ProductSubCategory    Table
 * ======================================================================
 * Code reviewed on: Sept 4, Thurs, 11:46 AM
 */

package ecomm_backend.ecomm_backend.entity.product;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(
    name = "product_sub_categories",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_subcat_name_per_category", columnNames = {"category_id", "name"})
    },
    indexes = {
        @Index(name = "ix_subcat_category", columnList = "category_id"),
        @Index(name = "ix_subcat_active", columnList = "active")
    }
)
@SequenceGenerator(name = "product_sub_category_seq", sequenceName = "product_sub_category_seq", allocationSize = 1)
public class ProductSubCategory extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_sub_category_seq")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private ProductCategory category;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Boolean active = Boolean.TRUE;

    @OneToMany(mappedBy = "subCategory", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Product> products = new LinkedHashSet<>();

    // Helpers
    public void addProduct(Product p) {
        if (p == null) return;
        products.add(p);
        p.setSubCategory(this);
    }

    public void removeProduct(Product p) {
        if (p == null) return;
        products.remove(p);
        p.setSubCategory(null);
    }

    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ProductCategory getCategory() { return category; }
    public void setCategory(ProductCategory category) { this.category = category; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public Set<Product> getProducts() { return products; }
    public void setProducts(Set<Product> products) { this.products = products; }
}
