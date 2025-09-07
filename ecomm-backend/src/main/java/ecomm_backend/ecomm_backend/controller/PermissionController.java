/**
 * ===========================================================
 * File: PermissionController.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/controller/
 * Author: Kilo Code Assistant
 * Created On: 02-Sep-2025
 *
 * Description:
 * This controller exposes REST API endpoints for managing Permissions
 * in the eCommerce system. It follows a DTO-based approach to 
 * ensure proper data transfer between layers.
 *
 * Responsibilities:
 * - Create, Read, Update, Delete (CRUD) operations for Permission entity
 * - Handles input via specialized DTOs:
 *      → PermissionDTO (for safe responses)
 * - Delegates business logic to repository layer
 * - Returns standardized API responses
 * ===========================================================
 */

package ecomm_backend.ecomm_backend.controller; 
// Defines this class as part of the controller package inside ecomm_backend project

/* ===========================================================
 * Import Statements (with explanations)
 * ===========================================================
 */

import ecomm_backend.ecomm_backend.dto.user.PermissionDTO;
// Safe response DTO for permission data

import ecomm_backend.ecomm_backend.entity.role.Permission;
// Permission entity for internal operations

import ecomm_backend.ecomm_backend.repository.user.PermissionRepository;
// Repository for permission database operations

import org.springframework.beans.factory.annotation.Autowired;
// Used for dependency injection

import org.springframework.http.HttpStatus; 
// HTTP status codes for responses

import org.springframework.http.ResponseEntity; 
// Standard response wrapper for REST APIs

import org.springframework.web.bind.annotation.*; 
// REST Controller, mapping annotations (GetMapping, PostMapping, etc.)

import java.util.List; 
// Used for returning lists of PermissionDTO in API responses

import java.util.stream.Collectors; 
// Used for mapping entities to DTOs

import java.time.LocalDateTime; 
// Used for setting timestamps

/* ===========================================================
 * Class Declaration
 * ===========================================================
 */

/**
 * PermissionController
 *
 * This REST controller provides CRUD operations for permissions.
 * It acts as the entry point for API clients (like frontend React).
 */
@RestController
@RequestMapping("/api/permissions") // Base path for all permission-related APIs
public class PermissionController {

    /* ===========================================================
     * Field Declarations
     * ===========================================================
     */

    private final PermissionRepository permissionRepository;  
    // Repository dependency for database operations

    /* ===========================================================
     * Constructor Injection
     * ===========================================================
     */

    /**
     * Constructor-based injection of PermissionRepository.
     * 
     * @param permissionRepository - repository bean injected by Spring
     */
    @Autowired
    public PermissionController(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository; 
    }

    /* ===========================================================
     * API Endpoints
     * ===========================================================
     */

    /**
     * Create a new permission.
     *
     * @param permissionDTO DTO carrying permission details
     * @return ResponseEntity with created PermissionDTO and HTTP 201 Created
     */
    @PostMapping
    public ResponseEntity<PermissionDTO> createPermission(@RequestBody PermissionDTO permissionDTO) {
        // Check if permission with this name already exists
        if (permissionRepository.existsByName(permissionDTO.getName())) {
            return ResponseEntity.badRequest().build(); // 400 Bad Request
        }
        
        // Create new permission entity
        Permission permission = new Permission();
        permission.setName(permissionDTO.getName());
        permission.setDescription(permissionDTO.getDescription());
        permission.setCreatedBy("SYSTEM"); // In a real app, this would come from authentication
        permission.setCreatedAt(LocalDateTime.now());
        
        // Save to database
        Permission savedPermission = permissionRepository.save(permission);
        
        // Convert to DTO and return
        PermissionDTO savedPermissionDTO = convertToDTO(savedPermission);
        return new ResponseEntity<>(savedPermissionDTO, HttpStatus.CREATED);
    }

    /**
     * Get all permissions.
     *
     * @return ResponseEntity containing list of PermissionDTO and HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<PermissionDTO>> getAllPermissions() {
        // Retrieve all permissions from repository
        List<Permission> permissions = permissionRepository.findAll();
        
        // Convert entities to DTOs
        List<PermissionDTO> permissionDTOs = permissions.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
            
        return ResponseEntity.ok(permissionDTOs); // Return HTTP 200 response
    }

    /**
     * Get permission by ID.
     *
     * @param permissionId ID of the permission to fetch
     * @return ResponseEntity containing PermissionDTO or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<PermissionDTO> getPermissionById(@PathVariable("id") Long permissionId) {
        // Retrieve permission by ID
        return permissionRepository.findById(permissionId)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Update permission by ID.
     *
     * @param permissionId ID of the permission to update
     * @param permissionDTO DTO carrying updated values
     * @return ResponseEntity containing updated PermissionDTO
     */
    @PutMapping("/{id}")
    public ResponseEntity<PermissionDTO> updatePermission(
            @PathVariable("id") Long permissionId,
            @RequestBody PermissionDTO permissionDTO) {
        // Check if permission exists
        Permission existingPermission = permissionRepository.findById(permissionId)
                .orElse(null);
                
        if (existingPermission == null) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
        
        // Update permission fields
        existingPermission.setName(permissionDTO.getName());
        existingPermission.setDescription(permissionDTO.getDescription());
        existingPermission.setModifiedBy("SYSTEM"); // In a real app, this would come from authentication
        existingPermission.setModifiedAt(LocalDateTime.now());
        
        // Save updated permission
        Permission updatedPermission = permissionRepository.save(existingPermission);
        
        // Convert to DTO and return
        PermissionDTO updatedPermissionDTO = convertToDTO(updatedPermission);
        return ResponseEntity.ok(updatedPermissionDTO);
    }

    /**
     * Delete permission by ID.
     *
     * @param permissionId ID of the permission to delete
     * @return ResponseEntity with HTTP 204 No Content if successful
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePermission(@PathVariable("id") Long permissionId) {
        // Check if permission exists
        if (!permissionRepository.existsById(permissionId)) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
        
        // Delete permission
        permissionRepository.deleteById(permissionId);
        
        // Return empty response with status 204
        return ResponseEntity.noContent().build();
    }

    /* ===========================================================
     * Helper Methods
     * ===========================================================
     */

    /**
     * Converts Permission entity to PermissionDTO.
     *
     * @param permission Permission entity to convert
     * @return PermissionDTO with permission data
     */
    private PermissionDTO convertToDTO(Permission permission) {
        PermissionDTO dto = new PermissionDTO();
        dto.setId(permission.getId());
        dto.setName(permission.getName());
        dto.setDescription(permission.getDescription());
        return dto;
    }
}
