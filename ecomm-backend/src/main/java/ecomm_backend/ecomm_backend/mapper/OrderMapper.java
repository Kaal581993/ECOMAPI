/**
 * ================================================================
 * File: OrderMapper.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/mapper/OrderMapper.java
 * Author: Viral Prajapati
 * Created On: 2025-09-02
 * 
 * Description:
 * ----------------------------------------------------------------
 * This interface defines the mapper for converting between Order 
 * entities and their corresponding DTOs. For now, it is a stubbed 
 * mapper with minimal "id-only" mapping to maintain compile-safety 
 * and ensure nothing breaks while the full Order entity and DTO 
 * definitions are still pending.
 * 
 * The purpose of creating this stub is:
 *   1. Maintain consistency with other mappers (CartMapper, RoleMapper, etc.)
 *   2. Prevent compilation issues when services/controllers reference OrderMapper
 *   3. Provide a clean and extendable base for future detailed mapping
 * 
 * ================================================================
 */

package ecomm_backend.ecomm_backend.mapper; 
// Defines this interface as part of the mapper package in the backend project

// ================================================================
// Import Statements
// ================================================================

import org.mapstruct.Mapper; 
// @Mapper is provided by MapStruct, used to define an interface as a mapping component
// which generates implementation code at compile time

import org.mapstruct.Mapping; 
// Used to define explicit field mapping between source and target objects

import org.mapstruct.factory.Mappers; 
// Provides a factory for obtaining the mapper implementation (OrderMapper.INSTANCE)

// Placeholder imports for entity and DTO (to be defined later)
import ecomm_backend.ecomm_backend.entity.product.order.Order; 
// Order entity (to be created later under entity.product.order package)

import ecomm_backend.ecomm_backend.dto.order.OrderDTO; 
// Order Data Transfer Object (to be created later under dto package)

// ================================================================
// Interface Declaration
// ================================================================

@Mapper(componentModel = "spring")
public interface OrderMapper {
    // ================================================================
    // Static Instance
    // ================================================================
    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);
    // Provides a singleton-style access point to the mapper implementation

    // ================================================================
    // Mapping Methods
    // ================================================================

    /**
     * Maps only the "id" field from an Order entity to OrderDTO.
     * Future fields will be added once entity and DTO are finalized.
     *
     * @param order the source Order entity
     * @return OrderDTO with only the id field populated
     */
    @Mapping(target = "id", source = "id")
    OrderDTO toDTO(Order order);

    /**
     * Maps only the "id" field from an OrderDTO to Order entity.
     * Future fields will be added once entity and DTO are finalized.
     *
     * @param orderDTO the source Order Data Transfer Object
     * @return Order entity with only the id field populated
     */
    @Mapping(target = "id", source = "id")
    Order toEntity(OrderDTO orderDTO);
}
