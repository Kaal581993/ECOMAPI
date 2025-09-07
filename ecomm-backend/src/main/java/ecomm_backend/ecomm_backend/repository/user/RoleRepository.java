/**
 * ================================================================
 * File: RoleRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 * Description: Repository interface for performing database operations
 *              on the Role entity. Supports CRUD, custom finders, and
 *              existence checks. Helps in role-based access control
 *              implementation.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.repository.user;  
// Defines the package location of this repository class

import ecomm_backend.ecomm_backend.entity.role.Role;  
// Importing the Role entity for repository mapping

import org.springframework.data.jpa.repository.JpaRepository;  
// JpaRepository provides CRUD operations and pagination methods

import org.springframework.stereotype.Repository;  
// Marks this interface as a Spring Repository for dependency injection

import java.util.Optional;  
// Optional<T> is used to avoid NullPointerExceptions when fetching roles


/**
 * RoleRepository
 * ---------------------------------------------------------------
 * Extends JpaRepository to provide built-in CRUD methods for Role entity.
 * Additional custom queries for fetching roles by name and checking existence.
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /**
     * Find a role by its unique name.
     * Example: ROLE_ADMIN, ROLE_CUSTOMER
     *
     * @param name the role name
     * @return Optional<Role> containing the role if found
     */
    Optional<Role> findByName(String name);

    /**
     * Check if a role already exists by its name.
     * Useful to prevent duplicate role creation.
     *
     * @param name the role name
     * @return true if role exists, false otherwise
     */
    boolean existsByName(String name);

    /**
     * Fetch all roles sorted alphabetically by name.
     * Useful for displaying roles in dropdowns or UI.
     *
     * @return List<Role> sorted by name
     */
    java.util.List<Role> findAllByOrderByNameAsc();
}
