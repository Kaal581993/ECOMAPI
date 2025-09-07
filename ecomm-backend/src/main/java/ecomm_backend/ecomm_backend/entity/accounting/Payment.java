/**
 * ================================================================
 * File: Payment.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/entity/accounting/
 * Author: Viral Prajapati
 * Description:
 * Represents a payment entity linked to an invoice. 
 * Uses enum PaymentStatus for lifecycle management.
 * 
 * ================================================================
 * 
 * Note: Please add Modified by comment in case of any 
 * changes maded, add the cchange log comment
 * 
 */
package ecomm_backend.ecomm_backend.entity.accounting;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payments")
public class Payment extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;



    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate paymentDate;

    @Column(nullable = false)
    private String method; // e.g. CREDIT_CARD, PAYPAL, BANK_TRANSFER

    @Enumerated(EnumType.STRING)   // Store enum name (PENDING, SUCCESS, etc.)
    @Column(nullable = false, length = 20)
    private PaymentStatus status = PaymentStatus.PENDING; // default

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Invoice getInvoice() { return invoice; }
    public void setInvoice(Invoice invoice) { this.invoice = invoice; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
}
