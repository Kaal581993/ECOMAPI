/**
 * ================================================================
 * File: PaymentStatus.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/entity/accounting/
 * Author: Viral Prajapati
 * Description:
 * Enum representing lifecycle states of a Payment.
 * Enforces strong typing vs. free-form strings.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.entity.accounting;

public enum PaymentStatus {
    PENDING,     // Payment initiated but not yet confirmed
    SUCCESS,     // Payment completed successfully
    FAILED,      // Payment attempt failed
    REFUNDED     // Payment reversed/refunded
}
