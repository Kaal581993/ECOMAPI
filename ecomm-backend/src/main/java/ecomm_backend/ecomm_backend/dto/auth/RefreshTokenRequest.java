/**
 * ======================================================
 * File: RefreshTokenRequest.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/auth/
 * Author: Viral Prajapati
 * Date: 2025-08-27
 * Description:
 *   This class represents the request payload for refreshing
 *   an expired or about-to-expire JWT access token using a
 *   valid refresh token.
 *
 *   It contains a single field:
 *     - refreshToken (String) : The refresh token string
 *
 *   This DTO ensures that only the required token is passed
 *   during refresh token API calls, keeping the structure
 *   clean and secure.
 *
 * Change History:
 *   - [2025-08-27] Created file with strict commenting
 *     protocol and implemented field + validation.
 * ======================================================
 */

package ecomm_backend.ecomm_backend.dto.auth; 
// Defines this class under the dto.auth package for all authentication related DTOs.

import jakarta.validation.constraints.NotBlank;
// @NotBlank ensures the refreshToken string is not null or empty.
// Adds an extra layer of validation before processing the request.

/**
 * ======================================================
 * Class: RefreshTokenRequest
 * Purpose:
 *   DTO for receiving refresh token payload from clients.
 *   Used in authentication APIs when client requests a new
 *   access token with an existing refresh token.
 * ======================================================
 */
public class RefreshTokenRequest {

    // ======================================================
    // Field Declarations
    // ======================================================

    @NotBlank(message = "Refresh token cannot be empty")
    // Ensures refreshToken is mandatory and cannot be blank
    private String refreshToken;

    // ======================================================
    // Constructors
    // ======================================================

    /**
     * Default constructor
     * Purpose: Required for frameworks like Jackson to
     * deserialize JSON request body into this object.
     */
    public RefreshTokenRequest() {}

    /**
     * Parameterized constructor
     * Purpose: Allows direct creation of the object with
     * the refreshToken string.
     */
    public RefreshTokenRequest(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    // ======================================================
    // Getters and Setters
    // ======================================================

    /**
     * Getter for refreshToken
     * @return refreshToken string
     */
    public String getRefreshToken() {
        return refreshToken;
    }

    /**
     * Setter for refreshToken
     * @param refreshToken token string provided by client
     */
    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    // ======================================================
    // toString() Method
    // ======================================================

    /**
     * Overridden toString() for debugging/logging purposes.
     * Ensures sensitive data is not logged directly in production.
     */
    @Override
    public String toString() {
        return "RefreshTokenRequest{refreshToken='****'}"; 
        // Masked output for security reasons.
    }
}
