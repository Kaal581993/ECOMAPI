package ecomm_backend.ecomm_backend.mapper;

import ecomm_backend.ecomm_backend.dto.accounting.InvoiceDTO;
import ecomm_backend.ecomm_backend.entity.accounting.Invoice;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Mapper utility class for converting between Invoice entity and InvoiceDTO.
 * Provides full mapping between entity and DTO fields.
 */
public class InvoiceMapper {

    /**
     * Converts Invoice entity → InvoiceDTO.
     * @param invoice - The Invoice entity.
     * @return InvoiceDTO - Data Transfer Object with invoice details.
     */
    public static InvoiceDTO toDto(Invoice invoice) {
        if (invoice == null) return null;
        InvoiceDTO dto = new InvoiceDTO();
        dto.setInvoiceId(invoice.getId());
        dto.setTotalAmount(invoice.getTotalAmount());
        dto.setStatus(invoice.getStatus());
        // Convert LocalDate to LocalDateTime (start of day)
        if (invoice.getInvoiceDate() != null) {
            dto.setInvoiceDate(invoice.getInvoiceDate().atStartOfDay());
        }
        // Set default values for fields not in entity
        dto.setOrderId(null); // Will be set when Order module is ready
        dto.setCustomerId(null); // Will be set when Order module is ready
        dto.setTaxAmount(null); // Will be set when tax calculation is implemented
        dto.setDiscount(null); // Will be set when discount calculation is implemented
        dto.setDueDate(null); // Will be set when due date calculation is implemented
        return dto;
    }

    /**
     * Converts InvoiceDTO → Invoice entity.
     * @param dto - The InvoiceDTO.
     * @return Invoice entity for persistence.
     */
    public static Invoice toEntity(InvoiceDTO dto) {
        if (dto == null) return null;
        Invoice entity = new Invoice();
        entity.setId(dto.getInvoiceId());
        entity.setTotalAmount(dto.getTotalAmount());
        entity.setStatus(dto.getStatus());
        // Convert LocalDateTime to LocalDate
        if (dto.getInvoiceDate() != null) {
            entity.setInvoiceDate(dto.getInvoiceDate().toLocalDate());
        }
        // Note: Fields like invoiceNumber are not mapped from DTO and will need to be set separately
        return entity;
    }
}
