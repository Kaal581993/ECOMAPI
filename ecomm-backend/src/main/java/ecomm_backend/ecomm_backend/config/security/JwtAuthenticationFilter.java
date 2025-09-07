/*
 * Filename: JwtAuthenticationFilter.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/security/
 * Author: Viral Prajapati
 * Date: 2025-08-27
 * Description:
 *   Security filter that intercepts incoming HTTP requests to validate JWT tokens.
 *   Extracts the token from the Authorization header, validates it using JwtService,
 *   and sets the authenticated user details in Spring Security’s context.
 *
 *   Strict documentation protocol followed with file/class/method-level comments
 *   and inline explanations.
 */

package ecomm_backend.ecomm_backend.config.security;

// Java utility classes
import java.io.IOException;

// Jakarta Servlet API (for filter processing)
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Spring Security core classes
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter; // Ensures filter runs once per request

// Custom UserDetailsService
//import ecomm_backend.ecomm_backend.config.security.CustomUserDetailsService;

/**
 * JwtAuthenticationFilter intercepts each request once (per request lifecycle)
 * and performs JWT validation.
 *
 * Responsibilities:
 *  - Read the "Authorization" header.
 *  - Extract the JWT token if present (format: "Bearer <token>").
 *  - Validate the token using JwtService.
 *  - Load user details using CustomUserDetailsService.
 *  - Populate Spring Security’s context with authenticated user.
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    // Service for token operations (generate, validate, extract claims)
    @Autowired
    private JwtService jwtService;

    // Custom service to load user details from DB
    @Autowired
    private CustomUserDetailsService userDetailsService;

    /**
     * Main filtering method, executed once per request.
     *
     * Steps:
     *  - Extract Authorization header.
     *  - If token exists and SecurityContext has no authentication, validate it.
     *  - Retrieve username from token, load user details, and set authentication.
     *  - Continue filter chain.
     *
     * @param request  Incoming HTTP request
     * @param response Outgoing HTTP response
     * @param filterChain Filter chain to continue request processing
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Extract the Authorization header from request
        final String authHeader = request.getHeader("Authorization");
        String username = null;
        String token = null;

        // Check header format: must start with "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7); // extract token part after "Bearer "
            username = jwtService.extractUsername(token); // extract subject (username)
        }

        // Validate token only if username is present and context has no authentication yet
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Load user details from DB
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // Validate token against loaded user details
            if (jwtService.validateToken(token, userDetails.getUsername())) {

                // Create authentication object with authorities
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails, null, userDetails.getAuthorities());

                // Attach request-specific details (IP, session, etc.)
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Store authentication in security context
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // Continue filter chain execution
        filterChain.doFilter(request, response);
    }
}
