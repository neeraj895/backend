package com.billgeneration.bill_generation.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.billgeneration.bill_generation.entity.Customer;
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
