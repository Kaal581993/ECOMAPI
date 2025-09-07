
/**
 * =====================================================================
 * File: Product.java
 * Location:src/main/java/ecomm_backend/ecomm_backend/entity/product/
 * 
 * Author: Viral Prajapati
 * Description: A detailed Flyway table initialization for Product Table
 * ======================================================================
 * Code reviewed on: Sept 4, Thurs, 11:35 AM
 */

package ecomm_backend.ecomm_backend.entity.product;

import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Set;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "products",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_products_sku", columnNames = {"sku"})
    },
    indexes = {
        @Index(name = "ix_products_category", columnList = "category_id"),
        @Index(name = "ix_products_subcategory", columnList = "sub_category_id"),
        @Index(name = "ix_products_active", columnList = "active")
    }
)
public class Product extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 64)
    private String sku;

    @Column(nullable = false, length = 180)
    private String name;

    @Column(length = 4000)
    private String description;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal price;

    @Column(length = 64)
    private String taxClass; // optional; or link later to TaxType/TaxRate

    @Column(nullable = false)
    private Boolean active = Boolean.TRUE;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private ProductCategory category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_category_id")
    private ProductSubCategory subCategory;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ProductImage> images = new LinkedHashSet<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<SpecHeader> specHeaders = new LinkedHashSet<>();

    // Helpers
    public void addImage(ProductImage img) {
        if (img == null) return;
        images.add(img);
        img.setProduct(this);
    }

    public void removeImage(ProductImage img) {
        if (img == null) return;
        images.remove(img);
        img.setProduct(null);
    }

    public void addSpecHeader(SpecHeader header) {
        if (header == null) return;
        specHeaders.add(header);
        header.setProduct(this);
    }

    public void removeSpecHeader(SpecHeader header) {
        if (header == null) return;
        specHeaders.remove(header);
        header.setProduct(null);
    }

    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getTaxClass() { return taxClass; }
    public void setTaxClass(String taxClass) { this.taxClass = taxClass; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public ProductCategory getCategory() { return category; }
    public void setCategory(ProductCategory category) { this.category = category; }
    public ProductSubCategory getSubCategory() { return subCategory; }
    public void setSubCategory(ProductSubCategory subCategory) { this.subCategory = subCategory; }
    public Set<ProductImage> getImages() { return images; }
    public void setImages(Set<ProductImage> images) { this.images = images; }
    public Set<SpecHeader> getSpecHeaders() { return specHeaders; }
    public void setSpecHeaders(Set<SpecHeader> specHeaders) { this.specHeaders = specHeaders; }
}
