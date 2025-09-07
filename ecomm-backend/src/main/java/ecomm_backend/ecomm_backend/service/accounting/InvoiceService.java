package ecomm_backend.ecomm_backend.service.accounting;

import ecomm_backend.ecomm_backend.dto.accounting.InvoiceDTO;

import java.util.List;

/**
 * InvoiceService
 * Defines operations for generating and retrieving invoices.
 */
public interface InvoiceService {

    /**
     * Generate (or retrieve) invoice for a given order.
     * NOTE: Currently a thin wrapper; real logic will attach to Order module.
     */
    InvoiceDTO generateInvoice(Long orderId);

    /**
     * Generate a PDF for the given order's invoice.
     * NOTE: Placeholder; replace with a real PDF generator later.
     */
    byte[] generateInvoicePdf(Long orderId);

    /**
     * Retrieve invoice by id.
     */
    InvoiceDTO getInvoiceById(Long invoiceId);

    /**
     * List invoices by user.
     * TODO: Replace with repo query once user relation is established.
     */
    List<InvoiceDTO> listInvoicesByUser(Long userId);
}
