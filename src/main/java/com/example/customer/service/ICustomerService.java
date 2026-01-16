package com.example.customer.service;

import com.example.customer.model.CustomerDTO;
import com.example.customer.model.PagedResponse;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ICustomerService {
    List<CustomerDTO> getAllCustomers();
    PagedResponse<CustomerDTO> getAllCustomersPaginated(Pageable pageable);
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
    
    /**
     * Search for customers by name with pagination
     * @param name The name to search for
     * @param exactMatch If true, search for exact matches; if false, search for partial matches
     * @param pageable Pagination and sorting information
     * @return A paginated response of customers matching the search criteria
     */
    PagedResponse<CustomerDTO> searchCustomersByNamePaginated(String name, boolean exactMatch, Pageable pageable);
}
