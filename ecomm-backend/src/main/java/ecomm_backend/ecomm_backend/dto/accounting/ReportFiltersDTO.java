/**
 * ============================================================
 * File: ReportFiltersDTO.java
 * Location: ecomm_backend.ecomm_backend.dto.accounting
 * Author: Viral Prajapati
 * Date: 2025-08-30
 *
 * Description:
 * Data Transfer Object (DTO) representing filters that can be applied
 * when generating accounting or financial reports.
 * 
 * This class is meant to encapsulate various filtering criteria
 * such as date ranges, customer filters, product filters, and status filters.
 * 
 * ============================================================
 */

package ecomm_backend.ecomm_backend.dto.accounting;   // ✅ Correct base package for accounting DTOs

import java.math.BigDecimal;   // For minimum/maximum amounts
import java.time.LocalDate;    // For date range filters

/**
 * ReportFiltersDTO
 *
 * Purpose:
 * Encapsulates filters that can be applied for generating financial reports,
 * invoices, transactions, or tax summaries.
 */
public class ReportFiltersDTO {

    // ==============================
    // Field Declarations
    // ==============================

    private LocalDate startDate;        // Report start date
    private LocalDate endDate;          // Report end date
    private Long customerId;            // Filter by customer
    private Long productId;             // Filter by product
    private String status;              // Report status filter (e.g., PAID, PENDING, REFUNDED)
    private BigDecimal minAmount;       // Minimum transaction amount
    private BigDecimal maxAmount;       // Maximum transaction amount

    // ==============================
    // Constructors
    // ==============================

    public ReportFiltersDTO() {
        // Default constructor
    }

    public ReportFiltersDTO(LocalDate startDate, LocalDate endDate, Long customerId,
                            Long productId, String status,
                            BigDecimal minAmount, BigDecimal maxAmount) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.customerId = customerId;
        this.productId = productId;
        this.status = status;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
    }

    // ==============================
    // Getter and Setter Methods
    // ==============================

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
    }

    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
    }
}
