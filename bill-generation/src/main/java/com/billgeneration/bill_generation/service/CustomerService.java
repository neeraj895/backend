package com.billgeneration.bill_generation.service;

//package com.billgeneration.bill_generation.service;

import java.util.List;
import com.billgeneration.bill_generation.dto.CustomerDto;

public interface CustomerService {
    CustomerDto createCustomer(CustomerDto customerDto);

    CustomerDto getCustomerById(Long customerId);

    List<CustomerDto> getAllCustomers();

    CustomerDto updateCustomer(Long customerId, CustomerDto customerDto);

    void deleteCustomer(Long customerId);
}
