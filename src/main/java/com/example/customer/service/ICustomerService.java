package com.example.customer.service;

import com.example.customer.model.CustomerDTO;
import java.util.List;

public interface ICustomerService {
    List<CustomerDTO> getAllCustomers();
    CustomerDTO getCustomerById(Long id);
    CustomerDTO createCustomer(CustomerDTO customer);
    CustomerDTO updateCustomer(Long id, CustomerDTO customer);
    void deleteCustomer(Long id);
    
    /**
     * Search for customers by name
     * @param name The name to search for
     * @param exactMatch If true, search for exact matches; if false, search for partial matches
     * @return A list of customers matching the search criteria
     */
    List<CustomerDTO> searchCustomersByName(String name, boolean exactMatch);
}
