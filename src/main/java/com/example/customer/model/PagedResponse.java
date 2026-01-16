package com.example.customer.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para respuestas paginadas que incluye metadatos de paginación.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta paginada con metadatos de paginación")
public class PagedResponse<T> {
    
    @Schema(description = "Lista de elementos en la página actual")
    private List<T> content;
    
    @Schema(description = "Número de página actual (base 0)", example = "0")
    private int pageNumber;
    
    @Schema(description = "Número de elementos por página", example = "10")
    private int pageSize;
    
    @Schema(description = "Total de elementos disponibles", example = "100")
    private long totalElements;
    
    @Schema(description = "Total de páginas disponibles", example = "10")
    private int totalPages;
    
    @Schema(description = "Indica si es la primera página", example = "true")
    private boolean first;
    
    @Schema(description = "Indica si es la última página", example = "false")
    private boolean last;
    
    @Schema(description = "Indica si hay una página anterior", example = "false")
    private boolean hasPrevious;
    
    @Schema(description = "Indica si hay una página siguiente", example = "true")
    private boolean hasNext;
    
    /**
     * Crea una respuesta paginada a partir de un Page de Spring Data.
     */
    public static <T> PagedResponse<T> from(org.springframework.data.domain.Page<T> page) {
        return new PagedResponse<T>(
            page.getContent(),
            page.getNumber(),
            page.getSize(),
            page.getTotalElements(),
            page.getTotalPages(),
            page.isFirst(),
            page.isLast(),
            page.hasPrevious(),
            page.hasNext()
        );
    }
}