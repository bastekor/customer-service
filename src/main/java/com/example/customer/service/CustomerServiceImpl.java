package com.example.customer.service;

import com.example.customer.exception.CustomerException;
import com.example.customer.mapper.CustomerMapper;
import com.example.customer.model.Customer;
import com.example.customer.model.CustomerDTO;
import com.example.customer.repository.ICustomerRepository;
import lombok.AllArgsConstructor;
import mx.bastekor.flowweaver.annotation.AuditTrail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements ICustomerService {
    
    private final ICustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final CustomerServiceImpl2 customerServiceImpl2;

//    @Autowired
//    public CustomerServiceImpl(ICustomerRepository customerRepository, CustomerMapper customerMapper) {
//        this.customerRepository = customerRepository;
//        this.customerMapper = customerMapper;
//    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerDTO getCustomerById(Long id) {
        return customerRepository.findById(id)
                .map(customerMapper::toDto)
                .orElseThrow(() -> new CustomerException("Customer not found with id: " + id));
    }

    @Override
    @AuditTrail(flowCode = "CREATE_CUSTOMER", operationCode = "CREAR_CLIENTE_1", defaultDescription = "Creando un nuevo cliente A")
    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        return customerServiceImpl2.createCustomer(customerDTO);
    }

    @Override
    public CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO) {
        return customerRepository.findById(id)
                .map(existingCustomer -> {
                    customerMapper.updateCustomerFromDTO(customerDTO, existingCustomer);
                    Customer updatedCustomer = customerRepository.save(existingCustomer);
                    return customerMapper.toDto(updatedCustomer);
                })
                .orElseThrow(() -> new CustomerException("Cannot update. Customer not found with id: " + id));
    }

    @Override
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new CustomerException("Cannot delete. Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }
    
    @Override
    public List<CustomerDTO> searchCustomersByName(String name, boolean exactMatch) {
        if (name == null || name.trim().isEmpty()) {
            throw new CustomerException("Search name cannot be null or empty");
        }
        
        List<Customer> customers;
        if (exactMatch) {
            customers = customerRepository.findByNameIgnoreCase(name);
        } else {
            customers = customerRepository.findByNameContainingIgnoreCase(name);
        }
        
        return customers.stream()
                .map(customerMapper::toDto)
                .collect(Collectors.toList());
    }
}