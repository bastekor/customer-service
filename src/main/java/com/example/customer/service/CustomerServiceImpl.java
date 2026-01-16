package com.example.customer.service;

import com.example.customer.exception.CustomerException;
import com.example.customer.mapper.CustomerMapper;
import com.example.customer.model.Customer;
import com.example.customer.model.CustomerDTO;
import com.example.customer.model.PagedResponse;
import com.example.customer.repository.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements ICustomerService {
    
    private final ICustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Autowired
    public CustomerServiceImpl(ICustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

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
    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        // Check if email already exists
        if (customerRepository.existsByEmailIgnoreCase(customerDTO.getEmail())) {
            throw new CustomerException("Email already exists: " + customerDTO.getEmail());
        }
        
        Customer customer = customerMapper.toEntity(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return customerMapper.toDto(savedCustomer);
    }

@Override
    public CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO) {
        return customerRepository.findById(id)
                .map(existingCustomer -> {
                    // Check if email already exists for another customer
                    if (!existingCustomer.getEmail().equalsIgnoreCase(customerDTO.getEmail()) &&
                        customerRepository.existsByEmailIgnoreCaseAndIdNot(customerDTO.getEmail(), id)) {
                        throw new CustomerException("Email already exists: " + customerDTO.getEmail());
                    }
                    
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
    
    @Override
    public PagedResponse<CustomerDTO> getAllCustomersPaginated(Pageable pageable) {
        Page<Customer> page = customerRepository.findAll(pageable);
        Page<CustomerDTO> dtoPage = page.map(customerMapper::toDto);
        return PagedResponse.from(dtoPage);
    }
    
    @Override
    public PagedResponse<CustomerDTO> searchCustomersByNamePaginated(String name, boolean exactMatch, Pageable pageable) {
        if (name == null || name.trim().isEmpty()) {
            throw new CustomerException("Search name cannot be null or empty");
        }
        
        Page<Customer> page = exactMatch 
            ? customerRepository.findByNameIgnoreCase(name, pageable)
            : customerRepository.findByNameContainingIgnoreCase(name, pageable);
            
        Page<CustomerDTO> dtoPage = page.map(customerMapper::toDto);
        return PagedResponse.from(dtoPage);
    }
}