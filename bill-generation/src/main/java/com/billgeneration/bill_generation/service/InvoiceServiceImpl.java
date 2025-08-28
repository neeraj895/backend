package com.billgeneration.bill_generation.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.billgeneration.bill_generation.dao.CustomerRepository;
import com.billgeneration.bill_generation.dao.InvoiceRepository;
import com.billgeneration.bill_generation.dao.ItemRepository;
import com.billgeneration.bill_generation.dto.InvoiceDto;
import com.billgeneration.bill_generation.dto.ItemDto;
import com.billgeneration.bill_generation.entity.Customer;
import com.billgeneration.bill_generation.entity.Invoice;
import com.billgeneration.bill_generation.entity.Item;
import com.billgeneration.bill_generation.exception.ResourceNotFoundException;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;
    @Autowired
    private ItemRepository itemRepository;
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    @Transactional
    public InvoiceDto createInvoice(InvoiceDto invoiceDto) {
        // Find the customer or throw an exception
        Customer customer = customerRepository.findById(invoiceDto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + invoiceDto.getCustomerId()));

        // Create and map the main Invoice entity
        Invoice invoice = new Invoice();
        invoice.setCustomer(customer);
        invoice.setInvoiceNumber(invoiceDto.getInvoiceNumber());
        invoice.setInvoiceDate(invoiceDto.getInvoiceDate());
        invoice.setDueDate(invoiceDto.getDueDate());
        invoice.setStatus(invoiceDto.getStatus() != null ? invoiceDto.getStatus() : "DRAFT");

        // Map ItemDtos to Item entities and calculate totals
        List<Item> items = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (ItemDto itemDto : invoiceDto.getItems()) {
            Item item = new Item();
            item.setDescription(itemDto.getDescription());
            item.setQuantity(itemDto.getQuantity());
            item.setUnitPrice(itemDto.getUnitPrice());
            
            BigDecimal lineTotal = itemDto.getUnitPrice().multiply(new BigDecimal(itemDto.getQuantity()));
            item.setLineTotal(lineTotal);
            totalAmount = totalAmount.add(lineTotal);
            
            item.setInvoice(invoice); // Link item to the invoice
            items.add(item);
        }
        
        invoice.setTotalAmount(totalAmount);
        invoice.setItems(items);

        // Save the invoice. Thanks to CascadeType.ALL, items will be saved too.
        Invoice savedInvoice = invoiceRepository.save(invoice);
        
        return mapToDto(savedInvoice);
    }

    // Helper method to map Invoice entity to InvoiceDto
    private InvoiceDto mapToDto(Invoice invoice) {
        List<ItemDto> itemDtos = invoice.getItems().stream().map(item -> new ItemDto(
                item.getItemId(),
                item.getDescription(),
                item.getQuantity(),
                item.getUnitPrice(),
                item.getLineTotal()
        )).collect(Collectors.toList());

        return new InvoiceDto(
                invoice.getInvoiceId(),
                invoice.getCustomer().getCustomerId(),
                invoice.getInvoiceNumber(),
                invoice.getInvoiceDate(),
                invoice.getDueDate(),
                invoice.getTotalAmount(),
                invoice.getStatus(),
                itemDtos
        );
    }

    @Override
    public List<InvoiceDto> getAllInvoices() {
        List<Invoice> invoices = invoiceRepository.findAll();
        return invoices.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public InvoiceDto getInvoiceById(Long invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + invoiceId));
        return mapToDto(invoice);
    }

    @Override
    public void deleteInvoice(Long invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + invoiceId));
        invoiceRepository.delete(invoice);
    }
    
    @Override
    @Transactional
    public InvoiceDto updateInvoice(Long invoiceId, InvoiceDto invoiceDto) {
        // 1. Find the existing invoice or throw an exception
        Invoice existingInvoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + invoiceId));

        // 2. Update the invoice header details (Customer cannot be changed)
        existingInvoice.setInvoiceNumber(invoiceDto.getInvoiceNumber());
        existingInvoice.setInvoiceDate(invoiceDto.getInvoiceDate());
        existingInvoice.setDueDate(invoiceDto.getDueDate());
        existingInvoice.setStatus(invoiceDto.getStatus());

        // 3. Clear the old items
        itemRepository.deleteAll(existingInvoice.getItems());
        existingInvoice.getItems().clear();

        // 4. Add the new/updated items and recalculate the total
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (ItemDto itemDto : invoiceDto.getItems()) {
            Item item = new Item();
            item.setDescription(itemDto.getDescription());
            item.setQuantity(itemDto.getQuantity());
            item.setUnitPrice(itemDto.getUnitPrice());
            
            BigDecimal lineTotal = itemDto.getUnitPrice().multiply(new BigDecimal(itemDto.getQuantity()));
            item.setLineTotal(lineTotal);
            totalAmount = totalAmount.add(lineTotal);
            
            item.setInvoice(existingInvoice); // Link item back to the invoice
            existingInvoice.getItems().add(item);
        }
        existingInvoice.setTotalAmount(totalAmount);

        // 5. Save the updated invoice
        Invoice updatedInvoice = invoiceRepository.save(existingInvoice);
        
        return mapToDto(updatedInvoice);
    }
}