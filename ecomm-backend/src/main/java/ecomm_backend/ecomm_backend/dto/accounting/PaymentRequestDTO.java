/**
 * =====================================================================
 * File Name   : PaymentRequestDTO.java
 * Location    : ecomm_backend/ecomm_backend/dto/accounting/
 * Author      : Kilo Code Assistant
 * Created On  : 02-Sep-2025
 * Description : Data Transfer Object for carrying payment request
 *               information between layers (Controller ↔ Service).
 *               Used specifically for payment processing requests.
 * =====================================================================
 */

package ecomm_backend.ecomm_backend.dto.accounting;

// ===============================
// Import Statements
// ===============================
import java.math.BigDecimal;
// BigDecimal is used for precise monetary values without floating-point errors.

/**
 * ==============================================================
 * Class Name  : PaymentRequestDTO
 * Purpose     : Encapsulates payment request details such as 
 *               invoice reference, payment method, and amount.
 *               This DTO is specifically used for payment requests
 *               rather than representing existing payment entities.
 * ==============================================================
 */
public class PaymentRequestDTO {

    // ===============================
    // Field Declarations
    // ===============================

    private Long invoiceId;                // Associated invoice reference
    private BigDecimal amount;             // Payment amount
    private String paymentMethod;          // Mode of payment (e.g., CARD, UPI, NETBANKING, COD)
    private String transactionReference;   // External transaction ID/reference

    // ===============================
    // Constructors
    // ===============================

    public PaymentRequestDTO() {
        // Default constructor
    }

    public PaymentRequestDTO(Long invoiceId, BigDecimal amount, String paymentMethod, String transactionReference) {
        this.invoiceId = invoiceId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.transactionReference = transactionReference;
    }

    // ===============================
    // Getters and Setters
    // ===============================

    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }
}