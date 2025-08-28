package com.billgeneration.bill_generation.service;

import com.billgeneration.bill_generation.dto.InvoiceDto;
import java.util.List;

public interface InvoiceService {
    InvoiceDto createInvoice(InvoiceDto invoiceDto);
    List<InvoiceDto> getAllInvoices();
    InvoiceDto getInvoiceById(Long invoiceId);
    void deleteInvoice(Long invoiceId);
    InvoiceDto updateInvoice(Long invoiceId, InvoiceDto invoiceDto); // <-- Add this line
}
