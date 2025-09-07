package ecomm_backend.ecomm_backend.mapper;

import ecomm_backend.ecomm_backend.dto.customer.CustomerDTO;
import ecomm_backend.ecomm_backend.entity.customer.Customer;

/**
 * Mapper for Customer entity ↔ CustomerDTO.
 */
public interface CustomerMapper {

    static CustomerDTO toDto(Customer customer) {
        if (customer == null) return null;
        CustomerDTO dto = new CustomerDTO();
        dto.setId(customer.getId());
        dto.setUserId(customer.getUser() != null ? customer.getUser().getId() : null);
        dto.setFirstName(customer.getFirstName());
        dto.setLastName(customer.getLastName());
        dto.setEmail(customer.getEmail());
        dto.setPhoneNumber(customer.getPhoneNumber());
        dto.setAddress(customer.getAddress());
        return dto;
    }

    static Customer toEntity(CustomerDTO dto) {
        if (dto == null) return null;
        Customer entity = new Customer();
        entity.setId(dto.getId());
        // Note: User mapping would need to be handled separately since it requires fetching the User entity
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setEmail(dto.getEmail());
        entity.setPhoneNumber(dto.getPhoneNumber());
        entity.setAddress(dto.getAddress());
        return entity;
    }
}
