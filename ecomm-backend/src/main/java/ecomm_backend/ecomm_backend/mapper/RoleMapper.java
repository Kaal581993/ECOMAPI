/**
 * File: RoleMapper.java
 * Location: ecomm_backend.ecomm_backend.mapper
 * Author: Viral Prajapati
 * Date: 02-Sep-2025
 *
 * Description:
 * Stub mapper for Role entity ↔ RoleDTO conversions.
 * Currently supports ID-only mapping to prevent compile errors.
 */

package ecomm_backend.ecomm_backend.mapper;

import ecomm_backend.ecomm_backend.dto.user.RoleDTO;
import ecomm_backend.ecomm_backend.entity.role.Role;

public interface RoleMapper {

    // Map Role entity → RoleDTO (id only)
    static RoleDTO toDto(Role role) {
        if (role == null) return null;
        RoleDTO dto = new RoleDTO();
        dto.setId(role.getId());
        return dto;
    }

    // Map RoleDTO → Role entity (id only)
    static Role toEntity(RoleDTO dto) {
        if (dto == null) return null;
        Role role = new Role();
        role.setId(dto.getId());
        return role;
    }
}
