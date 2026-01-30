package com.example.customer.service;

import com.example.customer.exception.CustomerException;
import com.example.customer.mapper.CustomerMapper;
import com.example.customer.model.Customer;
import com.example.customer.model.CustomerDTO;
import com.example.customer.repository.ICustomerRepository;
import mx.bastekor.flowweaver.annotation.AuditTrail;
import mx.bastekor.flowweaver.annotation.DataParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl2 {

    private final ICustomerRepository customerRepository;
    private final CustomerMapper customerMapper;


    public CustomerServiceImpl2(ICustomerRepository customerRepository,
                                CustomerMapper customerMapper,
                                @Qualifier("thMethod") TaskExecutor taskExecutor) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Autowired
    public CustomerServiceImpl2(ICustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @AuditTrail(flowCode = "LINK_001")
    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        Customer customer = customerMapper.toEntity(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return customerMapper.toDto(savedCustomer);
    }

    @Async
    @AuditTrail(
            groupCode = "AAA_AAA_AAA",
            flowCode = "LINK_001",
            operationCode = "CCC_CCC_CCC",
            description = "DDD_DDD_DDD",
            defaultDescription = "EEE_EEE_EEE",
            value = "EEE_EEE_EEE",
            defaultValue = "FFF_FFF_FFF",
            exception = "GGG_GGG_GGG_GGG",
            defaultException = "HHH_HHH_HHH_HHH",
            dataIn = {
                    @DataParam(key = "aaa", value = "bbb", defaultValue = "ccc"),
                    @DataParam(key = "ddd", value = "eee", defaultValue = "fff")
            },
            dataOut = {
                    @DataParam(key = "aaa", value = "bbb", defaultValue = "ccc"),
                    @DataParam(key = "ddd", value = "eee", defaultValue = "fff")
            },
            dataInOut = {
                    @DataParam(key = "aaa", value = "bbb", defaultValue = "ccc"),
                    @DataParam(key = "ddd", value = "eee", defaultValue = "fff")
            }
    )
    public void venderProducto() {
        throw new CustomerException("No se puede vender un producto");
    }

    @Async
    @AuditTrail(flowCode = "LINK_001", operationCode = "COMPRAR_PRODUCTO", defaultDescription = "Comprar productos a granel")
    public void comprarProducto() {

    }

    @Async
    @AuditTrail(flowCode = "LINK_001", operationCode = "ACTUALIZAR_STOCK", defaultDescription = "Siempre mantener actualizado")
    public void actualizarStock() {

    }

    @Async
    @AuditTrail(
            flowCode = "LINK_001",
            operationCode = "GENERAR_GANANCIA",
            defaultDescription = "$$$ miles papá",
            dataIn = {
                    @DataParam(key = "primerPropina", value = "0.5", defaultValue = "10.0"),
                    @DataParam(key = "segundaPropina", value = "10.0", defaultValue = "20.0"),
                    @DataParam(key = "tercerPropina", value = "15.0", defaultValue = "30.0")
            }
    )
    public void generarGanancias() {

    }
}