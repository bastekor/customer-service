package com.example.customer.controller;

import java.util.List;

import jakarta.validation.Valid;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.customer.model.CustomerDTO;
import com.example.customer.model.PagedResponse;
import com.example.customer.service.ICustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Controlador REST para operaciones sobre clientes.
 * Expone endpoints para CRUD de clientes.
 */
@Slf4j
@RestController
@Tag(name = "Clientes", description = "Operaciones CRUD sobre clientes")
public class CustomerController {
    
    @Autowired
    private ICustomerService customerService;

/**
     * Obtiene todos los clientes registrados.
     * 
     * @return Lista de todos los clientes
     */
    @Operation(summary = "Obtener todos los clientes", description = "Devuelve una lista de todos los clientes registrados.")
    @GetMapping("/customers")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
        List<CustomerDTO> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }
    
    /**
     * Obtiene todos los clientes registrados con paginación.
     * 
     * @param adm El encabezado de administración
     * @param page Número de página (base 0, default 0)
     * @param size Tamaño de página (default 10)
     * @param sort Campo de ordenamiento (default id)
     * @param direction Dirección de ordenamiento (asc/desc, default asc)
     * @return Respuesta paginada de clientes
     */
    @Operation(summary = "Obtener todos los clientes paginados", description = "Devuelve una lista paginada de todos los clientes registrados.")
    @GetMapping("/customers/paginated")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<PagedResponse<CustomerDTO>> getAllCustomersPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        PagedResponse<CustomerDTO> response = customerService.getAllCustomersPaginated(pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Obtiene un cliente por su ID.
     * 
     * @param adm El encabezado de administración
     * @param id El ID del cliente a obtener
     * @return El cliente correspondiente al ID proporcionado
     */
@Operation(summary = "Obtener cliente por ID", description = "Devuelve los detalles de un cliente específico basado en su ID.")
    @GetMapping("/customers/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable Long id) {
        CustomerDTO customer = customerService.getCustomerById(id);
        return ResponseEntity.ok(customer);
    }

/**
     * Crea un nuevo cliente.
     * 
     * @param customer Los detalles del cliente a crear
     * @return El cliente creado con su ID asignado
     */
    @Operation(summary = "Crear nuevo cliente", description = "Registra un nuevo cliente en el sistema.")
    @PostMapping("/customers")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CustomerDTO> createCustomer(@Valid @RequestBody CustomerDTO customer) {
        CustomerDTO createdCustomer = customerService.createCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCustomer);
    }

    /**
     * Actualiza un cliente existente.
     * 
     * @param id El ID del cliente a actualizar
     * @param customer Los nuevos detalles del cliente
     * @return El cliente actualizado
     */
    @Operation(summary = "Actualizar cliente", description = "Actualiza la información de un cliente existente.")
    @PutMapping("/customers/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CustomerDTO> updateCustomer(@PathVariable Long id, @Valid @RequestBody CustomerDTO customer) {
        CustomerDTO updatedCustomer = customerService.updateCustomer(id, customer);
        return ResponseEntity.ok(updatedCustomer);
    }

    /**
     * Elimina un cliente.
     * 
     * @param id El ID del cliente a eliminar
     */
    @Operation(summary = "Eliminar cliente", description = "Elimina un cliente del sistema basado en su ID.")
    @DeleteMapping("/customers/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
    
/**
     * Busca clientes por nombre.
     * 
     * @param adm El encabezado de administración
     * @param name El nombre del cliente a buscar
     * @param exactMatch Indica si la búsqueda debe ser por coincidencia exacta
     * @return Lista de clientes que coinciden con el criterio de búsqueda
     */
    @Operation(summary = "Buscar clientes por nombre", description = "Devuelve una lista de clientes que coinciden con el nombre proporcionado.")
    @GetMapping("/customers/search")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<CustomerDTO>> searchCustomersByName(
            @RequestParam(name = "name") String name,
            @RequestParam(name = "exactMatch", required = false, defaultValue = "false") boolean exactMatch) {
        
        List<CustomerDTO> customers = customerService.searchCustomersByName(name, exactMatch);
        return ResponseEntity.ok(customers);
    }
    
    /**
     * Busca clientes por nombre con paginación.
     * 
     * @param adm El encabezado de administración
     * @param name El nombre del cliente a buscar
     * @param exactMatch Indica si la búsqueda debe ser por coincidencia exacta
     * @param page Número de página (base 0, default 0)
     * @param size Tamaño de página (default 10)
     * @param sort Campo de ordenamiento (default id)
     * @param direction Dirección de ordenamiento (asc/desc, default asc)
     * @return Respuesta paginada de clientes que coinciden con el criterio de búsqueda
     */
    @Operation(summary = "Buscar clientes por nombre paginado", description = "Devuelve una lista paginada de clientes que coinciden con el nombre proporcionado.")
    @GetMapping("/customers/search/paginated")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<PagedResponse<CustomerDTO>> searchCustomersByNamePaginated(
            @RequestParam(name = "name") String name,
            @RequestParam(name = "exactMatch", required = false, defaultValue = "false") boolean exactMatch,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        PagedResponse<CustomerDTO> response = customerService.searchCustomersByNamePaginated(name, exactMatch, pageable);
        return ResponseEntity.ok(response);
    }
}