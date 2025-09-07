package ecomm_backend.ecomm_backend.mapper;

import ecomm_backend.ecomm_backend.dto.user.PermissionDTO;
import ecomm_backend.ecomm_backend.entity.role.Permission;

/**
 * Stub mapper for Permission entity ↔ PermissionDTO.
 * ID-only mapping for compile-safety.
 */
public interface PermissionMapper {

    static PermissionDTO toDto(Permission permission) {
        if (permission == null) return null;
        PermissionDTO dto = new PermissionDTO();
        dto.setId(permission.getId());
        dto.setName(permission.getName());
        dto.setDescription(permission.getDescription());
        return dto;
    }

    static Permission toEntity(PermissionDTO dto) {
        if (dto == null) return null;
        Permission entity = new Permission();
        // Note: ID is auto-generated, so we don't set it
        // Other fields could be set here if needed based on business requirements
        return entity;
    }
}
