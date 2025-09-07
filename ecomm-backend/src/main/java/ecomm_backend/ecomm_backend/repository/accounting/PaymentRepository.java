/**
 * ================================================================
 * File: PaymentRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/accounting/
 * 
 * Description:
 * Repository for managing Payment entities in DB.
 * Provides CRUD + custom queries.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.repository.accounting;

import ecomm_backend.ecomm_backend.entity.accounting.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByInvoiceId(Long invoiceId);
}
