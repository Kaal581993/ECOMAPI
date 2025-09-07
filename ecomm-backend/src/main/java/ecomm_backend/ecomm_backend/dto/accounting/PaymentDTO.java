/**
 * =====================================================================
 * File Name   : PaymentDTO.java
 * Location    : ecomm_backend/ecomm_backend/dto/accounting/
 * Author      : Viral Prajapati
 * Created On  : 30-Aug-2025
 * Description : Data Transfer Object for carrying payment-related
 *               information between layers (Controller ↔ Service ↔ DB).
 *               Ensures sensitive data like card details are not exposed.
 * =====================================================================
 */

package ecomm_backend.ecomm_backend.dto.accounting;

// ===============================
// Import Statements
// ===============================
import java.math.BigDecimal; 
// BigDecimal is used for precise monetary values without floating-point errors.

import java.time.LocalDateTime; 
// LocalDateTime represents payment timestamp (date and time).

/**
 * ==============================================================
 * Class Name  : PaymentDTO
 * Purpose     : Encapsulates payment details such as paymentId,
 *               invoice reference, payment method, and amount.
 * ==============================================================
 */
public class PaymentDTO {

    // ===============================
    // Field Declarations
    // ===============================

    private Long paymentId;                // Unique identifier for payment
    private Long invoiceId;                // Associated invoice reference
    private BigDecimal amountPaid;         // Payment amount
    private String paymentMethod;          // Mode of payment (e.g., CARD, UPI, NETBANKING, COD)
    private LocalDateTime paymentDate;     // Timestamp when payment was made
    private String transactionReference;   // External transaction ID/reference
    private String status;                 // Status of payment (e.g., SUCCESS, FAILED, PENDING)

    // ===============================
    // Constructors
    // ===============================

    public PaymentDTO() {
        // Default constructor
    }

    public PaymentDTO(Long paymentId, Long invoiceId, BigDecimal amountPaid, String paymentMethod,
                      LocalDateTime paymentDate, String transactionReference, String status) {
        this.paymentId = paymentId;
        this.invoiceId = invoiceId;
        this.amountPaid = amountPaid;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.transactionReference = transactionReference;
        this.status = status;
    }

    // ===============================
    // Getters and Setters
    // ===============================

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(BigDecimal amountPaid) {
        this.amountPaid = amountPaid;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
