/**
 * File: ReportingController.java
 * Location: ecomm_backend.ecomm_backend.controller
 * Author: Viral Prajapati
 * Date: 2025-09-02
 *
 * REST endpoints for business reporting.
 */

package ecomm_backend.ecomm_backend.controller;

import ecomm_backend.ecomm_backend.service.reporting.ReportingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reports")
public class ReportingController {

    private final ReportingService reportingService;

    public ReportingController(ReportingService reportingService) {
        this.reportingService = reportingService;
    }

    @GetMapping("/sales")
    public ResponseEntity<List<Map<String, Object>>> getSalesReport(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {
        // Provide default dates if not specified (last 30 days)
        if (startDate == null) {
            startDate = LocalDate.now().minusDays(30);
        }
        if (endDate == null) {
            endDate = LocalDate.now();
        }
        
        List<Map<String, Object>> report = reportingService.generateSalesReport(startDate, endDate);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/product-performance")
    public ResponseEntity<Map<String, Object>> getProductPerformance(@RequestParam Long productId) {
        Map<String, Object> report = reportingService.generateProductPerformanceReport(productId);
        return ResponseEntity.ok(report);
    }
}
