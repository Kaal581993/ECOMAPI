package ecomm_backend.ecomm_backend.mapper;

import ecomm_backend.ecomm_backend.dto.accounting.PaymentDTO;
import ecomm_backend.ecomm_backend.entity.accounting.Payment;
import ecomm_backend.ecomm_backend.entity.accounting.Invoice;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Mapper utility class for converting between Payment entity and PaymentDTO.
 * Provides full mapping between entity and DTO fields.
 */
public class PaymentMapper {

    /**
     * Converts Payment entity → PaymentDTO.
     * @param payment - The Payment entity.
     * @return PaymentDTO - Data Transfer Object with payment details.
     */
    public static PaymentDTO toDto(Payment payment) {
        if (payment == null) return null;
        PaymentDTO dto = new PaymentDTO();
        dto.setPaymentId(payment.getId());
        // Map invoice if it exists
        if (payment.getInvoice() != null) {
            dto.setInvoiceId(payment.getInvoice().getId());
        }
        dto.setAmountPaid(payment.getAmount());
        // Convert LocalDate to LocalDateTime (start of day)
        if (payment.getPaymentDate() != null) {
            dto.setPaymentDate(payment.getPaymentDate().atStartOfDay());
        }
        dto.setPaymentMethod(payment.getMethod());
        // Set default values for fields not in entity
        dto.setTransactionReference(null); // Will be set when transaction reference is implemented
        dto.setStatus(null); // Will be set when payment status is implemented
        return dto;
    }

    /**
     * Converts PaymentDTO → Payment entity.
     * @param dto - The PaymentDTO.
     * @return Payment entity for persistence.
     */
    public static Payment toEntity(PaymentDTO dto) {
        if (dto == null) return null;
        Payment entity = new Payment();
        entity.setId(dto.getPaymentId());
        entity.setAmount(dto.getAmountPaid());
        // Convert LocalDateTime to LocalDate
        if (dto.getPaymentDate() != null) {
            entity.setPaymentDate(dto.getPaymentDate().toLocalDate());
        }
        entity.setMethod(dto.getPaymentMethod());
        // Note: Invoice field is not mapped from DTO and will need to be set separately
        return entity;
    }
}
