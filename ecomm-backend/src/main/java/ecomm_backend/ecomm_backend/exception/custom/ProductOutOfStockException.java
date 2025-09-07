
/**
 * ================================================================
 * File: ProductOutOfStockException.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/exception/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description:
 *   This exception is thrown when a product exists but cannot be 
 *   purchased due to insufficient stock. It ensures inventory-related 
 *   business rules are enforced gracefully.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.exception.custom;

// Defines the package location for this exception class following our strict tree dump structure

/**
 * ProductOutOfStockException
 * --------------------------
 * A runtime exception thrown when a product is requested for 
 * purchase but stock is unavailable.
 */
public class ProductOutOfStockException extends RuntimeException {

    // Constructor with message only
    public ProductOutOfStockException(String message) {
        super(message); // Call RuntimeException constructor with custom error message
    }

    // Constructor with message and cause
    public ProductOutOfStockException(String message, Throwable cause) {
        super(message, cause); // Call RuntimeException constructor with message + root cause
    }
}
