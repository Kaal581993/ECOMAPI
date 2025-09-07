package ecomm_backend.ecomm_backend.dto.accounting;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * PaymentResponseDTO
 * Standardized response payload for a processed payment.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponseDTO {
    private Long paymentId;
    private Long invoiceId;
    private Long orderId;

    private BigDecimal amount;
    private String currency;

    // e.g., SUCCESS, FAILED, PENDING
    private String status;

    // Gateway or application message
    private String message;

    // Gateway transaction reference / id
    private String transactionReference;

    private Instant createdAt;
}
