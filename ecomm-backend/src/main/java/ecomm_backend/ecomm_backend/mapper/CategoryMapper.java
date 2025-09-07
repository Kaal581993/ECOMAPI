package ecomm_backend.ecomm_backend.mapper;

import ecomm_backend.ecomm_backend.dto.category.CategoryDTO;
import ecomm_backend.ecomm_backend.entity.product.ProductCategory;

/**
 * Stub mapper for Category entity ↔ CategoryDTO.
 * Only ID conversion to keep code safe.
 */
public interface CategoryMapper {

    static CategoryDTO toDto(ProductCategory category) {
        if (category == null) return null;
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        return dto;
    }

    static ProductCategory toEntity(CategoryDTO dto) {
        if (dto == null) return null;
        ProductCategory entity = new ProductCategory();
        entity.setId(dto.getId());
        return entity;
    }
}
