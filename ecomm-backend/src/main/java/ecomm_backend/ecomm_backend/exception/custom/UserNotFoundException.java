

/**
 * ================================================================
 * File: UserNotFoundException.java
 * Location: src/main/java/com/ecomm/backend/exception/UserNotFoundException.java
 * Author: Viral Prajapati
 * Created: 30-Aug-2025
 * 
 * Description:
 * Custom exception class to represent the case when a user is not found
 * in the system. This extends RuntimeException and is handled globally
 * by GlobalExceptionHandler to return a standardized JSON error response.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.exception.custom;


// Defines this class as part of the 'exception' package for centralized exception handling

/**
 * UserNotFoundException is thrown when a requested user does not exist.
 */
public class UserNotFoundException extends RuntimeException {

    /**
     * Constructor with only message parameter.
     * @param message Error message describing the exception cause.
     */
    public UserNotFoundException(String message) {
        // Calls the parent RuntimeException constructor with the provided message
        super(message);
    }

    /**
     * Constructor with both message and cause parameters.
     * @param message Error message describing the exception cause.
     * @param cause The underlying throwable that caused this exception.
     */
    public UserNotFoundException(String message, Throwable cause) {
        // Calls the parent RuntimeException constructor with message + cause
        super(message, cause);
    }
}
