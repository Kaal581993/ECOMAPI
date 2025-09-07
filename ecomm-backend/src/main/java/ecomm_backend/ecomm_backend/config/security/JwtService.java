    /*
 * Filename: JwtService.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/security/
 * Author: Viral Prajapati
 * Date: 2025-08-27
 * Description:
 *   Service class responsible for handling JWT (JSON Web Token) generation,
 *   validation, and extraction of claims. This class centralizes JWT operations
 *   used in authentication and authorization flows within the eCommerce API.
 *
 *   Following strict commenting and documentation protocol with file/class/method-level
 *   comments and line-by-line explanations.
 */

package ecomm_backend.ecomm_backend.config.security;

// Utility classes for working with dates and time (token expiration handling)
import java.util.Date;
import java.util.function.Function;

// JWT library from io.jsonwebtoken (JJWT)
import io.jsonwebtoken.Claims;               // Represents the claims/body of a JWT
import io.jsonwebtoken.Jwts;                 // Factory for JWT parsing and building
import io.jsonwebtoken.SignatureAlgorithm;   // Algorithm for signing JWTs
import io.jsonwebtoken.security.Keys;        // Utility to generate secure keys

// Security and cryptography classes
import javax.crypto.SecretKey;               // Secret key used for signing/verifying JWTs

// Spring Framework annotations
import org.springframework.stereotype.Service;

/**
 * JwtService is a Spring-managed service that encapsulates all operations
 * related to JWT handling.
 *
 * Responsibilities:
 *  - Generate tokens when a user successfully logs in.
 *  - Validate tokens to ensure authenticity and integrity.
 *  - Extract username and other claims from tokens for authorization checks.
 *
 * Design notes:
 *  - Uses HS256 (HMAC with SHA-256) algorithm for signing tokens.
 *  - Secret key is generated securely and reused for signing/verification.
 *  - Token validity is currently set to 24 hours (configurable constant).
 */
@Service
public class JwtService {

    // Secret key for signing/verifying JWTs; securely generated at runtime.
    private final SecretKey secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // Token validity period (24 hours = 1000 ms * 60 sec * 60 min * 24 hr)
    private static final long JWT_EXPIRATION_MS = 1000 * 60 * 60 * 24;

    /**
     * Generates a JWT token for a given username.
     *
     * Steps:
     *  - Current system time is used as the 'issuedAt' timestamp.
     *  - Expiration is calculated by adding validity window to issuedAt.
     *  - Claims set includes the subject (username).
     *  - Token is signed with HS256 algorithm and our secret key.
     *
     * @param username The username for whom the token is generated.
     * @return A signed JWT token string.
     */
    public String generateToken(String username) {
        Date now = new Date();                           // current timestamp
        Date expiryDate = new Date(now.getTime() + JWT_EXPIRATION_MS); // expiry

        return Jwts.builder()
                .setSubject(username)                    // subject claim (username)
                .setIssuedAt(now)                        // issued at timestamp
                .setExpiration(expiryDate)               // expiry timestamp
                .signWith(secretKey)                     // sign with secret key (HS256)
                .compact();                              // finalize token string
    }

    /**
     * Extracts username (subject) from a JWT token.
     *
     * @param token JWT token string
     * @return Username contained within the token
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Extracts a specific claim from the JWT token using a claim resolver function.
     *
     * @param <T> The type of the claim to be returned.
     * @param token JWT token string.
     * @param claimsResolver Function that extracts the desired claim.
     * @return Extracted claim of type T.
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Validates a JWT token by ensuring:
     *  - Username inside token matches expected username.
     *  - Token is not expired.
     *
     * @param token JWT token string
     * @param username Username to match against token's subject
     * @return true if token is valid, false otherwise
     */
    public boolean validateToken(String token, String username) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }

    /**
     * Checks whether the token has expired.
     *
     * @param token JWT token string
     * @return true if expired, false otherwise
     */
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Extracts expiration date from a JWT token.
     *
     * @param token JWT token string
     * @return Expiration date as java.util.Date
     */
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Extracts all claims from a JWT token.
     * Uses secretKey to validate and parse the token.
     *
     * @param token JWT token string
     * @return Claims object containing all token data
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)                // verify with secret key
                .build()
                .parseClaimsJws(token)                   // parse and validate token
                .getBody();                              // return claims body
    }
}
