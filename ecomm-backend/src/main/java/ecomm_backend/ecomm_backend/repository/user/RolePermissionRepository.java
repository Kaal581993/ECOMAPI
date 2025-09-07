/**
 * ==============================================================
 * File: RolePermissionRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 * Description: Repository interface for the RolePermission join entity.
 *              This repository manages the many-to-many relationship
 *              between Role and Permission entities.
 * ==============================================================
 */

package ecomm_backend.ecomm_backend.repository.user;

// =============================
// Import Statements
// =============================
import ecomm_backend.ecomm_backend.entity.role.RolePermission; 
// Importing RolePermission entity which represents Role ↔ Permission relationship

import ecomm_backend.ecomm_backend.entity.role.Role; 
// Importing Role entity to fetch role details

import ecomm_backend.ecomm_backend.entity.role.Permission; 
// Importing Permission entity to fetch permission details

import org.springframework.data.jpa.repository.JpaRepository; 
// JpaRepository provides built-in CRUD operations and pagination

import org.springframework.stereotype.Repository; 
// Marks this interface as a Spring Data Repository Bean

import java.util.List; 
// To return lists of RolePermission objects

import java.util.Optional; 
// Optional wrapper to handle null checks safely

/**
 * ==============================================================
 * Interface: RolePermissionRepository
 * Purpose: Defines data access methods for the RolePermission join entity.
 * Extends: JpaRepository<RolePermission, Long> 
 *          - RolePermission: The entity type
 *          - Long: Primary key type of RolePermission
 * ==============================================================
 */
@Repository
public interface RolePermissionRepository extends JpaRepository<RolePermission, Long> {

    // ==============================================================
    // Custom Finder Methods
    // ==============================================================

    /**
     * Find all RolePermission records for a given Role.
     * 
     * @param role Role entity
     * @return List of RolePermission objects
     */
    List<RolePermission> findByRole(Role role);

    /**
     * Find all RolePermission records for a given Permission.
     * 
     * @param permission Permission entity
     * @return List of RolePermission objects
     */
    List<RolePermission> findByPermission(Permission permission);

    /**
     * Find a specific RolePermission mapping between a Role and Permission.
     * 
     * @param role Role entity
     * @param permission Permission entity
     * @return Optional containing RolePermission if found
     */
    Optional<RolePermission> findByRoleAndPermission(Role role, Permission permission);

    /**
     * Delete all RolePermission mappings for a given Role.
     * 
     * @param role Role entity
     */
    void deleteByRole(Role role);

    /**
     * Delete all RolePermission mappings for a given Permission.
     * 
     * @param permission Permission entity
     */
    void deleteByPermission(Permission permission);
}
