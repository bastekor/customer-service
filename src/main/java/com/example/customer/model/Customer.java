package com.example.customer.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa un cliente en la base de datos H2.
 * Usada solo en el perfil 'local'.
 */
@Schema(description = "Entidad JPA que representa a un cliente en la base de datos H2.")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Customer {
    @Schema(description = "Identificador único del cliente", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Schema(description = "Nombre del cliente", example = "Juan Pérez")
    private String name;
    @Schema(description = "Correo electrónico del cliente", example = "juan.perez@email.com")
    private String email;
}
