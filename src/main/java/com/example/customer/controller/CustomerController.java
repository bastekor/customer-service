package com.example.customer.controller;

import com.example.customer.model.CustomerDTO;
import com.example.customer.service.ICustomerService;
import com.example.customer.service.TestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mx.bastekor.flowweaver.annotation.BusinessLog;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST para operaciones sobre clientes.
 * Expone endpoints para CRUD de clientes.
 */
@Slf4j
@RestController
@AllArgsConstructor
@Tag(name = "Clientes", description = "Operaciones CRUD sobre clientes")
public class CustomerController {

    private final ICustomerService customerService;

    private final TestService testService;

    /**
     * Obtiene todos los clientes registrados.
     *
     * @param adm El encabezado de administración
     * @return Lista de todos los clientes
     */
    @Operation(summary = "Obtener todos los clientes", description = "Devuelve una lista de todos los clientes registrados.")
    @GetMapping("/customers")
    public List<CustomerDTO> getAllCustomers(@RequestHeader(name = "x-Bastokor-Adm") String adm) {
        return customerService.getAllCustomers();
    }

    /**
     * Obtiene un cliente por su ID.
     *
     * @param adm El encabezado de administración
     * @param id  El ID del cliente a obtener
     * @return El cliente correspondiente al ID proporcionado
     */
    @Operation(summary = "Obtener cliente por ID", description = "Devuelve los detalles de un cliente específico basado en su ID.")
    @GetMapping("/customers/{id}")
    public CustomerDTO getCustomerById(@RequestHeader(name = "x-Bastokor-Adm") String adm,
                                       @PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    /**
     * Crea un nuevo cliente.
     *
     * @param adm      El encabezado de administración
     * @param customer Los detalles del cliente a crear
     * @return El cliente creado con su ID asignado
     */
    @BusinessLog(operationCode = "CREATE_CUSTOMER", defaultDescription = "Creando un nuevo cliente B")
    @Operation(summary = "Crear nuevo cliente", description = "Registra un nuevo cliente en el sistema.")
    @PostMapping("/customers")
    public CustomerDTO createCustomer(@RequestHeader(name = "x-Bastokor-Adm") String adm,
                                      @Valid @RequestBody CustomerDTO customer) {
        log.info("Creando cliente: {}", customer);
        log.debug("Creando cliente: {}", customer);

        return customerService.createCustomer(customer);
    }

    /**
     * Actualiza un cliente existente.
     *
     * @param adm      El encabezado de administración
     * @param id       El ID del cliente a actualizar
     * @param customer Los nuevos detalles del cliente
     * @return El cliente actualizado
     */
    @Operation(summary = "Actualizar cliente", description = "Actualiza la información de un cliente existente.")
    @PutMapping("/customers/{id}")
    public CustomerDTO updateCustomer(@RequestHeader(name = "x-Bastokor-Adm") String adm,
                                      @PathVariable Long id, @Valid @RequestBody CustomerDTO customer) {
        return customerService.updateCustomer(id, customer);
    }

    /**
     * Elimina un cliente.
     *
     * @param adm El encabezado de administración
     * @param id  El ID del cliente a eliminar
     */
    @Operation(summary = "Eliminar cliente", description = "Elimina un cliente del sistema basado en su ID.")
    @DeleteMapping("/customers/{id}")
    public void deleteCustomer(@RequestHeader(name = "x-Bastokor-Adm") String adm,
                               @PathVariable Long id) {
        customerService.deleteCustomer(id);
    }

    /**
     * Busca clientes por nombre.
     *
     * @param adm        El encabezado de administración
     * @param name       El nombre del cliente a buscar
     * @param exactMatch Indica si la búsqueda debe ser por coincidencia exacta
     * @return Lista de clientes que coinciden con el criterio de búsqueda
     */
    @Operation(summary = "Buscar clientes por nombre", description = "Devuelve una lista de clientes que coinciden con el nombre proporcionado.")
    @GetMapping("/customers/search")
    public List<CustomerDTO> searchCustomersByName(
            @RequestHeader(name = "x-Bastokor-Adm") String adm,
            @RequestParam(name = "name") String name,
            @RequestParam(name = "exactMatch", required = false, defaultValue = "false") boolean exactMatch) {

        return customerService.searchCustomersByName(name, exactMatch);
    }

    @GetMapping("/customers/test")
    public String test() throws InterruptedException {
        testService.tareaAsincrona1();
        testService.tareaAsincrona2();
        testService.tareaAsincrona3();
        testService.tareaAsincrona4();
        testService.tareaAsincrona5();
        return "Terminado";
    }

    @GetMapping("/customers/test2")
    public String test2() {
        testService.tareaAsincronaTest2("Hola perra", List.of(
                new CustomerDTO(1L, "LUIS", "luis@email.com"),
                new CustomerDTO(2L, "ERIK", "erik@email.com")
                )
        );
        return "Terminado-2";
    }
}