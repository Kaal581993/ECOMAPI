/**
 * ================================================================
 * File: CustomerServiceImpl.java
 * Location: ecomm_backend.ecomm_backend.service.customer.impl
 * Author: Kilo Code Assistant
 * Date: 2025-09-03
 * Description:
 *     Service implementation class that handles CRUD operations for Customer entity.
 *     Acts as a bridge between Controller and Repository.
 *     Contains business logic related to customers.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.service.customer.impl;

// ======================== Import Statements ========================
import ecomm_backend.ecomm_backend.dto.customer.CustomerDTO;
import ecomm_backend.ecomm_backend.entity.customer.Customer;
import ecomm_backend.ecomm_backend.mapper.CustomerMapper;
import ecomm_backend.ecomm_backend.repository.customer.CustomerRepository;
import ecomm_backend.ecomm_backend.service.customer.CustomerService;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

/**
 * ================================================================
 * Class: CustomerServiceImpl
 * Purpose:
 *     Implements business logic and provides CRUD operations for Customer.
 *     Uses CustomerRepository for persistence.
 * ================================================================
 */
@Service
public class CustomerServiceImpl implements CustomerService {

    // ======================== Field Declarations ========================
    private final CustomerRepository customerRepository;

    // ======================== Constructor Injection ========================
    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // ======================== CRUD Methods ========================

    /**
     * Create a new customer.
     * @param customerDTO The CustomerDTO to be saved.
     * @return Saved CustomerDTO.
     */
    @Override
    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        Customer customer = CustomerMapper.toEntity(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return CustomerMapper.toDto(savedCustomer);
    }

    /**
     * Update an existing customer.
     * @param id Customer ID.
     * @param customerDTO The CustomerDTO with updated values.
     * @return Updated CustomerDTO.
     */
    @Override
    public CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO) {
        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        
        // Update fields
        existingCustomer.setFirstName(customerDTO.getFirstName());
        existingCustomer.setLastName(customerDTO.getLastName());
        existingCustomer.setEmail(customerDTO.getEmail());
        existingCustomer.setPhoneNumber(customerDTO.getPhoneNumber());
        existingCustomer.setAddress(customerDTO.getAddress());
        
        Customer updatedCustomer = customerRepository.save(existingCustomer);
        return CustomerMapper.toDto(updatedCustomer);
    }

    /**
     * Retrieve customer by ID.
     * @param id Customer ID.
     * @return CustomerDTO.
     */
    @Override
    public CustomerDTO getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        return CustomerMapper.toDto(customer);
    }

    /**
     * Retrieve all customers.
     * @return List of CustomerDTOs.
     */
    @Override
    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(CustomerMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Delete customer by ID.
     * @param id Customer ID to delete.
     */
    @Override
    public void deleteCustomer(Long id) {
        // Check if customer exists before deleting
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }
}