/**
 * ================================================================
 * File: UserServiceImpl.java
 * Location: ecomm-backend/src/main/java/com/ecomm_backend/ecomm_backend/service/impl/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description:
 *     Implementation of UserService interface.
 *     Contains business logic for user management and authentication.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.service.user; // Service implementation package

// ===============================
// Import Statements
// ===============================

import ecomm_backend.ecomm_backend.dto.user.UserDTO; 
// DTO for safe user return

import ecomm_backend.ecomm_backend.dto.user.UserCreateRequestDTO; 
// DTO for creating a user

import ecomm_backend.ecomm_backend.dto.user.UserUpdateRequestDTO; 
// DTO for updating user info

import ecomm_backend.ecomm_backend.dto.user.UserLoginRequestDTO; 
// DTO for login request

import ecomm_backend.ecomm_backend.entity.user.User;
// User entity

import ecomm_backend.ecomm_backend.exception.custom.UserNotFoundException;
// Custom exception when user not found

import ecomm_backend.ecomm_backend.mapper.UserMapper; 
// Mapper utility for entity ↔ DTO conversions

import ecomm_backend.ecomm_backend.repository.user.UserRepository;
// Repository for DB access

import ecomm_backend.ecomm_backend.service.user.UserService;
// Service interface

import org.springframework.security.crypto.password.PasswordEncoder; 
// Password encoder for secure password storage

import org.springframework.stereotype.Service; 
// Marks this class as a Service for Spring context

import java.util.List; 
// For returning multiple users

import java.util.stream.Collectors; 
// For mapping entity list → DTO list

/**
 * ================================================================
 * Class: UserServiceImpl
 * Purpose:
 *     Provides concrete implementation of UserService interface.
 *     Handles business logic and interacts with repository layer.
 * ================================================================
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository; // Repository dependency
    private final PasswordEncoder passwordEncoder; // For encoding passwords

    /**
     * Constructor injection for dependencies.
     * @param userRepository - Repository for User entity.
     * @param passwordEncoder - Encoder for securing passwords.
     */
    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDTO createUser(UserCreateRequestDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("User with email already exists!");
        }
        User user = UserMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(user.getPassword())); // Encode password
        User savedUser = userRepository.save(user); // Persist user
        return UserMapper.toDTO(savedUser); // Convert to DTO
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDTO) // Convert each entity to DTO
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
        return UserMapper.toDTO(user);
    }

    @Override
    public UserDTO updateUser(Long id, UserUpdateRequestDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
        User updatedUser = UserMapper.updateEntity(user, dto);
        User savedUser = userRepository.save(updatedUser);
        return UserMapper.toDTO(savedUser);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User not found with ID: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserDTO loginUser(UserLoginRequestDTO dto) {
        User user = userRepository.findByUsernameOrEmail(dto.getIdentifier(), dto.getIdentifier())
                .orElseThrow(() -> new UserNotFoundException("Invalid email or password"));
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        return UserMapper.toDTO(user); // Later, replace with JWT token
    }
}




// /**
//  * ==============================================================
//  * File: UserServiceImpl.java
//  * Location: src/main/java/ecomm_backend/ecomm_backend/service/user/
//  * Author: Viral Prajapati
//  * Created On: 30-Aug-2025
//  *
//  * Description:
//  * --------------------------------------------------------------
//  * Implementation of the UserService interface. This class contains
//  * the business logic for user management and handles DTO ↔ Entity
//  * conversion. It uses UserRepository for persistence and ensures
//  * that domain exceptions (e.g., UserNotFoundException) are thrown
//  * when appropriate.
//  * ==============================================================
//  */

// package ecomm_backend.ecomm_backend.service.user; // Package for user-related service logic

// // ===============================================================
// // Import Statements
// // ===============================================================
// import ecomm_backend.ecomm_backend.dto.user.UserDTO;
// // Data Transfer Object used between controller and service.

// import ecomm_backend.ecomm_backend.dto.user.UserCreateRequestDTO;
// // DTO for user creation requests from controller.

// import ecomm_backend.ecomm_backend.dto.user.UserUpdateRequestDTO;
// // DTO for user update requests from controller.

// import ecomm_backend.ecomm_backend.entity.user.User;
// // JPA entity representing the User table.
// import ecomm_backend.ecomm_backend.exception.custom.UserNotFoundException;
// // Custom exception thrown when a user is not found.
// import ecomm_backend.ecomm_backend.repository.user.UserRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// // For dependency injection.

// import org.springframework.stereotype.Service;
// // Marks this class as a Spring-managed Service.

// import org.springframework.security.crypto.password.PasswordEncoder;
// // For password encoding.

// import java.util.List;
// import java.util.Optional;
// import java.util.stream.Collectors;
// // Stream API is used for converting entities to DTOs in lists.

// // ===============================================================
// // Class Declaration
// // ===============================================================
// @Service // Marks this class as a service bean
// public class UserServiceImpl implements UserService {

//     // ===============================================================
//     // Field Declarations
//     // ===============================================================
//     private final UserRepository userRepository;
//     private final PasswordEncoder passwordEncoder;

