package ecomm_backend.ecomm_backend.service.customer;

import ecomm_backend.ecomm_backend.dto.customer.CustomerDTO;

import java.util.List;

public interface CustomerService {
    CustomerDTO createCustomer(CustomerDTO customerDTO);
    CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO);
    CustomerDTO getCustomerById(Long id);
    List<CustomerDTO> getAllCustomers();
    void deleteCustomer(Long id);
}

