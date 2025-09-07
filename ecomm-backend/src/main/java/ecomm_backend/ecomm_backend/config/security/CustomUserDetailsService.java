/**
 * ================================================================
 * File: CustomUserDetailsService.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/config/security/
 * Author: AI Assistant
 * Date: 02-Sep-2025
 * Description:
 *     Custom implementation of Spring Security's UserDetailsService.
 *     This service loads user details from the database for authentication purposes.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.config.security;

// ===============================
// Import Statements
// ===============================

import ecomm_backend.ecomm_backend.entity.user.User;
import ecomm_backend.ecomm_backend.repository.user.UserRepository;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

/**
 * ================================================================
 * Class: CustomUserDetailsService
 * Purpose:
 *     Provides user details for Spring Security authentication.
 *     Implements UserDetailsService to load user information from the database.
 * ================================================================
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    /**
     * Constructor injection for dependencies.
     * @param userRepository - Repository for User entity.
     */
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Loads user details by username or email.
     * @param username The username or email to search for.
     * @return UserDetails containing user information.
     * @throws UsernameNotFoundException if user is not found.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsernameOrEmail(username, username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username or email: " + username));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.isEnabled(),
                true,
                true,
                true,
                getAuthorities(user)
        );
    }

    /**
     * Gets authorities/roles for the user.
     * @param user The user entity.
     * @return Collection of granted authorities.
     */
    private Collection<? extends GrantedAuthority> getAuthorities(User user) {
        // For now, we're using a default role. In a more complex application,
        // you would map the user's roles from the database.
        return Collections.singletonList(new SimpleGrantedAuthority("USER"));
    }
}