package com.example.customer.repository;

import com.example.customer.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICustomerRepository extends JpaRepository<Customer, Long> {

    // Find customers by name containing the search string (case-insensitive)
    List<Customer> findByNameContainingIgnoreCase(String name);

    // Find customers by exact name match (case-insensitive)
    List<Customer> findByNameIgnoreCase(String name);

    // Find customers by name containing the search string (case-insensitive) - Paginated
    Page<Customer> findByNameContainingIgnoreCase(String name, Pageable pageable);

    // Find customers by exact name match (case-insensitive) - Paginated
    Page<Customer> findByNameIgnoreCase(String name, Pageable pageable);

    // Check if email already exists (excluding current customer for updates)
    boolean existsByEmailIgnoreCase(String email);

    // Find customer by email (case-insensitive)
    Optional<Customer> findByEmailIgnoreCase(String email);

    // Check if email exists for another customer (for updates)
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
}