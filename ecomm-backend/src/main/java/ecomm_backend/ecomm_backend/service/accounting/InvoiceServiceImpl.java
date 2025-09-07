package ecomm_backend.ecomm_backend.service.accounting;

import ecomm_backend.ecomm_backend.dto.accounting.InvoiceDTO;
import ecomm_backend.ecomm_backend.entity.accounting.Invoice;
import ecomm_backend.ecomm_backend.mapper.InvoiceMapper;
import ecomm_backend.ecomm_backend.repository.accounting.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * InvoiceServiceImpl
 * Minimal implementation to keep controllers compiling.
 * TODO: Replace placeholders with real Order→Invoice generation and PDF rendering.
 */
@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;

    @Override
    public InvoiceDTO generateInvoice(Long orderId) {
        // TEMP: We don't have the Order module yet.
        // For now, try to load an Invoice by id == orderId (placeholder).
        // Replace with: create/find by orderId once Order module is ready.
        return invoiceRepository.findById(orderId)
                .map(InvoiceMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Invoice not found for orderId=" + orderId));
    }

    @Override
    public byte[] generateInvoicePdf(Long orderId) {
        // TODO: Implement PDF generation (e.g., OpenPDF, iText, Flying Saucer)
        return new byte[0];
    }

    @Override
    public InvoiceDTO getInvoiceById(Long invoiceId) {
        return invoiceRepository.findById(invoiceId)
                .map(InvoiceMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Invoice not found id=" + invoiceId));
    }

    @Override
    public List<InvoiceDTO> listInvoicesByUser(Long userId) {
        // TODO: Add a repository method to find by user once relation exists.
        return invoiceRepository.findAll().stream()
                .map(InvoiceMapper::toDto)
                .collect(Collectors.toList());
    }
}

