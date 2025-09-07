/**
 * ================================================================
 * File: UserRoleRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 *
 * Description:
 * Repository interface for managing UserRole entity operations.
 * Provides access to the association between User and Role.
 * 
 * Purpose:
 * - Supports CRUD operations for user-role mappings.
 * - Helps check if a user has specific roles.
 * - Enables queries for retrieving all roles by user or all users by role.
 *
 * ================================================================
 */

package ecomm_backend.ecomm_backend.repository.user;  

// Importing Spring Data JPA repository for basic CRUD operations
import org.springframework.data.jpa.repository.JpaRepository;  

// Importing annotations for query creation
import org.springframework.stereotype.Repository;

// Importing User and Role entities for query methods
import ecomm_backend.ecomm_backend.entity.user.User;
import ecomm_backend.ecomm_backend.entity.user.UserRole;
import ecomm_backend.ecomm_backend.entity.role.Role;  

import java.util.List;  
import java.util.Optional;  

/**
 * UserRoleRepository
 * -------------------
 * Repository interface for managing UserRole mappings.
 * Extends JpaRepository to inherit basic CRUD methods.
 */
@Repository  
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {  

    // -----------------------------------------------------------
    // Custom Query Methods
    // -----------------------------------------------------------

    /**
     * Find all role mappings for a given user.
     * @param user The user entity.
     * @return List of UserRole mappings for this user.
     */
    List<UserRole> findByUser(User user);  

    /**
     * Find all user mappings for a given role.
     * @param role The role entity.
     * @return List of UserRole mappings for this role.
     */
    List<UserRole> findByRole(Role role);  

    /**
     * Check if a given user already has a role assigned.
     * @param user The user entity.
     * @param role The role entity.
     * @return Optional UserRole (empty if not assigned).
     */
    Optional<UserRole> findByUserAndRole(User user, Role role);  

    /**
     * Delete all role mappings for a given user.
     * @param user The user entity.
     */
    void deleteByUser(User user);  

    /**
     * Delete all user mappings for a given role.
     * @param role The role entity.
     */
    void deleteByRole(Role role);  
}
