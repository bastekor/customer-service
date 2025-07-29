package com.example.customer.mapper;

import com.example.customer.model.Customer;
import com.example.customer.model.CustomerDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * Mapper for the entity {@link Customer} and its DTO {@link CustomerDTO}.
 */
@Mapper(componentModel = "spring")
public interface CustomerMapper {

    /**
     * Convert from Customer entity to CustomerDTO.
     *
     * @param customer the entity
     * @return the DTO
     */
    CustomerDTO toDto(Customer customer);

    /**
     * Convert from CustomerDTO to Customer entity.
     *
     * @param customerDTO the DTO
     * @return the entity
     */
    Customer toEntity(CustomerDTO customerDTO);

    /**
     * Update a Customer entity with values from a CustomerDTO.
     *
     * @param customerDTO the source DTO
     * @param customer    the target entity
     */
    void updateCustomerFromDTO(CustomerDTO customerDTO, @MappingTarget Customer customer);
}