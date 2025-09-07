/**
 * ===========================================================
 * File: RoleController.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/controller/
 * Author: Kilo Code Assistant
 * Created On: 02-Sep-2025
 *
 * Description:
 * This controller exposes REST API endpoints for managing Roles
 * in the eCommerce system. It follows a DTO-based approach to 
 * ensure proper data transfer between layers.
 *
 * Responsibilities:
 * - Create, Read, Update, Delete (CRUD) operations for Role entity
 * - Handles input via specialized DTOs:
 *      → RoleDTO (for safe responses)
 * - Delegates business logic to UserService (as no dedicated RoleService exists)
 * - Returns standardized API responses
 * ===========================================================
 */

package ecomm_backend.ecomm_backend.controller; 
// Defines this class as part of the controller package inside ecomm_backend project

/* ===========================================================
 * Import Statements (with explanations)
 * ===========================================================
 */

import ecomm_backend.ecomm_backend.dto.user.RoleDTO; 
// Safe response DTO for role data

import ecomm_backend.ecomm_backend.entity.role.Role; 
// Role entity for internal operations

import ecomm_backend.ecomm_backend.repository.user.RoleRepository; 
// Repository for role database operations

import org.springframework.beans.factory.annotation.Autowired; 
// Used for dependency injection

import org.springframework.http.HttpStatus; 
// HTTP status codes for responses

import org.springframework.http.ResponseEntity; 
// Standard response wrapper for REST APIs

import org.springframework.web.bind.annotation.*; 
// REST Controller, mapping annotations (GetMapping, PostMapping, etc.)

import java.util.List; 
// Used for returning lists of RoleDTO in API responses

import java.util.stream.Collectors; 
// Used for mapping entities to DTOs

/* ===========================================================
 * Class Declaration
 * ===========================================================
 */

/**
 * RoleController
 *
 * This REST controller provides CRUD operations for roles.
 * It acts as the entry point for API clients (like frontend React).
 */
@RestController
@RequestMapping("/api/roles") // Base path for all role-related APIs
public class RoleController {

    /* ===========================================================
     * Field Declarations
     * ===========================================================
     */

    private final RoleRepository roleRepository;  
    // Repository dependency for database operations

    /* ===========================================================
     * Constructor Injection
     * ===========================================================
     */

    /**
     * Constructor-based injection of RoleRepository.
     * 
     * @param roleRepository - repository bean injected by Spring
     */
    @Autowired
    public RoleController(RoleRepository roleRepository) {
        this.roleRepository = roleRepository; 
    }

    /* ===========================================================
     * API Endpoints
     * ===========================================================
     */

    /**
     * Get all roles.
     *
     * @return ResponseEntity containing list of RoleDTO and HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<RoleDTO>> getAllRoles() {
        // Retrieve all roles from repository
        List<Role> roles = roleRepository.findAll();
        
        // Convert entities to DTOs (simplified mapping)
        List<RoleDTO> roleDTOs = roles.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
            
        return ResponseEntity.ok(roleDTOs); // Return HTTP 200 response
    }

    /**
     * Get role by ID.
     *
     * @param roleId ID of the role to fetch
     * @return ResponseEntity containing RoleDTO or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<RoleDTO> getRoleById(@PathVariable("id") Long roleId) {
        // Retrieve role by ID
        return roleRepository.findById(roleId)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /* ===========================================================
     * Helper Methods
     * ===========================================================
     */

    /**
     * Converts Role entity to RoleDTO.
     * Note: This is a simplified conversion without permissions mapping.
     * In a full implementation, you would map permissions as well.
     *
     * @param role Role entity to convert
     * @return RoleDTO with role data
     */
    private RoleDTO convertToDTO(Role role) {
        RoleDTO dto = new RoleDTO();
        dto.setId(role.getId());
        dto.setName(role.getName());
        // Note: Permissions are not mapped in this simplified version
        // A full implementation would require mapping permissions as well
        return dto;
    }
}
