package com.example.customer.config;

import com.example.customer.model.Customer;
import com.example.customer.repository.ICustomerRepository;
import com.example.customer.service.ICustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.stream.IntStream;

/**
 * Configuración específica para la base de datos H2.
 * Activa solo en el perfil 'local'.
 */
@Configuration
@Profile("local-fake")
@EnableJpaRepositories(basePackages = "com.example.customer.repository")
@EnableTransactionManagement
public class H2LocalFakeDatabaseConfig {
    // La configuración específica para H2 ya está en application-local-fake.yml
    // Esta clase sirve como marcador para la configuración específica de H2

    @Bean
    public CommandLineRunner preloadFakeData(ICustomerRepository customerRepository) {
        return args -> {
            IntStream.rangeClosed(1, 100)
                    .mapToObj(i -> new Customer(null, "Customer " + i, "email" + i + "@email.com"))
                    .forEach(customerRepository::save);
        };
    }
}