package com.example.customer.repository;

import com.example.customer.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICustomerRepository extends JpaRepository<Customer, Long> {

    // Find customers by name containing the search string (case-insensitive)
    List<Customer> findByNameContainingIgnoreCase(String name);

    // Find customers by exact name match (case-insensitive)
    List<Customer> findByNameIgnoreCase(String name);
}