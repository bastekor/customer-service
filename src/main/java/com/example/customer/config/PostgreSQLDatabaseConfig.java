package com.example.customer.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Configuración específica para la base de datos PostgreSQL.
 * Activa solo en el perfil 'dev'.
 */
@Configuration
@Profile("dev")
@EnableJpaRepositories(basePackages = "com.example.customer.repository")
@EnableTransactionManagement
public class PostgreSQLDatabaseConfig {
    // La configuración específica para PostgreSQL ya está en application-dev.yml
    // Esta clase sirve como marcador para la configuración específica de PostgreSQL
}