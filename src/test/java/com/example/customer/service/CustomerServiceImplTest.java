package com.example.customer.service;

import com.example.customer.exception.CustomerException;
import com.example.customer.mapper.CustomerMapper;
import com.example.customer.model.Customer;
import com.example.customer.model.CustomerDTO;
import com.example.customer.repository.ICustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    private ICustomerRepository customerRepository;

    @Mock
    private CustomerMapper customerMapper;

    @InjectMocks
    private CustomerServiceImpl customerService;

    private Customer customer1;
    private Customer customer2;
    private CustomerDTO customerDTO1;
    private CustomerDTO customerDTO2;

    @BeforeEach
    void setUp() {
        customer1 = Customer.builder()
                .id(1L)
                .name("Juan Pérez")
                .email("juan@example.com")
                .build();

        customer2 = Customer.builder()
                .id(2L)
                .name("María García")
                .email("maria@example.com")
                .build();

        customerDTO1 = CustomerDTO.builder()
                .id(1L)
                .name("Juan Pérez")
                .email("juan@example.com")
                .build();

        customerDTO2 = CustomerDTO.builder()
                .id(2L)
                .name("María García")
                .email("maria@example.com")
                .build();
    }

    @Test
    void getAllCustomers_ShouldReturnAllCustomers() {
        // Given
        List<Customer> customers = Arrays.asList(customer1, customer2);
        when(customerRepository.findAll()).thenReturn(customers);
        when(customerMapper.toDto(customer1)).thenReturn(customerDTO1);
        when(customerMapper.toDto(customer2)).thenReturn(customerDTO2);

        // When
        List<CustomerDTO> result = customerService.getAllCustomers();

        // Then
        assertEquals(2, result.size());
        assertEquals(customerDTO1, result.get(0));
        assertEquals(customerDTO2, result.get(1));
        verify(customerRepository).findAll();
    }

    @Test
    void getCustomerById_ExistingId_ShouldReturnCustomer() {
        // Given
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer1));
        when(customerMapper.toDto(customer1)).thenReturn(customerDTO1);

        // When
        CustomerDTO result = customerService.getCustomerById(1L);

        // Then
        assertEquals(customerDTO1, result);
        verify(customerRepository).findById(1L);
    }

    @Test
    void getCustomerById_NonExistingId_ShouldThrowException() {
        // Given
        when(customerRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        CustomerException exception = assertThrows(CustomerException.class, 
                () -> customerService.getCustomerById(999L));
        
        assertEquals("Customer not found with id: 999", exception.getMessage());
        verify(customerRepository).findById(999L);
    }

    @Test
    void createCustomer_ValidCustomer_ShouldReturnCreatedCustomer() {
        // Given
        CustomerDTO newCustomerDTO = CustomerDTO.builder()
                .name("Nuevo Cliente")
                .email("nuevo@example.com")
                .build();
        
        Customer newCustomer = Customer.builder()
                .id(null)
                .name("Nuevo Cliente")
                .email("nuevo@example.com")
                .build();
        
        Customer savedCustomer = Customer.builder()
                .id(3L)
                .name("Nuevo Cliente")
                .email("nuevo@example.com")
                .build();
        
        CustomerDTO savedCustomerDTO = CustomerDTO.builder()
                .id(3L)
                .name("Nuevo Cliente")
                .email("nuevo@example.com")
                .build();

        when(customerRepository.existsByEmailIgnoreCase("nuevo@example.com")).thenReturn(false);
        when(customerMapper.toEntity(newCustomerDTO)).thenReturn(newCustomer);
        when(customerRepository.save(newCustomer)).thenReturn(savedCustomer);
        when(customerMapper.toDto(savedCustomer)).thenReturn(savedCustomerDTO);

        // When
        CustomerDTO result = customerService.createCustomer(newCustomerDTO);

        // Then
        assertEquals(savedCustomerDTO, result);
        verify(customerRepository).existsByEmailIgnoreCase("nuevo@example.com");
        verify(customerRepository).save(newCustomer);
    }

    @Test
    void createCustomer_DuplicateEmail_ShouldThrowException() {
        // Given
        CustomerDTO newCustomerDTO = CustomerDTO.builder()
                .name("Nuevo Cliente")
                .email("juan@example.com")
                .build();

        when(customerRepository.existsByEmailIgnoreCase("juan@example.com")).thenReturn(true);

        // When & Then
        CustomerException exception = assertThrows(CustomerException.class, 
                () -> customerService.createCustomer(newCustomerDTO));
        
        assertEquals("Email already exists: juan@example.com", exception.getMessage());
        verify(customerRepository).existsByEmailIgnoreCase("juan@example.com");
        verify(customerRepository, never()).save(any());
    }

    @Test
    void updateCustomer_ExistingId_ShouldReturnUpdatedCustomer() {
        // Given
        CustomerDTO updateDTO = CustomerDTO.builder()
                .name("Juan Pérez Actualizado")
                .email("juan.nuevo@example.com")
                .build();

        Customer updatedCustomer = Customer.builder()
                .id(1L)
                .name("Juan Pérez Actualizado")
                .email("juan.nuevo@example.com")
                .build();

        CustomerDTO updatedDTO = CustomerDTO.builder()
                .id(1L)
                .name("Juan Pérez Actualizado")
                .email("juan.nuevo@example.com")
                .build();

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer1));
        when(customerRepository.existsByEmailIgnoreCaseAndIdNot("juan.nuevo@example.com", 1L)).thenReturn(false);
        when(customerRepository.save(customer1)).thenReturn(updatedCustomer);
        when(customerMapper.toDto(updatedCustomer)).thenReturn(updatedDTO);

        // When
        CustomerDTO result = customerService.updateCustomer(1L, updateDTO);

        // Then
        assertEquals(updatedDTO, result);
        verify(customerRepository).findById(1L);
        verify(customerRepository).save(customer1);
        verify(customerMapper).updateCustomerFromDTO(updateDTO, customer1);
    }

    @Test
    void deleteCustomer_ExistingId_ShouldDeleteCustomer() {
        // Given
        when(customerRepository.existsById(1L)).thenReturn(true);

        // When
        customerService.deleteCustomer(1L);

        // Then
        verify(customerRepository).existsById(1L);
        verify(customerRepository).deleteById(1L);
    }

    @Test
    void deleteCustomer_NonExistingId_ShouldThrowException() {
        // Given
        when(customerRepository.existsById(999L)).thenReturn(false);

        // When & Then
        CustomerException exception = assertThrows(CustomerException.class, 
                () -> customerService.deleteCustomer(999L));
        
        assertEquals("Cannot delete. Customer not found with id: 999", exception.getMessage());
        verify(customerRepository).existsById(999L);
        verify(customerRepository, never()).deleteById(any());
    }

    @Test
    void getAllCustomersPaginated_ShouldReturnPagedCustomers() {
        // Given
        Pageable pageable = PageRequest.of(0, 10);
        List<Customer> customers = Arrays.asList(customer1, customer2);
        Page<Customer> customerPage = new PageImpl<>(customers, pageable, 2);
        
        when(customerRepository.findAll(pageable)).thenReturn(customerPage);
        when(customerMapper.toDto(customer1)).thenReturn(customerDTO1);
        when(customerMapper.toDto(customer2)).thenReturn(customerDTO2);

        // When
        var result = customerService.getAllCustomersPaginated(pageable);

        // Then
        assertNotNull(result);
        assertEquals(2, result.getContent().size());
        assertEquals(0, result.getPageNumber());
        assertEquals(10, result.getPageSize());
        assertEquals(2, result.getTotalElements());
        assertEquals(1, result.getTotalPages());
        verify(customerRepository).findAll(pageable);
    }

    @Test
    void searchCustomersByName_ExactMatch_ShouldReturnMatchingCustomers() {
        // Given
        List<Customer> customers = Arrays.asList(customer1);
        when(customerRepository.findByNameIgnoreCase("Juan Pérez")).thenReturn(customers);
        when(customerMapper.toDto(customer1)).thenReturn(customerDTO1);

        // When
        List<CustomerDTO> result = customerService.searchCustomersByName("Juan Pérez", true);

        // Then
        assertEquals(1, result.size());
        assertEquals(customerDTO1, result.get(0));
        verify(customerRepository).findByNameIgnoreCase("Juan Pérez");
    }

    @Test
    void searchCustomersByName_PartialMatch_ShouldReturnMatchingCustomers() {
        // Given
        List<Customer> customers = Arrays.asList(customer1, customer2);
        when(customerRepository.findByNameContainingIgnoreCase("Jua")).thenReturn(Arrays.asList(customer1));
        when(customerMapper.toDto(customer1)).thenReturn(customerDTO1);

        // When
        List<CustomerDTO> result = customerService.searchCustomersByName("Jua", false);

        // Then
        assertEquals(1, result.size());
        assertEquals(customerDTO1, result.get(0));
        verify(customerRepository).findByNameContainingIgnoreCase("Jua");
    }

    @Test
    void searchCustomersByName_EmptyName_ShouldThrowException() {
        // When & Then
        CustomerException exception = assertThrows(CustomerException.class, 
                () -> customerService.searchCustomersByName("", false));
        
        assertEquals("Search name cannot be null or empty", exception.getMessage());
    }

    @Test
    void searchCustomersByName_NullName_ShouldThrowException() {
        // When & Then
        CustomerException exception = assertThrows(CustomerException.class, 
                () -> customerService.searchCustomersByName(null, false));
        
        assertEquals("Search name cannot be null or empty", exception.getMessage());
    }
}