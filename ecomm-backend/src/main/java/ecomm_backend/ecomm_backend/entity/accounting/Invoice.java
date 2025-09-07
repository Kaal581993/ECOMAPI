/**
 * ================================================================
 * File: Invoice.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/entity/accounting/
 * 
 * Description:
 * Represents an invoice entity in the accounting module. 
 * Stores invoice details such as number, date, amount, status.
 * 
 * Extends: AuditableEntity (for createdAt, updatedAt, etc.)
 * ================================================================
 */
package ecomm_backend.ecomm_backend.entity.accounting;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity; // Base class for audit fields
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "invoices")
@SequenceGenerator(
    name = "invoices_seq",
    sequenceName = "invoices_seq",
    allocationSize = 1
)

public class Invoice extends AuditableEntity {

    @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "invoices_seq")
    // Alternative strategy if sequence is not preferred:
        //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String invoiceNumber;

    @Column(nullable = false)
    private LocalDate invoiceDate;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Column(nullable = false)
    private String status; // e.g. PAID, UNPAID, PENDING

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
