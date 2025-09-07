/**
 * ================================================================
 * File: OrderNotFoundException.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/exception/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description:
 *   This exception is thrown when an Order entity cannot be found
 *   in the database. It provides structured error handling for
 *   order-related operations.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.exception.custom;
// Defines the package location for this exception class following our strict tree dump structure

/**
 * OrderNotFoundException
 * -----------------------
 * A runtime exception thrown when an order with a given ID or 
 * reference number is not found in the system.
 */
public class OrderNotFoundException extends RuntimeException {

    // Constructor with message only
    public OrderNotFoundException(String message) {
        super(message); // Call RuntimeException constructor with custom error message
    }

    // Constructor with message and cause
    public OrderNotFoundException(String message, Throwable cause) {
        super(message, cause); // Call RuntimeException constructor with message + root cause
    }
}
