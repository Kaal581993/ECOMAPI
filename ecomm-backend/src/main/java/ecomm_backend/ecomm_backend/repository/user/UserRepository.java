/**
 * ================================================================
 * File: UserRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 * Description:
 *   Repository interface for managing User entity database operations.
 *   Extends JpaRepository to provide CRUD, pagination, and custom query support.
 * ================================================================
 */

 // Package for repositories


/**
 * ================================================================
 * File: UserRepository.java
 * Location: ecomm-backend/src/main/java/com/ecomm_backend/ecomm_backend/repository/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description:
 *     Repository layer for User entity. This interface extends JpaRepository
 *     to provide built-in CRUD operations and declares custom query methods
 *     required for login and registration functionalities.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.repository.user; // Package for repository layer

// ===============================
// Import Statements
// ===============================

import ecomm_backend.ecomm_backend.entity.user.User;
// Importing User entity to perform DB operations on User table

import org.springframework.data.jpa.repository.JpaRepository; 
// JpaRepository provides CRUD, pagination, and query methods

import java.util.Optional; 
// Used to handle cases where a User may not be found

/**
 * ================================================================
 * Interface: UserRepository
 * Purpose:
 *     Defines database access methods for User entity.
 *     Extends JpaRepository<User, Long> to leverage standard CRUD methods.
 * ================================================================
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Custom method to find a User by email address.
     * @param email - The email to search for.
     * @return Optional<User> - User wrapped in Optional if found, empty otherwise.
     */
    Optional<User> findByEmail(String email);

    /**
     * Custom method to find a User by username.
     * @param username - The username to search for.
     * @return Optional<User> - User wrapped in Optional if found, empty otherwise.
     */
    Optional<User> findByUsername(String username);
    
    /**
     * Custom method to check if a User exists by email.
     * Used to prevent duplicate registrations.
     * @param email - The email to check.
     * @return boolean - true if a User exists with the given email, false otherwise.
     */
    boolean existsByEmail(String email);
    
    /**
     * Custom method to check if a User exists by username.
     * Used to prevent duplicate registrations.
     * @param username - The username to check.
     * @return boolean - true if a User exists with the given username, false otherwise.
     */
    boolean existsByUsername(String username);
    
    /**
     * Custom method to find a User by username or email address.
     * @param username - The username to search for.
     * @param email - The email to search for.
     * @return Optional<User> - User wrapped in Optional if found, empty otherwise.
     */
    Optional<User> findByUsernameOrEmail(String username, String email);
}


// // ========================= Import Statements =========================
// import ecomm_backend.ecomm_backend.entity.user.User;
// // Importing User entity for repository mapping

// import org.springframework.data.jpa.repository.JpaRepository; 
// // JpaRepository provides CRUD operations and pagination

// import org.springframework.stereotype.Repository; 
// // Marks this interface as a Spring Data Repository bean

// import java.util.List; 
// // List is used for returning multiple users in custom queries

// import java.util.Optional; 
// // Optional is used to safely handle null values when fetching users

// // ========================= Repository Interface =========================
// @Repository
// public interface UserRepository extends JpaRepository<User, Long> {
//     // JpaRepository<User, Long> means this repository manages User entities with primary key of type Long
    
//     // ========================= Custom Finder Methods =========================
    
//     /**
//      * Find a user by their username
//      * @param username the username to search for
//      * @return an Optional containing User if found, otherwise empty
//      */
//     Optional<User> findByUsername(String username);
    
//     /**
//      * Find a user by their email address
//      * @param email the email to search for
//      * @return an Optional containing User if found, otherwise empty
//      */
//     Optional<User> findByEmail(String email);
    
//     /**
//      * Check if a username already exists in the database
//      * @param username the username to check
//      * @return true if username exists, false otherwise
//      */
//     boolean existsByUsername(String username);
    
//     /**
//      * Check if an email already exists in the database
//      * @param email the email to check
//      * @return true if email exists, false otherwise
//      */
//     boolean existsByEmail(String email);
    
//     /**
//      * Search users by partial/full name (case-insensitive)
//      * @param name the string to search in user's name
//      * @return list of matching users
//      */
//     List<User> findByNameContainingIgnoreCase(String name);
    
//     /**
//      * Find a user by their username or email address
//      * @param username the username to search for
//      * @param email the email to search for
//      * @return an Optional containing User if found, otherwise empty
//      */
//     Optional<User> findByUsernameOrEmail(String username, String email);
// }
