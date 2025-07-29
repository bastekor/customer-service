package com.example.customer.repository;

import com.example.customer.model.CustomerDTO;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class CustomerRepositoryImpl implements ICustomerRepository {
    @Override
    public List<CustomerDTO> findAll() {
        // Implementación base
        return null;
    }

    @Override
    public CustomerDTO findById(Long id) {
        // Implementación base
        return null;
    }

    @Override
    public CustomerDTO save(CustomerDTO customer) {
        // Implementación base
        return null;
    }

    @Override
    public CustomerDTO update(Long id, CustomerDTO customer) {
        // Implementación base
        return null;
    }

    @Override
    public void delete(Long id) {
        // Implementación base
    }
}
