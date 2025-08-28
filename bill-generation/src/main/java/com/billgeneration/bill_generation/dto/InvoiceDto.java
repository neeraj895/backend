package com.billgeneration.bill_generation.dto;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class InvoiceDto {
    private Long invoiceId;
    private Long customerId;
    private String invoiceNumber;
    private Date invoiceDate;
    private Date dueDate;
    private BigDecimal totalAmount;
    private String status;
    private List<ItemDto> items;

    // No-argument constructor
    public InvoiceDto() {
    }

    // Constructor with all fields
    public InvoiceDto(Long invoiceId, Long customerId, String invoiceNumber, Date invoiceDate, Date dueDate, BigDecimal totalAmount, String status, List<ItemDto> items) {
        this.invoiceId = invoiceId;
        this.customerId = customerId;
        this.invoiceNumber = invoiceNumber;
        this.invoiceDate = invoiceDate;
        this.dueDate = dueDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.items = items;
    }

    // Getters and Setters
    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public Date getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(Date invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ItemDto> getItems() {
        return items;
    }

    public void setItems(List<ItemDto> items) {
        this.items = items;
    }
}