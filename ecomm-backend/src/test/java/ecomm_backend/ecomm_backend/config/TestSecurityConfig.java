package ecomm_backend.ecomm_backend.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.ObjectPostProcessor;
import org.springframework.security.web.SecurityFilterChain;

@TestConfiguration
public class TestSecurityConfig {

    @Bean
    @Primary
    public SecurityFilterChain testSecurityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()       // disable CSRF for tests
            .authorizeHttpRequests(auth -> auth.anyRequest().permitAll()); // allow all
        return http.build();
    }

}
//      * @param currency The currency code (e.g., "usd")
//      * @param paymentMethodId The payment method ID
//      * @return The created PaymentIntent
//      * @throws StripeException If there's an error with the Stripe API
//      * Uncomment the import statements and this method implementation
//      * once the Stripe dependency is resolved.           