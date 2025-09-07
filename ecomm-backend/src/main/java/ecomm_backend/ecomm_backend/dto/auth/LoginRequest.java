/**
 * ================================================================
 * File: LoginRequest.java
 * Location: src/main/java/com/ecomm/dto/auth/LoginRequest.java
 * Author: Viral Prajapati
 * Date: 27-Aug-2025
 * Description: 
 *   This DTO is used to capture login credentials from the client. 
 *   The user can log in using either `username` or `email` along with a `password`.
 *   It ensures that the required fields are provided before authentication.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.auth; // Package for authentication-related DTOs

// ================================================================
// Import Statements
// ================================================================
import jakarta.validation.constraints.NotBlank; 
// @NotBlank is used to validate that the field is not null and not empty (ignores only whitespace)

// ================================================================
// Class Declaration
// ================================================================
public class LoginRequest {

    // ================================================================
    // Field Declarations
    // ================================================================

    @NotBlank(message = "Username or Email is required")
    // This field will accept either username or email for login
    private String usernameOrEmail;

    @NotBlank(message = "Password is required")
    // This field stores the password entered by the user
    private String password;

    // ================================================================
    // Getters and Setters
    // ================================================================

    /**
     * Getter for usernameOrEmail
     * @return the username or email provided by the user
     */
    public String getUsernameOrEmail() {
        return usernameOrEmail;
    }

    /**
     * Setter for usernameOrEmail
     * @param usernameOrEmail (username or email entered by user)
     */
    public void setUsernameOrEmail(String usernameOrEmail) {
        this.usernameOrEmail = usernameOrEmail;
    }

    /**
     * Getter for password
     * @return the password provided by the user
     */
    public String getPassword() {
        return password;
    }

    /**
     * Setter for password
     * @param password (user’s password input)
     */
    public void setPassword(String password) {
        this.password = password;
    }
}
