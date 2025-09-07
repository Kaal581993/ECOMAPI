package ecomm_backend.ecomm_backend.repository.customer;


import ecomm_backend.ecomm_backend.entity.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByUser_Id(Long userId);
}
