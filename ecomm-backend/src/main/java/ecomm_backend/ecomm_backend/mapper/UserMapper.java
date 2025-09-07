/**
 * ================================================================
 * File: UserMapper.java
 * Location: ecomm-backend/src/main/java/com/ecomm_backend/ecomm_backend/mapper/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description:
 *     Mapper utility class for converting between User entity and DTOs.
 *     Keeps conversion logic clean and separate from service layer.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.mapper;

// Mapper package

// ===============================
// Import Statements
// ===============================

import ecomm_backend.ecomm_backend.entity.user.User; 
// User entity (DB model)

import ecomm_backend.ecomm_backend.dto.user.UserDTO; 
// Data Transfer Object for safe output

import ecomm_backend.ecomm_backend.dto.user.UserCreateRequestDTO; 
// DTO for user creation

import ecomm_backend.ecomm_backend.dto.user.UserUpdateRequestDTO;
// DTO for user update

import java.util.stream.Collectors;
// For stream operations in toDTO method

/**
 * ================================================================
 * Class: UserMapper
 * Purpose:
 *     Provides static methods for mapping User ↔ DTOs.
 * ================================================================
 */
public class UserMapper {

    /**
     * Converts User entity → UserDTO.
     * @param user - The User entity.
     * @return UserDTO - Safe DTO without sensitive fields like password.
     */
    public static UserDTO toDTO(User user) {
        if (user == null) {
            return null;
        }
        return new UserDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getName(),
                user.getRoles().stream().map(userRole -> userRole.getRole().getName()).collect(Collectors.toSet()),
                user.getCreatedAt(),
                user.getModifiedAt(),
                user.getLastLoginAt(),
                user.isEnabled()
        );
    }

    /**
     * Converts UserCreateRequestDTO → User entity.
     * @param dto - DTO with new user details.
     * @return User entity for persistence.
     */
    public static User toEntity(UserCreateRequestDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setName(dto.getName());
        user.setPassword(dto.getPassword()); // Will be encoded in service
        return user;
    }

    /**
     * Updates User entity fields using UserUpdateRequestDTO.
     * @param user - Existing User entity.
     * @param dto - DTO with updated fields.
     * @return Updated User entity.
     */
    public static User updateEntity(User user, UserUpdateRequestDTO dto) {
        if (dto.getEmail() != null) user.setEmail(dto.getEmail());
        if (dto.getName() != null) user.setName(dto.getName());
        if (dto.getPassword() != null) user.setPassword(dto.getPassword());
        return user;
    }
}
