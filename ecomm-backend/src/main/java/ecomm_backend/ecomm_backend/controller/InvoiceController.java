// File: src/main/java/com/ecomm/controller/InvoiceController.java
// Author: Viral Prajapati
// Description: REST Controller for generating invoices (PDF or JSON)

package ecomm_backend.ecomm_backend.controller;

import ecomm_backend.ecomm_backend.dto.accounting.InvoiceDTO;
import ecomm_backend.ecomm_backend.service.accounting.InvoiceService;
import ecomm_backend.ecomm_backend.service.accounting.InvoiceServiceImpl;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;
    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    // Get Invoice (JSON)
    @GetMapping("/{orderId}")
    public ResponseEntity<InvoiceDTO> getInvoice(@PathVariable Long orderId) {
        return ResponseEntity.ok(invoiceService.generateInvoice(orderId));
    }

    // Get Invoice (PDF download)
    @GetMapping("/{orderId}/pdf")
    public ResponseEntity<byte[]> getInvoicePdf(@PathVariable Long orderId) {
        byte[] pdf = invoiceService.generateInvoicePdf(orderId);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=invoice_" + orderId + ".pdf")
                .body(pdf);
    }
}
