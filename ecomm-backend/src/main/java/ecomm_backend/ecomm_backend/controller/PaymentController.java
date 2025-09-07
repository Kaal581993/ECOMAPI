
package ecomm_backend.ecomm_backend.controller;

import ecomm_backend.ecomm_backend.dto.accounting.PaymentRequestDTO;
import ecomm_backend.ecomm_backend.dto.accounting.PaymentResponseDTO;
import ecomm_backend.ecomm_backend.service.accounting.AccountingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for handling payments (via AccountingService)
 */
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final AccountingService accountingService;
    
    public PaymentController(AccountingService accountingService) {
        this.accountingService = accountingService;
    }

    @PostMapping("/process")
    public ResponseEntity<PaymentResponseDTO> processPayment(@RequestBody PaymentRequestDTO request) {
        return ResponseEntity.ok(accountingService.processPayment(request));
    }
}
