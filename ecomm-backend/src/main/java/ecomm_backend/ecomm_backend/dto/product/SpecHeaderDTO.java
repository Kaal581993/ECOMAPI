/**
 * ================================================================
 * File: SpecHeaderDTO.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/dto/product/
 * Author: Viral Prajapati
 * Date: 2025-08-29
 *
 * Description:
 *   DTO for a specification header (e.g., "Display", "Fabric").
 *   Kept minimal per plan: id + name.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.dto.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class SpecHeaderDTO implements Serializable {

    private Long id;

    @NotBlank(message = "Specification header name is required")
    @Size(max = 100, message = "Specification header name must be ≤ 100 characters")
    private String name;

    public SpecHeaderDTO() {}

    public SpecHeaderDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "SpecHeaderDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
