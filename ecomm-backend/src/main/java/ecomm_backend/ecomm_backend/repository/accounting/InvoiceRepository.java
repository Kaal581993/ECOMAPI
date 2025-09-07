/**
 * ================================================================
 * File: InvoiceRepository.java
 * Location: src/main/java/ecomm_backend/ecomm_backend/repository/accounting/
 * 
 * Description:
 * Repository for managing Invoice entities in DB.
 * Provides CRUD + finder methods.
 * ================================================================
 */
package ecomm_backend.ecomm_backend.repository.accounting;

import ecomm_backend.ecomm_backend.entity.accounting.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Invoice findByInvoiceNumber(String invoiceNumber);
}
