// ============================================================================
// File: PermissionRepository.java
// Location: src/main/java/ecomm_backend/ecomm_backend/repository
// Author: Viral Prajapati
// Date: 27-Aug-2025
// Description:
//     This interface acts as the Data Access Layer for the `Permission` entity.
//     It extends JpaRepository to provide CRUD operations and supports custom 
//     queries using Spring Data JPA. By keeping repositories separate, we 
//     maintain a clean and loosely coupled architecture.
// ============================================================================

package ecomm_backend.ecomm_backend.repository.user; // Defines the package location for this repository

// ================================
// Import Statements
// ================================

import ecomm_backend.ecomm_backend.entity.role.Permission; 
// Imports the Permission entity that this repository manages.

import org.springframework.data.jpa.repository.JpaRepository; 
// Provides CRUD, pagination, and query methods without boilerplate code.

import org.springframework.stereotype.Repository; 
// Marks this interface as a Spring-managed bean for Dependency Injection.

import java.util.Optional; 
// Allows methods to safely return an Optional instead of null values.


// ================================
// Interface Declaration
// ================================

@Repository  
// Marks this as a Repository bean so Spring Boot can scan and register it.
public interface PermissionRepository extends JpaRepository<Permission, Long> {
    // Extends JpaRepository with entity type Permission and primary key type Long.
    // Provides built-in CRUD, findAll, save, delete, etc.

    // ================================
    // Custom Query Methods
    // ================================

    /**
     * Finds a Permission entity by its unique name.
     * Example usage: permissionRepository.findByName("READ_PRODUCTS")
     *
     * @param name the permission name to search for
     * @return Optional<Permission> containing the found permission or empty if not found
     */
    Optional<Permission> findByName(String name);

    /**
     * Checks if a Permission exists with the given name.
     * Useful for validation before creating new permissions to avoid duplicates.
     *
     * @param name the permission name to check
     * @return true if permission exists, false otherwise
     */
    boolean existsByName(String name);
}
