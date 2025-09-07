/**
 * ================================================================
 * File: TransactionDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/accounting/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * 
 * Description:
 * This Data Transfer Object (DTO) is used to transfer transaction-related
 * data between different layers (Controller, Service, Repository) of the 
 * eCommerce application. A Transaction represents the financial record 
 * of payments, refunds, or other monetary flows tied to orders.
 * 
 * DTOs are essential to decouple internal entity models from external 
 * API contracts and prevent unnecessary exposure of sensitive fields.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.dto.accounting; 
// Package declaration for accounting-related DTOs (Payment, Refund, Transaction, etc.)

import java.math.BigDecimal; 
// BigDecimal is used for precise financial calculations instead of double/float.

import java.time.LocalDateTime; 
// LocalDateTime is used to store the exact timestamp of when the transaction occurred.

/**
 * TransactionDTO
 * -------------------------------
 * Represents financial transaction details for orders.
 * Can be associated with Payments, Refunds, or system adjustments.
 */
public class TransactionDTO {

    // ==============================
    // Field Declarations
    // ==============================

    private Long id;  
    // Unique identifier for the transaction.

    private String transactionType;  
    // Type of transaction: e.g., "PAYMENT", "REFUND", "CHARGEBACK", "ADJUSTMENT".

    private BigDecimal amount;  
    // Monetary value of the transaction (precise with BigDecimal).

    private String currency;  
    // Currency of the transaction (e.g., "USD", "INR").

    private String paymentMethod;  
    // Payment method used (CREDIT_CARD, UPI, NETBANKING, PAYPAL, etc.).

    private String status;  
    // Current status: "PENDING", "COMPLETED", "FAILED", "REVERSED".

    private LocalDateTime transactionDate;  
    // Date and time when the transaction took place.

    private String referenceId;  
    // Reference ID from external payment gateways or refund systems.

    private Long orderId;  
    // Links the transaction back to the order it belongs to.

    // ==============================
    // Constructors
    // ==============================

    public TransactionDTO() {
        // Default no-argument constructor
    }

    public TransactionDTO(Long id, String transactionType, BigDecimal amount, String currency,
                          String paymentMethod, String status, LocalDateTime transactionDate,
                          String referenceId, Long orderId) {
        this.id = id;
        this.transactionType = transactionType;
        this.amount = amount;
        this.currency = currency;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.transactionDate = transactionDate;
        this.referenceId = referenceId;
        this.orderId = orderId;
    }

    // ==============================
    // Getters and Setters
    // ==============================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    // ==============================
    // toString() Method
    // ==============================

    @Override
    public String toString() {
        return "TransactionDTO{" +
                "id=" + id +
                ", transactionType='" + transactionType + '\'' +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", status='" + status + '\'' +
                ", transactionDate=" + transactionDate +
                ", referenceId='" + referenceId + '\'' +
                ", orderId=" + orderId +
                '}';
    }
}
