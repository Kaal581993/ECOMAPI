/**
 * ======================================================
 * File: AccountingService.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/service/accounting
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 *
 * Description:
 * Service layer for handling accounting-related operations
 * in the eCommerce API. This includes CRUD logic for
 * invoices and payments, with extendable structure for
 * taxes, refunds, discounts, etc.
 *
 * Protocols:
 * - Follows strict file-level, class-level, and method-level comments.
 * - Package path aligned with project tree dump protocol.
 * - Uses repository interfaces for DB operations.
 * ======================================================
 */

package ecomm_backend.ecomm_backend.service.accounting; 
// Defines this class under the accounting service package as per tree dump

// ======================= Import Statements =======================

// Spring stereotype annotation for service layer components
import org.springframework.stereotype.Service;

// Dependency Injection support
import org.springframework.beans.factory.annotation.Autowired;

// Java utility imports for handling lists and optionals
import java.util.List;
import java.util.Optional;

// Import accounting entities (Invoice, Payment)
import ecomm_backend.ecomm_backend.entity.accounting.Invoice;
import ecomm_backend.ecomm_backend.entity.accounting.Payment;

// Import accounting DTOs
import ecomm_backend.ecomm_backend.dto.accounting.PaymentRequestDTO;
import ecomm_backend.ecomm_backend.dto.accounting.PaymentResponseDTO;

// Import repositories for accounting entities
import ecomm_backend.ecomm_backend.repository.accounting.InvoiceRepository;
import ecomm_backend.ecomm_backend.repository.accounting.PaymentRepository;

// =================================================================

/**
 * AccountingService
 * ------------------------------------------------------
 * Handles CRUD operations for accounting entities such as
 * invoices and payments. Acts as a bridge between the
 * controller layer and repositories.
 */
@Service
public class AccountingService {

    // ======================= Field Declarations =======================

    private final InvoiceRepository invoiceRepository;   // Repository for Invoice entity
    private final PaymentRepository paymentRepository;   // Repository for Payment entity

    // ======================= Constructor Injection =======================

    /**
     * Constructor for dependency injection of repositories
     */
    @Autowired
    public AccountingService(InvoiceRepository invoiceRepository, PaymentRepository paymentRepository) {
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
    }

    // ======================= Invoice CRUD Methods =======================

    /**
     * Create or Update an Invoice
     * @param invoice Invoice entity object
     * @return Saved invoice object
     */
    public Invoice saveInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice); // Persists the invoice in DB
    }

    /**
     * Fetch all invoices
     * @return List of invoices
     */
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    /**
     * Fetch a single invoice by ID
     * @param id Invoice ID
     * @return Optional containing invoice if found
     */
    public Optional<Invoice> getInvoiceById(Long id) {
        return invoiceRepository.findById(id);
    }

    /**
     * Delete an invoice by ID
     * @param id Invoice ID
     */
    public void deleteInvoice(Long id) {
        invoiceRepository.deleteById(id);
    }

    // ======================= Payment CRUD Methods =======================

    /**
     * Create or Update a Payment
     * @param payment Payment entity object
     * @return Saved payment object
     */
    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment); // Persists the payment in DB
    }

    /**
     * Fetch all payments
     * @return List of payments
     */
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    /**
     * Fetch a single payment by ID
     * @param id Payment ID
     * @return Optional containing payment if found
     */
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    /**
     * Delete a payment by ID
     * @param id Payment ID
     */
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }

    /**
     * Process a payment request
     * @param paymentRequest Payment request details
     * @return PaymentResponseDTO with processed payment information
     */
    public PaymentResponseDTO processPayment(PaymentRequestDTO paymentRequest) {
        // Find the invoice by ID
        Optional<Invoice> optionalInvoice = invoiceRepository.findById(paymentRequest.getInvoiceId());
        if (!optionalInvoice.isPresent()) {
            // Handle case where invoice is not found
            return PaymentResponseDTO.builder()
                .paymentId(null)
                .invoiceId(paymentRequest.getInvoiceId())
                .amount(paymentRequest.getAmount())
                .currency("INR") // Default currency
                .status("FAILED") // Status for failed payment
                .message("Invoice not found")
                .transactionReference(paymentRequest.getTransactionReference())
                .createdAt(java.time.Instant.now())
                .build();
        }
        
        // Create a Payment entity from the request
        Payment payment = new Payment();
        
        // Set payment properties
        payment.setInvoice(optionalInvoice.get());
        payment.setAmount(paymentRequest.getAmount());
        payment.setMethod(paymentRequest.getPaymentMethod());
        payment.setPaymentDate(java.time.LocalDate.now());
        
        // Save payment
        Payment savedPayment = savePayment(payment);
        
        // Build and return response DTO
        return PaymentResponseDTO.builder()
            .paymentId(savedPayment.getId())
            .invoiceId(paymentRequest.getInvoiceId())
            .amount(paymentRequest.getAmount())
            .currency("INR") // Default currency
            .status("SUCCESS") // Default status
            .message("Payment processed successfully")
            .transactionReference(paymentRequest.getTransactionReference())
            .createdAt(java.time.Instant.now())
            .build();
    }
}
