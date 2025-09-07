package ecomm_backend.ecomm_backend.entity.product;

import java.util.LinkedHashSet;
import java.util.Set;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "product_categories",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_product_categories_name", columnNames = {"name"})
    },
    indexes = {
        @Index(name = "ix_product_categories_active", columnList = "active")
    }
)
public class ProductCategory extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Boolean active = Boolean.TRUE;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ProductSubCategory> subCategories = new LinkedHashSet<>();

    // Helpers
    public void addSubCategory(ProductSubCategory sc) {
        if (sc == null) return;
        subCategories.add(sc);
        sc.setCategory(this);
    }

    public void removeSubCategory(ProductSubCategory sc) {
        if (sc == null) return;
        subCategories.remove(sc);
        sc.setCategory(null);
    }

    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public Set<ProductSubCategory> getSubCategories() { return subCategories; }
    public void setSubCategories(Set<ProductSubCategory> subCategories) { this.subCategories = subCategories; }
}
