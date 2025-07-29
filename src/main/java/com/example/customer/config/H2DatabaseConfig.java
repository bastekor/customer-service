package com.example.customer.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Configuración específica para la base de datos H2.
 * Activa solo en el perfil 'local'.
 */
@Configuration
@Profile("local")
@EnableJpaRepositories(basePackages = "com.example.customer.repository")
@EnableTransactionManagement
public class H2DatabaseConfig {
    // La configuración específica para H2 ya está en application-local.yml
    // Esta clase sirve como marcador para la configuración específica de H2
}