//     // ===============================================================
//     // Constructor Injection
//     // ===============================================================
//     @Autowired
//     public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
//         this.userRepository = userRepository;
//         this.passwordEncoder = passwordEncoder;
//     }

//     // ===============================================================
//     // Create User from UserCreateRequestDTO
//     // ===============================================================
//     @Override
//     public UserDTO createUser(UserCreateRequestDTO userCreateRequestDTO) {
//         // Convert DTO to Entity
//         User user = mapToEntity(userCreateRequestDTO);

//         // Save entity using repository
//         User savedUser = userRepository.save(user);

//         // Convert back to DTO and return
//         return mapToDTO(savedUser);
//     }

//     // ===============================================================
//     // Create User from UserDTO
//     // ===============================================================
//     @Override
//     public UserDTO createUser(UserDTO userDTO) {
//         // Convert DTO to Entity
//         User user = mapToEntity(userDTO);

//         // Save entity using repository
//         User savedUser = userRepository.save(user);

//         // Convert back to DTO and return
//         return mapToDTO(savedUser);
//     }

//     // ===============================================================
//     // Get User by ID
//     // ===============================================================
//     @Override
//     public Optional<UserDTO> getUserById(Long id) {
//         return userRepository.findById(id)
//                 .map(this::mapToDTO); // Convert to DTO if present
//     }

//     // ===============================================================
//     // Get All Users
//     // ===============================================================
//     @Override
//     public List<UserDTO> getAllUsers() {
//         return userRepository.findAll()
//                 .stream()
//                 .map(this::mapToDTO) // Convert each entity to DTO
//                 .collect(Collectors.toList());
//     }

//     // ===============================================================
//     // Update User
//     // ===============================================================
//     @Override
//     public UserDTO updateUser(Long id, UserDTO userDTO) {
//         // Find user or throw exception if not found
//         User existingUser = userRepository.findById(id)
//                 .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));

//         // Update entity fields from DTO
//         existingUser.setUsername(userDTO.getUsername());
//         existingUser.setEmail(userDTO.getEmail());
//         // Password should not be updated through this method for security reasons
//         // Use a dedicated password update service instead
//         existingUser.setEnabled(userDTO.isEnabled());

//         // Save updated entity
//         User updatedUser = userRepository.save(existingUser);

//         // Return updated DTO
//         return mapToDTO(updatedUser);
//     }

//     // ===============================================================
//     // Update User from UserUpdateRequestDTO
//     // ===============================================================
//     @Override
//     public UserDTO updateUser(Long id, UserUpdateRequestDTO userUpdateRequestDTO) {
//         // Find user or throw exception if not found
//         User existingUser = userRepository.findById(id)
//                 .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));

//         // Update entity fields from DTO
//         existingUser.setEmail(userUpdateRequestDTO.getEmail());
//         existingUser.setName(userUpdateRequestDTO.getName());
//         // Password should not be updated through this method for security reasons
//         // Use a dedicated password update service instead

//         // Save updated entity
//         User updatedUser = userRepository.save(existingUser);

//         // Return updated DTO
//         return mapToDTO(updatedUser);
//     }

//     // ===============================================================
//     // Delete User
//     // ===============================================================
//     @Override
//     public void deleteUser(Long id) {
//         User existingUser = userRepository.findById(id)
//                 .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));

//         userRepository.delete(existingUser);
//     }

//     // ===============================================================
//     // Private Mapping Methods
//     // ===============================================================

//     /**
//      * Converts a User entity to UserDTO.
//      *
//      * @param user Entity object
//      * @return UserDTO
//      */
//     private UserDTO mapToDTO(User user) {
//         UserDTO userDTO = new UserDTO();
//         userDTO.setId(user.getId());
//         userDTO.setUsername(user.getUsername());
//         userDTO.setEmail(user.getEmail());
//         userDTO.setName(user.getName());
//         // Set other fields as needed
//         userDTO.setEnabled(user.isEnabled());
//         return userDTO;
//     }

//     /**
//      * Converts a UserDTO to User entity.
//      *
//      * @param userDTO DTO object
//      * @return User entity
//      */
//     private User mapToEntity(UserDTO userDTO) {
//         User user = new User();
//         user.setUsername(userDTO.getUsername());
//         user.setEmail(userDTO.getEmail());
//         user.setName(userDTO.getName());
//         // Password should be set during user creation with proper encoding
//         // Not through DTO mapping for security reasons
//         user.setEnabled(userDTO.isEnabled());
//         return user;
//     }
    
//     /**
//      * Converts a UserCreateRequestDTO to User entity.
//      *
//      * @param userCreateRequestDTO DTO object
//      * @return User entity
//      */
//     private User mapToEntity(UserCreateRequestDTO userCreateRequestDTO) {
//         User user = new User();
//         user.setUsername(userCreateRequestDTO.getUsername());
//         user.setEmail(userCreateRequestDTO.getEmail());
//         user.setName(userCreateRequestDTO.getName());
//         // Encode password before setting
//         user.setPassword(passwordEncoder.encode(userCreateRequestDTO.getPassword()));
//         user.setEnabled(true); // New users are enabled by default
//         return user;
//     }
// }
