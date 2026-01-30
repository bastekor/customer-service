package com.example.customer.service;

import com.example.customer.model.CustomerDTO;
import lombok.extern.slf4j.Slf4j;
import mx.bastekor.flowweaver.annotation.BusinessLog;
import mx.bastekor.flowweaver.annotation.DataParam;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class TestService {

    private final CustomerServiceImpl2 customerServiceImpl2;
    private final CustomerServiceImpl3 customerServiceImpl3;

    public TestService(CustomerServiceImpl2 customerServiceImpl2, CustomerServiceImpl3 customerServiceImpl3,
                       @Qualifier("thMethod") TaskExecutor taskExecutor) {
        this.customerServiceImpl2 = customerServiceImpl2;
        this.customerServiceImpl3 = customerServiceImpl3;
    }

    @Async("thMethod")
    @BusinessLog(operationCode = "LINK_001")
    public void tareaAsincrona1() throws InterruptedException {

        // En asincrono
        customerServiceImpl2.venderProducto();
        customerServiceImpl2.comprarProducto();
        customerServiceImpl2.actualizarStock();
        customerServiceImpl2.generarGanancias();

        Thread.sleep(2000); // Simula trabajo de 2 segundos
        System.out.println("✅ Tarea Asíncrona 1 completada por el hilo: " + Thread.currentThread().getName());
    }

    @Async("thMethod")
    @BusinessLog(
            groupCode = "AAA_AAA_AAA",
            operationCode = "BBB_BBB_BBB",
            description = "CCC_CCC_CCC",
            defaultDescription = "DDD_DDD_DDD",
            value = "EEE_EEE_EEE",
            defaultValue = "FFF_FFF_FFF",
            exception = "GG_GGG_GGG",
            defaultException = "HH_HHH_HHH",
            dataOut = {
                    @DataParam(key = "aaa", value = "bbb", defaultValue = "ccc"),
                    @DataParam(key = "ddd", value = "eee", defaultValue = "fff")
            }
    )
    public void tareaAsincrona2() throws InterruptedException {

        // En asincrono
        customerServiceImpl2.venderProducto();
        customerServiceImpl2.comprarProducto();
        customerServiceImpl2.actualizarStock();
        customerServiceImpl2.generarGanancias();

        Thread.sleep(1500); // Simula trabajo de 1.5 segundos
        System.out.println("✅ Tarea Asíncrona 2 completada por el hilo: " + Thread.currentThread().getName());
    }

    @Async("thMethod")
    @BusinessLog(operationCode = "YYY_YYY_YYY")
    public void tareaAsincrona3() throws InterruptedException {

        // En asincrono
        customerServiceImpl2.venderProducto();
        customerServiceImpl2.comprarProducto();
        customerServiceImpl2.actualizarStock();
        customerServiceImpl2.generarGanancias();

        Thread.sleep(1000); // Simula trabajo de 1 segundo
        System.out.println("✅ Tarea Asíncrona 3 completada por el hilo: " + Thread.currentThread().getName());
    }

    @Async("thMethod")
    @BusinessLog(operationCode = "XXX_XXX_XXX")
    public void tareaAsincrona4() throws InterruptedException {

        // En asincrono
        customerServiceImpl2.venderProducto();
        customerServiceImpl2.comprarProducto();
        customerServiceImpl2.actualizarStock();
        customerServiceImpl2.generarGanancias();

        Thread.sleep(2500); // Simula trabajo de 2.5 segundos
        System.out.println("✅ Tarea Asíncrona 4 completada por el hilo: " + Thread.currentThread().getName());
    }

    @BusinessLog
    @Async("thMethod")
    public void tareaAsincrona5() throws InterruptedException {

        // En asincrono
        customerServiceImpl2.venderProducto();
        customerServiceImpl2.comprarProducto();
        customerServiceImpl2.actualizarStock();
        customerServiceImpl2.generarGanancias();

        Thread.sleep(500); // Simula trabajo de 0.5 segundos
        System.out.println("✅ Tarea Asíncrona 5 completada por el hilo: " + Thread.currentThread().getName());
    }

    @Async("thMethod")
    @BusinessLog(groupCode = "PRUEBAS_DE_PRUEBAS", operationCode = "TEST_2")
    public void tareaAsincronaTest2(final String param1, final List<CustomerDTO> customers) {
        // En asincrono
        customerServiceImpl3.createCustomer(customers.get(0));
        customerServiceImpl3.venderProducto(param1);
        customerServiceImpl3.comprarProducto(customers);
        customerServiceImpl3.actualizarStock(param1, customers);
        customerServiceImpl3.generarGanancias(param1, customers);
    }
}