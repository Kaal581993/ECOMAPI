package ecomm_backend.ecomm_backend.mapper;

import ecomm_backend.ecomm_backend.dto.product.ProductDTO;
import ecomm_backend.ecomm_backend.entity.product.Product;

/**
 * Stub mapper for Product entity ↔ ProductDTO.
 * ID-only mapping for now.
 */
public interface ProductMapper {

    static ProductDTO toDto(Product product) {
        if (product == null) return null;
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        return dto;
    }

    static Product toEntity(ProductDTO dto) {
        if (dto == null) return null;
        Product entity = new Product();
        entity.setId(dto.getId());
        return entity;
    }
}
