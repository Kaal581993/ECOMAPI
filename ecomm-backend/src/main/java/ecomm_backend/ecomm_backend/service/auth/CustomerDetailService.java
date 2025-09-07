/**
 * File: CustomerDetailService.java
 * Location: ecomm_backend/ecomm_backend/service/auth/CustomerDetailService.java
 *
 * Description:
 * Custom detail service for Customers, extending Spring Security's UserDetailsService if needed.
 */

package ecomm_backend.ecomm_backend.service.auth;

import ecomm_backend.ecomm_backend.entity.customer.Customer;
import ecomm_backend.ecomm_backend.repository.customer.CustomerRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomerDetailService implements UserDetailsService {

    private final CustomerRepository customerRepository;

    public CustomerDetailService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Customer not found with email: " + email));

        return org.springframework.security.core.userdetails.User.builder()
                .username(customer.getEmail())
                .password(customer.getUser().getPassword()) // password comes from Users
                .authorities(customer.getUser().getRoles().stream()
                        .map(userRole -> userRole.getRole().getName())
                        .toArray(String[]::new))
                .build();
    }
}
