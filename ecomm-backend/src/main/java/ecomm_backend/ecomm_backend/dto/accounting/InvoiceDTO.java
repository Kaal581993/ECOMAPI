
/**
 * File: InvoiceDTO.java
 * Location: src/main/java/ecomm_backend.ecomm_backend.dto.accounting/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 *
 * Description:
 * This Data Transfer Object (DTO) represents an invoice entity in the eCommerce system.
 * It is used to transfer invoice-related data between different layers (controller, service, repository)
 * without exposing the actual database entities.
 *
 * An Invoice is generated when a customer places an order, containing details of the order,
 * billing amount, tax, discounts, and status of payment.
 */

package ecomm_backend.ecomm_backend.dto.accounting; // Defines the package location for InvoiceDTO class

import java.math.BigDecimal; // For precise monetary values (price, tax, total)
import java.time.LocalDateTime; // For invoice date and due date handling

/**
 * Class: InvoiceDTO
 * Purpose: Holds invoice details for transferring data across application layers.
 */
public class InvoiceDTO {

    // ============================
    // Field Declarations
    // ============================

    private Long invoiceId;           // Unique identifier for the invoice
    private Long orderId;             // Associated order ID
    private Long customerId;          // Customer who owns this invoice

    private BigDecimal totalAmount;   // Total invoice amount including tax and discount
    private BigDecimal taxAmount;     // Tax applied on the order
    private BigDecimal discount;      // Any discount applied

    private LocalDateTime invoiceDate; // Date when invoice was generated
    private LocalDateTime dueDate;     // Due date for payment

    private String status;            // Invoice status (e.g., PAID, PENDING, OVERDUE, CANCELLED)

    // ============================
    // Constructors
    // ============================

    public InvoiceDTO() {
        // Default constructor
    }

    public InvoiceDTO(Long invoiceId, Long orderId, Long customerId, BigDecimal totalAmount,
                      BigDecimal taxAmount, BigDecimal discount, LocalDateTime invoiceDate,
                      LocalDateTime dueDate, String status) {
        this.invoiceId = invoiceId;
        this.orderId = orderId;
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.taxAmount = taxAmount;
        this.discount = discount;
        this.invoiceDate = invoiceDate;
        this.dueDate = dueDate;
        this.status = status;
    }

    // ============================
    // Getter and Setter Methods
    // ============================

    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public LocalDateTime getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDateTime invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // ============================
    // toString Method
    // ============================

    @Override
    public String toString() {
        return "InvoiceDTO{" +
                "invoiceId=" + invoiceId +
                ", orderId=" + orderId +
                ", customerId=" + customerId +
                ", totalAmount=" + totalAmount +
                ", taxAmount=" + taxAmount +
                ", discount=" + discount +
                ", invoiceDate=" + invoiceDate +
                ", dueDate=" + dueDate +
                ", status='" + status + '\'' +
                '}';
    }
}
