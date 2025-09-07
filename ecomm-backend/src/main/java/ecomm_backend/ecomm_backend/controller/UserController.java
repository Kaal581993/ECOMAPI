/**
 * ===========================================================
 * File: UserController.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/controller/
 * Author: Viral Prajapati
 * Created On: 30-Aug-2025
 *
 * Description:
 * This controller exposes REST API endpoints for managing Users
 * in the eCommerce system. It follows a DTO-based approach to 
 * ensure sensitive fields (like password) are not exposed in API
 * responses. Exception handling ensures robust error reporting.
 *
 * Responsibilities:
 * - Create, Read, Update, Delete (CRUD) operations for User entity
 * - Handles input via specialized DTOs:
 *      → UserCreateRequestDTO (for registration/creation)
 *      → UserUpdateRequestDTO (for updates)
 *      → UserDTO (for safe responses)
 * - Delegates business logic to UserService
 * - Returns standardized API responses
 * ===========================================================
 */

package ecomm_backend.ecomm_backend.controller; 
// Defines this class as part of the controller package inside ecomm_backend project

/* ===========================================================
 * Import Statements (with explanations)
 * ===========================================================
 */

import ecomm_backend.ecomm_backend.dto.user.UserDTO; 
// Safe response DTO excluding sensitive data

import ecomm_backend.ecomm_backend.dto.user.UserCreateRequestDTO; 
// DTO for user creation (registration)

import ecomm_backend.ecomm_backend.dto.user.UserUpdateRequestDTO;
// DTO for updating user details

import ecomm_backend.ecomm_backend.exception.custom.UserNotFoundException;
// Custom exception thrown if a user is not found

import ecomm_backend.ecomm_backend.service.user.UserService; 
// Service layer interface handling user-related operations

import org.springframework.beans.factory.annotation.Autowired; 
// Used for dependency injection of UserService

import org.springframework.http.HttpStatus; 
// HTTP status codes for responses

import org.springframework.http.ResponseEntity; 
// Standard response wrapper for REST APIs

import org.springframework.web.bind.annotation.*; 
// REST Controller, mapping annotations (GetMapping, PostMapping, etc.)

import java.util.List; 
// Used for returning lists of UserDTO in API responses

/* ===========================================================
 * Class Declaration
 * ===========================================================
 */

/**
 * UserController
 *
 * This REST controller provides CRUD operations for users.
 * It acts as the entry point for API clients (like frontend React).
 */
@RestController
@RequestMapping("/api/users") // Base path for all user-related APIs
public class UserController {

    /* ===========================================================
     * Field Declarations
     * ===========================================================
     */

    private final UserService userService;  
    // Service dependency for business logic

    /* ===========================================================
     * Constructor Injection
     * ===========================================================
     */

    /**
     * Constructor-based injection of UserService.
     * 
     * @param userService - service bean injected by Spring
     */
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService; 
    }

    /* ===========================================================
     * API Endpoints
     * ===========================================================
     */

    /**
     * Create a new user (Registration endpoint).
     *
     * @param createRequestDTO DTO carrying user registration details
     * @return ResponseEntity with created UserDTO and HTTP 201 Created
     */
    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody UserCreateRequestDTO createRequestDTO) {
        // Call service layer to create new user
        UserDTO createdUser = userService.createUser(createRequestDTO);
        // Return newly created user with HTTP status 201
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    /**
     * Get all users.
     *
     * @return ResponseEntity containing list of UserDTO and HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        // Retrieve all users as safe DTOs
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users); // Return HTTP 200 response
    }

    /**
     * Get user by ID.
     *
     * @param userId ID of the user to fetch
     * @return ResponseEntity containing UserDTO or throws UserNotFoundException
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable("id") Long userId) {
        // Retrieve user by ID or throw exception if not found
        try {
            UserDTO user = userService.getUserById(userId);
            return ResponseEntity.ok(user);
        } catch (UserNotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Update user details by ID.
     *
     * @param userId ID of the user to update
     * @param updateRequestDTO DTO carrying updated values
     * @return ResponseEntity containing updated UserDTO
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(
            @PathVariable("id") Long userId,
            @RequestBody UserUpdateRequestDTO updateRequestDTO) {
        // Update user via service directly with UserUpdateRequestDTO
        UserDTO updatedUser = userService.updateUser(userId, updateRequestDTO);
        return ResponseEntity.ok(updatedUser);
    }

    /**
     * Delete user by ID.
     *
     * @param userId ID of the user to delete
     * @return ResponseEntity with HTTP 204 No Content if successful
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Long userId) {
        // Delete user via service
        userService.deleteUser(userId);
        // Return empty response with status 204
        return ResponseEntity.noContent().build();
    }


    /* ===========================================================
     * Exception Handlers (specific to this controller)
     * ===========================================================
     */

    /**
     * Handle UserNotFoundException locally.
     *
     * @param ex the thrown exception
     * @return ResponseEntity with error message and HTTP 404 status
     */
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFound(UserNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
