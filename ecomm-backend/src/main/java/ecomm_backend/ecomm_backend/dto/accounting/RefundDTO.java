/**
 * ================================================================
 * File: RefundDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/accounting/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description: 
 *   Data Transfer Object (DTO) for refund-related information in 
 *   the eCommerce system. This class is responsible for carrying 
 *   refund data between processes (Controller ↔ Service ↔ DB Layer).
 *
 *   It encapsulates refund details such as refundId, orderId, 
 *   paymentId, refundAmount, refundStatus, reason, and timestamps.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.accounting;  
// Package where all accounting-related DTOs reside, ensures modular structure

// ================================================================
// Import Statements
// ================================================================
import java.math.BigDecimal;  
// BigDecimal is used instead of double for monetary values to avoid precision issues

import java.time.LocalDateTime;  
// LocalDateTime is used to represent date and time (refund date)

// ================================================================
// Class Declaration
// ================================================================
/**
 * RefundDTO:
 * - Represents a refund in the system.
 * - Used to transfer refund-related data without exposing entity internals.
 */
public class RefundDTO {

    // ================================================================
    // Field Declarations
    // ================================================================

    private Long refundId;           // Unique identifier for the refund
    private Long orderId;            // Reference to the order being refunded
    private Long paymentId;          // Reference to the payment transaction
    private BigDecimal refundAmount; // Amount refunded to the customer
    private String refundStatus;     // Status of refund (e.g., INITIATED, COMPLETED, FAILED)
    private String reason;           // Reason for refund (e.g., "Product Damaged", "Order Cancelled")
    private LocalDateTime refundDate;// Date and time when refund was processed

    // ================================================================
    // Constructors
    // ================================================================

    /**
     * Default no-argument constructor.
     * Required for serialization/deserialization.
     */
    public RefundDTO() {}

    /**
     * Parameterized constructor.
     * Allows initialization of all fields during object creation.
     */
    public RefundDTO(Long refundId, Long orderId, Long paymentId, BigDecimal refundAmount,
                     String refundStatus, String reason, LocalDateTime refundDate) {
        this.refundId = refundId;
        this.orderId = orderId;
        this.paymentId = paymentId;
        this.refundAmount = refundAmount;
        this.refundStatus = refundStatus;
        this.reason = reason;
        this.refundDate = refundDate;
    }

    // ================================================================
    // Getters and Setters
    // ================================================================

    public Long getRefundId() {
        return refundId;
    }

    public void setRefundId(Long refundId) {
        this.refundId = refundId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public BigDecimal getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(BigDecimal refundAmount) {
        this.refundAmount = refundAmount;
    }

    public String getRefundStatus() {
        return refundStatus;
    }

    public void setRefundStatus(String refundStatus) {
        this.refundStatus = refundStatus;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getRefundDate() {
        return refundDate;
    }

    public void setRefundDate(LocalDateTime refundDate) {
        this.refundDate = refundDate;
    }

    // ================================================================
    // toString Method
    // ================================================================

    /**
     * Provides a string representation of RefundDTO.
     * Useful for logging/debugging.
     */
    @Override
    public String toString() {
        return "RefundDTO{" +
                "refundId=" + refundId +
                ", orderId=" + orderId +
                ", paymentId=" + paymentId +
                ", refundAmount=" + refundAmount +
                ", refundStatus='" + refundStatus + '\'' +
                ", reason='" + reason + '\'' +
                ", refundDate=" + refundDate +
                '}';
    }
}
