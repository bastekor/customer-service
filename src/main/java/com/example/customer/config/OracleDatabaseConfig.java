package com.example.customer.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Configuración específica para la base de datos Oracle.
 * Activa solo en el perfil 'pro'.
 */
@Configuration
@Profile("pro")
@EnableJpaRepositories(basePackages = "com.example.customer.repository")
@EnableTransactionManagement
public class OracleDatabaseConfig {
    // La configuración específica para Oracle ya está en application-pro.yml
    // Esta clase sirve como marcador para la configuración específica de Oracle
}