package com.example.customer.service;

import com.example.customer.model.CustomerDTO;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerServiceImpl implements ICustomerService {
    @Override
    public List<CustomerDTO> getAllCustomers() {
        // Implementación base
        return null;
    }

    @Override
    public CustomerDTO getCustomerById(Long id) {
        // Implementación base
        return null;
    }

    @Override
    public CustomerDTO createCustomer(CustomerDTO customer) {
        // Implementación base
        return null;
    }

    @Override
    public CustomerDTO updateCustomer(Long id, CustomerDTO customer) {
        // Implementación base
        return null;
    }

    @Override
    public void deleteCustomer(Long id) {
        // Implementación base
    }
}
