package ecomm_backend.ecomm_backend.entity.product;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import jakarta.persistence.*;

@Entity
@Table(
    name = "product_images",
    indexes = {
        @Index(name = "ix_product_images_product", columnList = "product_id")
    }
)
@SequenceGenerator(name = "product_image_seq", sequenceName = "product_image_seq", allocationSize = 1)
public class ProductImage extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_image_seq")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false, length = 1024)
    private String url;

    @Column(length = 255)
    private String altText;

    @Column(nullable = false)
    private Integer sortOrder = 0;

    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getAltText() { return altText; }
    public void setAltText(String altText) { this.altText = altText; }
    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
}
