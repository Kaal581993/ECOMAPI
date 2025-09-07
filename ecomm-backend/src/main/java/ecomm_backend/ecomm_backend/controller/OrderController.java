/**
 * ===========================================================
 * File: OrderController.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/controller/
 * Author: Kilo Code Assistant
 * Created On: 02-Sep-2025
 *
 * Description:
 * This controller exposes REST API endpoints for managing Orders
 * and processing payments in the eCommerce system. It follows
 * a DTO-based approach to ensure proper data transfer between layers.
 *
 * Responsibilities:
 * - Process payment requests for orders
 * - Handle order-related operations
 * - Delegates business logic to appropriate services
 * - Returns standardized API responses
 * ===========================================================
 */

package ecomm_backend.ecomm_backend.controller;

/* ===========================================================
 * Import Statements (with explanations)
 * ===========================================================
 */

// Import accounting DTOs
import ecomm_backend.ecomm_backend.dto.accounting.PaymentRequestDTO;
import ecomm_backend.ecomm_backend.dto.accounting.PaymentDTO;

// Import accounting entities
import ecomm_backend.ecomm_backend.entity.accounting.Payment;
import ecomm_backend.ecomm_backend.entity.accounting.Invoice;

// Import accounting repositories
import ecomm_backend.ecomm_backend.repository.accounting.InvoiceRepository;

// Import accounting service
import ecomm_backend.ecomm_backend.service.accounting.AccountingService;

// Import Spring framework components
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Import Java utilities
import java.util.List;
import java.util.Optional;
import java.math.BigDecimal;
import java.time.LocalDate;

/* ===========================================================
 * Class Declaration
 * ===========================================================
 */

/**
 * OrderController
 *
 * This REST controller provides operations for order management
 * and payment processing. It acts as the entry point for API
 * clients (like frontend React) to handle order-related functionality.
 */
@RestController
@RequestMapping("/api/orders") // Base path for all order-related APIs
public class OrderController {

    /* ===========================================================
     * Field Declarations
     * ===========================================================
     */

    private final AccountingService accountingService;
    private final InvoiceRepository invoiceRepository;
    // Service dependency for accounting operations

    /* ===========================================================
     * Constructor Injection
     * ===========================================================
     */

    /**
     * Constructor-based injection of AccountingService.
     *
     * @param accountingService - service bean injected by Spring
     * @param invoiceRepository - repository bean injected by Spring
     */
    @Autowired
    public OrderController(AccountingService accountingService, InvoiceRepository invoiceRepository) {
        this.accountingService = accountingService;
        this.invoiceRepository = invoiceRepository;
    }

    /* ===========================================================
     * API Endpoints
     * ===========================================================
     */

    /**
     * Process a payment for an order.
     *
     * @param paymentRequest Payment request details
     * @return ResponseEntity with created Payment and HTTP 201 Created
     */
    @PostMapping("/payments")
    public ResponseEntity<PaymentDTO> processPayment(@RequestBody PaymentRequestDTO paymentRequest) {
        // Find the invoice by ID
        Optional<Invoice> optionalInvoice = invoiceRepository.findById(paymentRequest.getInvoiceId());
        if (!optionalInvoice.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        // Create a Payment entity from the request
        Payment payment = new Payment();
        payment.setInvoice(optionalInvoice.get());
        payment.setAmount(paymentRequest.getAmount());
        payment.setMethod(paymentRequest.getPaymentMethod());
        payment.setPaymentDate(LocalDate.now());
        
        // Save payment via service
        Payment savedPayment = accountingService.savePayment(payment);
        
        // Convert entity to DTO for response
        PaymentDTO paymentDTO = new PaymentDTO(
            savedPayment.getId(),
            savedPayment.getInvoice().getId(),
            savedPayment.getAmount(),
            savedPayment.getMethod(),
            savedPayment.getPaymentDate().atStartOfDay(), // Convert LocalDate to LocalDateTime
            "", // transaction reference not stored in entity
            "SUCCESS" // status not stored in entity
        );
        
        // Return newly created payment with HTTP status 201
        return new ResponseEntity<>(paymentDTO, HttpStatus.CREATED);
    }

    /**
     * Get all payments.
     *
     * @return ResponseEntity containing list of Payments and HTTP 200 OK
     */
    @GetMapping("/payments")
    public ResponseEntity<List<Payment>> getAllPayments() {
        // Retrieve all payments
        List<Payment> payments = accountingService.getAllPayments();
        return ResponseEntity.ok(payments); // Return HTTP 200 response
    }

    /**
     * Get payment by ID.
     *
     * @param paymentId ID of the payment to fetch
     * @return ResponseEntity containing Payment or throws exception if not found
     */
    @GetMapping("/payments/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable("id") Long paymentId) {
        // Retrieve payment by ID
        Optional<Payment> payment = accountingService.getPaymentById(paymentId);
        if (payment.isPresent()) {
            return ResponseEntity.ok(payment.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
