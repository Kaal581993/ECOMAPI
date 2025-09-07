
/**
 * File: InvoiceItemDTO.java
 * Location: com.ecomm.backend.dto.accounting
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 *
 * Description:
 * This Data Transfer Object (DTO) represents a single item in an invoice. 
 * It is used to transfer invoice item data between the frontend (React) and the backend (Spring Boot).
 * 
 * Each invoice item includes product/service details, quantity, price, and tax information.
 * This DTO avoids exposing unnecessary database entities directly in the API layer.
 */

package ecomm_backend.ecomm_backend.dto.accounting;
// Package declaration: Organizing DTO classes under accounting for modular structure

import java.math.BigDecimal;  
// BigDecimal is used for monetary values to ensure precision in calculations

/**
 * InvoiceItemDTO Class
 * --------------------
 * Represents individual invoice line items (e.g., a product or service).
 */
public class InvoiceItemDTO {

    // Unique identifier of the invoice item (useful for updates)
    private Long id;

    // Description of the product or service
    private String description;

    // Quantity purchased
    private Integer quantity;

    // Price per unit of the product/service
    private BigDecimal unitPrice;

    // Applicable tax rate for this item (e.g., 18%)
    private BigDecimal taxRate;

    // Total amount before tax (quantity * unitPrice)
    private BigDecimal subTotal;

    // Tax amount calculated for this item
    private BigDecimal taxAmount;

    // Final total after adding tax (subTotal + taxAmount)
    private BigDecimal totalAmount;

    // ==========================
    // Getters and Setters
    // ==========================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(BigDecimal subTotal) {
        this.subTotal = subTotal;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}
