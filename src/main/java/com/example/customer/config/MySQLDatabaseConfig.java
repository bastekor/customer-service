package com.example.customer.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Configuración específica para la base de datos MySQL.
 * Activa solo en el perfil 'pre'.
 */
@Configuration
@Profile("pre")
@EnableJpaRepositories(basePackages = "com.example.customer.repository")
@EnableTransactionManagement
public class MySQLDatabaseConfig {
    // La configuración específica para MySQL ya está en application-pre.yml
    // Esta clase sirve como marcador para la configuración específica de MySQL
}