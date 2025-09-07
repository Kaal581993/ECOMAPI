


/**
 * ================================================================
 * File: JwtResponse.java
 * Location: ecomm-backend/src/main/java/com/ecomm/dto/auth/
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 *
 * Description:
 * ---------------
 * This DTO (Data Transfer Object) is used to return JWT authentication 
 * details after a successful login or token refresh.
 *
 * Fields included:
 *  - accessToken : Short-lived JWT for secure API requests.
 *  - refreshToken: Long-lived token to obtain new access tokens.
 *  - tokenType   : Usually "Bearer" (used in Authorization header).
 *  - id          : User's unique identifier.
 *  - username    : Chosen username of the user.
 *  - email       : Registered email of the user.
 *  - roles       : List of roles assigned to the user.
 *
 * Usage:
 *  - Returned by AuthController after login/signup.
 *  - Returned when refreshing tokens via RefreshToken API.
 *
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.auth;  // Package for auth-related DTOs

// ============================ Import Statements ============================
import java.util.List; 
// List<E> is a generic collection in Java that maintains ordered elements.
// Here it is used to store multiple roles (e.g., ROLE_ADMIN, ROLE_USER).

// ============================ Class Declaration ============================
public class JwtResponse {

    // ============================ Field Declarations ============================
    private String accessToken;   // JWT access token for authentication
    private String refreshToken;  // Refresh token for renewing access token
    private String tokenType = "Bearer"; // Default token type for Authorization header
    private Long id;              // Unique identifier of the user
    private String username;      // Username chosen by the user
    private String email;         // Email address of the user
    private List<String> roles;   // Roles assigned to the user

    // ============================ Constructor ============================
    /**
     * Parameterized constructor to initialize JwtResponse.
     * Used to quickly build a response object after successful authentication.
     */
    public JwtResponse(String accessToken, String refreshToken, Long id,
                       String username, String email, List<String> roles) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.id = id;
        this.username = username;
        this.email = email;
        this.roles = roles;
    }

    // ============================ Getters & Setters ============================
    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    // tokenType is usually constant ("Bearer"), 
    // but keeping setter if we need to change in future
    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
