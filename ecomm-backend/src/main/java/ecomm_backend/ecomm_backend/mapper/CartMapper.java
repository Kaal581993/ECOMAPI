/*
 * ============================================================================
 * File Name   : CartMapper.java
 * Location    : ecomm-backend/src/main/java/com/ecomm/mapper/CartMapper.java
 * Author      : Viral Prajapati
 * Created On  : 03-Sep-2025
 * Description : Mapper interface for converting between Cart entity and CartDTO.
 *               This interface uses MapStruct to generate boilerplate mapping code.
 *               For now, it provides minimal ID-only mappings to ensure compile safety
 *               while allowing future expansion without breaking code.
 * ============================================================================
 */

package ecomm_backend.ecomm_backend.mapper; // Defines this file's package for Cart-related DTO ↔ Entity mapping

// ========================== Import Statements ===============================

import org.mapstruct.Mapper; 
// @Mapper annotation is provided by MapStruct. It marks this interface as a mapper 
// and allows MapStruct to auto-generate an implementation at build time.

import org.mapstruct.Mapping; 
// @Mapping annotation defines how a source field maps to a target field explicitly.
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers; 
// Provides the factory method to access the generated implementation of this mapper.

import ecomm_backend.ecomm_backend.entity.product.order.Cart; 
// The Cart entity class from persistence layer (database model).

import ecomm_backend.ecomm_backend.dto.order.CartDTO; 
// The Cart Data Transfer Object (DTO), exposed via API layer, hiding internal details.

// ========================== Class Declaration ===============================

/**
 * CartMapper
 * ---------------------------------------------------------------------------
 * This interface defines mapping methods between the Cart entity and CartDTO.
 * - Ensures clean separation of concerns between persistence and API layers.
 * - Uses MapStruct for compile-time generation of type-safe mapping logic.
 * - Currently includes only minimal ID mappings (id-only) to ensure that code
 *   compiles safely and can be extended later to map more fields.
 */
// @Mapper
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CartMapper {

    // ====================== Instance Accessor =================================

    CartMapper INSTANCE = Mappers.getMapper(CartMapper.class);
    // Provides a globally accessible singleton instance of the generated mapper.
    // This avoids manual instantiation and ensures consistency across the app.

    // ====================== Mapping Methods ==================================

    /**
     * Converts a Cart entity into a CartDTO.
     * Currently maps only the ID field.
     * 
     * @param cart The Cart entity from database.
     * @return CartDTO with mapped ID field.
     */
    @Mapping(source = "id", target = "id")
    CartDTO toDto(Cart cart);

    /**
     * Converts a CartDTO into a Cart entity.
     * Currently maps only the ID field.
     * 
     * @param cartDTO The Cart Data Transfer Object from API.
     * @return Cart entity with mapped ID field.
     */
    @Mapping(source = "id", target = "id")
    Cart toEntity(CartDTO cartDTO);
}
