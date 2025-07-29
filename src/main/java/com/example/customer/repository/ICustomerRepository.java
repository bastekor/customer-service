package com.example.customer.repository;

import com.example.customer.model.CustomerDTO;
import java.util.List;

public interface ICustomerRepository {
    List<CustomerDTO> findAll();
    CustomerDTO findById(Long id);
    CustomerDTO save(CustomerDTO customer);
    CustomerDTO update(Long id, CustomerDTO customer);
    void delete(Long id);
}
