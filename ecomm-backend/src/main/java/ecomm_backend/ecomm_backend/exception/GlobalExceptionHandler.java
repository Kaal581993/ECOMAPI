/**
 * ================================================================
 * File: GlobalExceptionHandler.java
 * Location: ecomm-backend/src/main/java/com/ecomm/backend/exception/GlobalExceptionHandler.java
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 *
 * Description:
 * This class is a centralized exception handler for the entire application.
 * It uses Spring's @RestControllerAdvice to intercept and handle exceptions
 * across all controllers, ensuring consistent error responses.
 *
 * Features:
 * - Handles general exceptions (e.g., RuntimeException, Exception).
 * - Handles Spring validation errors (MethodArgumentNotValidException).
 * - Provides standardized JSON error response structure.
 * - Logs all exceptions for debugging and monitoring.
 * - Handles custom business exceptions:
 *   - UserNotFoundException
 *   - OrderNotFoundException
 *   - ProductOutOfStockException
 *
 * Standard JSON Error Response Format:
 * {
 *   "timestamp": "2025-08-30T16:45:12",
 *   "status": 404,
 *   "error": "User Not Found",
 *   "message": "User with ID 10 does not exist",
 *   "path": "/api/users/10"
 * }
 * ================================================================
 */

package ecomm_backend.ecomm_backend.exception; // Package declaration

// ============================ Import Statements ============================

import org.springframework.http.HttpStatus; // Provides HTTP status codes
import org.springframework.http.ResponseEntity; // Represents HTTP response with status + body
import org.springframework.validation.FieldError; // Represents validation field error
import org.springframework.web.bind.MethodArgumentNotValidException; // Handles @Valid validation errors
import org.springframework.web.bind.annotation.ExceptionHandler; // Marks methods as exception handlers
import org.springframework.web.bind.annotation.RestControllerAdvice; // Centralized exception handler for REST controllers

import jakarta.servlet.http.HttpServletRequest; // Captures request details (like URI for path)
import java.time.LocalDateTime; // For timestamp in error response
import java.util.HashMap; // Data structure for dynamic response
import java.util.Map; // Interface for key-value data

import org.slf4j.Logger; // Logging interface
import org.slf4j.LoggerFactory; // Factory for logger instances

// ============================ Custom Business Exceptions ============================

import ecomm_backend.ecomm_backend.exception.custom.UserNotFoundException; // Custom exception for missing user
import ecomm_backend.ecomm_backend.exception.custom.OrderNotFoundException; // Custom exception for missing order
import ecomm_backend.ecomm_backend.exception.custom.ProductOutOfStockException; // Custom exception for stock issues

// ============================ Class Declaration ============================

/**
 * GlobalExceptionHandler
 * Centralizes exception handling logic across all REST controllers.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Logger instance to log exception details for debugging and monitoring
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // ============================ Exception Handlers ============================

    /**
     * Handles generic Exception (fallback).
     * @param ex Exception object
     * @param request HTTP request to capture URI
     * @return Standardized JSON response with 500 status
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex, HttpServletRequest request) {
        logger.error("Unhandled Exception: ", ex); // Log stack trace

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        body.put("error", "Internal Server Error");
        body.put("message", ex.getMessage());
        body.put("path", request.getRequestURI());

        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Handles validation errors from @Valid annotations.
     * @param ex MethodArgumentNotValidException object
     * @param request HTTP request
     * @return JSON response with validation error details
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        logger.warn("Validation error: {}", ex.getMessage()); // Log validation warning

        Map<String, String> fieldErrors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getDefaultMessage()); // Collect field-specific errors
        }

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("error", "Validation Error");
        body.put("message", "Invalid input provided");
        body.put("fieldErrors", fieldErrors);
        body.put("path", request.getRequestURI());

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    // ============================ Custom Business Exception Handlers ============================

    /**
     * Handles UserNotFoundException.
     * @param ex UserNotFoundException object
     * @param request HTTP request
     * @return JSON response with 404 status
     */
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleUserNotFound(UserNotFoundException ex, HttpServletRequest request) {
        logger.error("User Not Found: {}", ex.getMessage()); // Log user error

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("error", "User Not Found");
        body.put("message", ex.getMessage());
        body.put("path", request.getRequestURI());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    /**
     * Handles OrderNotFoundException.
     * @param ex OrderNotFoundException object
     * @param request HTTP request
     * @return JSON response with 404 status
     */
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleOrderNotFound(OrderNotFoundException ex, HttpServletRequest request) {
        logger.error("Order Not Found: {}", ex.getMessage()); // Log order error

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("error", "Order Not Found");
        body.put("message", ex.getMessage());
        body.put("path", request.getRequestURI());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    /**
     * Handles ProductOutOfStockException.
     * @param ex ProductOutOfStockException object
     * @param request HTTP request
     * @return JSON response with 409 status (conflict)
     */
    @ExceptionHandler(ProductOutOfStockException.class)
    public ResponseEntity<Map<String, Object>> handleProductOutOfStock(ProductOutOfStockException ex, HttpServletRequest request) {
        logger.warn("Product Out of Stock: {}", ex.getMessage()); // Log stock issue

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.CONFLICT.value());
        body.put("error", "Product Out of Stock");
        body.put("message", ex.getMessage());
        body.put("path", request.getRequestURI());

        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }
}
