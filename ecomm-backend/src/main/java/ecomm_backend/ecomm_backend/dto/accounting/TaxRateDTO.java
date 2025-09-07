/**
 * ==============================================================
 * File: TaxRateDTO.java
 * Location: ecomm-backend/src/main/java/ecomm_backend/ecomm_backend/dto/accounting/
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description:
 *   This class represents the Data Transfer Object (DTO) for Tax Rates
 *   within the accounting module of the eCommerce backend.
 *   It is used to transfer data between layers (Controller ↔ Service ↔ Client)
 *   without exposing entity internals.
 *
 *   TaxRateDTO captures details about:
 *     - Associated tax type (like GST, VAT, etc.)
 *     - Applicable rate percentage
 *     - Effective start and end dates
 *     - Status of the tax rate (active/inactive)
 *
 * ==============================================================
 */

package ecomm_backend.ecomm_backend.dto.accounting; 
// Package for all Accounting DTO classes, ensuring proper organization.

/* ==============================================================
 * Import Statements
 * ==============================================================
 */
import java.math.BigDecimal; 
// BigDecimal is used instead of double/float for monetary or percentage values
// to prevent rounding errors and ensure precision in tax calculations.

import java.time.LocalDate; 
// LocalDate is used to represent effective start and end dates of tax rates
// without timezone issues.

/* ==============================================================
 * Class Declaration
 * ==============================================================
 */
public class TaxRateDTO {

    /* ==============================================================
     * Field Declarations
     * ==============================================================
     */
    private Long id;  
    // Unique identifier for the tax rate DTO

    private Long taxTypeId;  
    // ID referencing the related TaxType (e.g., GST, VAT)

    private BigDecimal rate;  
    // The tax rate percentage (e.g., 5.00 for 5%)

    private LocalDate effectiveFrom;  
    // Date from which this tax rate becomes applicable

    private LocalDate effectiveTo;  
    // Date until which this tax rate remains applicable

    private Boolean active;  
    // Indicates if this tax rate is currently active or not

    /* ==============================================================
     * Constructors
     * ==============================================================
     */

    // Default constructor
    public TaxRateDTO() {}

    // All-args constructor
    public TaxRateDTO(Long id, Long taxTypeId, BigDecimal rate, LocalDate effectiveFrom, LocalDate effectiveTo, Boolean active) {
        this.id = id;
        this.taxTypeId = taxTypeId;
        this.rate = rate;
        this.effectiveFrom = effectiveFrom;
        this.effectiveTo = effectiveTo;
        this.active = active;
    }

    /* ==============================================================
     * Getter and Setter Methods
     * ==============================================================
     */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTaxTypeId() {
        return taxTypeId;
    }

    public void setTaxTypeId(Long taxTypeId) {
        this.taxTypeId = taxTypeId;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public LocalDate getEffectiveFrom() {
        return effectiveFrom;
    }

    public void setEffectiveFrom(LocalDate effectiveFrom) {
        this.effectiveFrom = effectiveFrom;
    }

    public LocalDate getEffectiveTo() {
        return effectiveTo;
    }

    public void setEffectiveTo(LocalDate effectiveTo) {
        this.effectiveTo = effectiveTo;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    /* ==============================================================
     * toString() Method
     * ==============================================================
     */
    @Override
    public String toString() {
        return "TaxRateDTO{" +
                "id=" + id +
                ", taxTypeId=" + taxTypeId +
                ", rate=" + rate +
                ", effectiveFrom=" + effectiveFrom +
                ", effectiveTo=" + effectiveTo +
                ", active=" + active +
                '}';
    }
}
