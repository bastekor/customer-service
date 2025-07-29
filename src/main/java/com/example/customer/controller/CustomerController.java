package com.example.customer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.customer.model.CustomerDTO;
import com.example.customer.service.ICustomerService;

@RestController
public class CustomerController {

    private Long numberId = 1L;

    @Autowired
    private ICustomerService customerService;

    // Obtener todos los clientes
    @GetMapping("/customers")
    public List<CustomerDTO> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // Obtener un cliente por ID
    @GetMapping("/customers/{id}")
    public CustomerDTO getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    // Crear un nuevo cliente
    @PostMapping("/customers")
    public CustomerDTO createCustomer(@RequestBody CustomerDTO customer) {
        customer.setId(numberId);
        numberId++;
        return customerService.createCustomer(customer);
    }

    // Actualizar un cliente existente
    @PutMapping("/customers/{id}")
    public CustomerDTO updateCustomer(@PathVariable Long id, @RequestBody CustomerDTO customer) {
        return customerService.updateCustomer(id, customer);
    }

    // Eliminar un cliente
    @DeleteMapping("/customers/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
    }
}
