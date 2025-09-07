
/**
 * ================================================================
 * File: UserService.java
 * Location: ecomm-backend/src/main/java/com/ecomm_backend/ecomm_backend/service/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description:
 *     Service layer interface for User operations.
 *     Defines business methods for creating, reading, updating, deleting,
 *     and authenticating users. DTOs are used to decouple from entity.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.service.user;
 // Service package

// ===============================
// Import Statements
// ===============================

import ecomm_backend.ecomm_backend.dto.user.UserDTO; 
// Used for returning User data safely without exposing sensitive fields

import ecomm_backend.ecomm_backend.dto.user.UserCreateRequestDTO; 
// Used for user creation requests

import ecomm_backend.ecomm_backend.dto.user.UserUpdateRequestDTO; 
// Used for updating user details

import ecomm_backend.ecomm_backend.dto.user.UserLoginRequestDTO; 
// Used for login requests

import java.util.List; 
// Used to return lists of users

/**
 * ================================================================
 * Interface: UserService
 * Purpose:
 *     Contract for User-related operations in the application.
 *     Implementation will be provided by UserServiceImpl.
 * ================================================================
 */
public interface UserService {

    /**
     * Creates a new User from request DTO.
     * @param dto - UserCreateRequestDTO containing new user details.
     * @return UserDTO - The created user mapped to DTO.
     */
    UserDTO createUser(UserCreateRequestDTO dto);

    /**
     * Retrieves all users from the system.
     * @return List<UserDTO> - List of all users.
     */
    List<UserDTO> getAllUsers();

    /**
     * Retrieves a user by ID.
     * @param id - The ID of the user.
     * @return UserDTO - The found user mapped to DTO.
     */
    UserDTO getUserById(Long id);

    /**
     * Updates a user's information.
     * @param id - The ID of the user to update.
     * @param dto - UserUpdateRequestDTO with updated fields.
     * @return UserDTO - The updated user mapped to DTO.
     */
    UserDTO updateUser(Long id, UserUpdateRequestDTO dto);

    /**
     * Deletes a user by ID.
     * @param id - The ID of the user to delete.
     */
    void deleteUser(Long id);

    /**
     * Handles user login request by validating credentials.
     * @param dto - UserLoginRequestDTO containing email and password.
     * @return UserDTO - The authenticated user mapped to DTO.
     */
    UserDTO loginUser(UserLoginRequestDTO dto);
}




// /**
//  * ==============================================================
//  * File: UserService.java
//  * Location: src/main/java/ecomm_backend/ecomm_backend/service/user/
//  * Author: Viral Prajapati
//  * Created On: 30-Aug-2025
//  *
//  * Description:
//  * --------------------------------------------------------------
//  * This interface defines the contract for User-related operations.
//  * It serves as an abstraction layer between the controller and
//  * the repository, ensuring that business logic and DTO handling
//  * are kept consistent across implementations.
//  * ==============================================================
//  */

// package ecomm_backend.ecomm_backend.service.user; // Package for user-related service logic

// // ===============================================================
// // Import Statements
// // ===============================================================
// import ecomm_backend.ecomm_backend.dto.user.UserDTO;
// // UserDTO is used for data transfer between layers (controller ↔ service).

// import ecomm_backend.ecomm_backend.dto.user.UserCreateRequestDTO;
// // UserCreateRequestDTO is used for user creation requests from the controller.

// import ecomm_backend.ecomm_backend.dto.user.UserUpdateRequestDTO;
// // UserUpdateRequestDTO is used for user update requests from the controller.

// import java.util.List;
// import java.util.Optional;
// // Used for returning multiple results and safe null handling.

// // ===============================================================
// // Interface Declaration
// // ===============================================================
// public interface UserService {

//     /**
//      * Creates a new user from UserCreateRequestDTO.
//      *
//      * @param userCreateRequestDTO DTO containing user creation details.
//      * @return UserDTO with created user information.
//      */
//     UserDTO createUser(UserCreateRequestDTO userCreateRequestDTO);

//     /**
//      * Creates a new user.
//      *
//      * @param userDTO DTO containing user details.
//      * @return UserDTO with created user information.
//      */
//     UserDTO createUser(UserDTO userDTO);

//     /**
//      * Retrieves a user by their unique ID.
//      *
//      * @param id ID of the user.
//      * @return Optional<UserDTO> containing user if found.
//      */
//     Optional<UserDTO> getUserById(Long id);

//     /**
//      * Retrieves all users.
//      *
//      * @return List<UserDTO> list of all users.
//      */
//     List<UserDTO> getAllUsers();

//     /**
//      * Updates a user’s information.
//      *
//      * @param id      ID of the user to update.
//      * @param userDTO DTO containing updated user details.
//      * @return Updated UserDTO.
//      */
//     UserDTO updateUser(Long id, UserDTO userDTO);

//     /**
//      * Updates a user's information from UserUpdateRequestDTO.
//      *
//      * @param id      ID of the user to update.
//      * @param userUpdateRequestDTO DTO containing updated user details.
//      * @return Updated UserDTO.
//      */
//     UserDTO updateUser(Long id, UserUpdateRequestDTO userUpdateRequestDTO);

//     /**
//      * Deletes a user by ID.
//      *
//      * @param id ID of the user to delete.
//      */
//     void deleteUser(Long id);
// }
