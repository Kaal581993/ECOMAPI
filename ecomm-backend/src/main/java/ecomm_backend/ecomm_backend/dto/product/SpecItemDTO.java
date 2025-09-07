/**
 * ================================================================
 * File: SpecItemDTO.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/dto/product/
 * Author: Viral Prajapati
 * Date: 2025-08-29
 *
 * Description:
 *   DTO for a specification item (e.g., key-value under a header).
 *   Example: Header = "Display", Item = { key = "Size", value = "6.5 inch" }.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.dto.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class SpecItemDTO implements Serializable {

    private Long id;

    @NotBlank(message = "Specification key is required")
    @Size(max = 100, message = "Specification key must be ≤ 100 characters")
    private String key;

    @NotBlank(message = "Specification value is required")
    @Size(max = 255, message = "Specification value must be ≤ 255 characters")
    private String value;

    private Long headerId; // reference to SpecHeader

    public SpecItemDTO() {}

    public SpecItemDTO(Long id, String key, String value, Long headerId) {
        this.id = id;
        this.key = key;
        this.value = value;
        this.headerId = headerId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public Long getHeaderId() { return headerId; }
    public void setHeaderId(Long headerId) { this.headerId = headerId; }

    @Override
    public String toString() {
        return "SpecItemDTO{" +
                "id=" + id +
                ", key='" + key + '\'' +
                ", value='" + value + '\'' +
                ", headerId=" + headerId +
                '}';
    }
}
