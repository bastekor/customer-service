package com.example.customer.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO que representa la información básica de un cliente.
 * Incluye identificador, nombre y correo electrónico.
 * Usado para transferir datos entre capas del microservicio.
 */
@Schema(description = "Objeto que representa a un cliente con identificador, nombre y correo electrónico.")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerDTO {
    @Schema(description = "Identificador único del cliente", example = "1")
    private Long id;
    
    @NotBlank(message = "Name cannot be null or empty")
    @Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters long")
    @Pattern(regexp = "^[\\p{L}\\p{M}\\s\\-']+$", message = "Name must contain only letters, spaces, hyphens and apostrophes")
    @Schema(description = "Nombre del cliente", example = "Juan Pérez")
    private String name;
    
    @NotBlank(message = "Email cannot be null or empty")
    @Email(message = "Email must be in a valid format")
    @Size(max = 255, message = "Email must be less than 255 characters")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", message = "Email format is invalid")
    @Schema(description = "Correo electrónico del cliente", example = "juan.perez@email.com")
    private String email;
}
