package com.example.customer.controller;

import com.example.customer.service.ICustomerService;
import com.example.customer.model.CustomerDTO;
import com.example.customer.model.PagedResponse;
import com.example.customer.security.JwtTokenUtil;
import com.example.customer.security.JwtAuthenticationFilter;
import com.example.customer.config.SecurityConfig;
import com.example.customer.exception.CustomerException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        
        customer1 = new CustomerDTO();
        customer1.setId(1L);
        customer1.setName("Juan Pérez");
        customer1.setEmail("juan@example.com");

        customer2 = new CustomerDTO();
        customer2.setId(2L);
        customer2.setName("María García");
        customer2.setEmail("maria@example.com");

        pagedResponse = new PagedResponse<>(
                Arrays.asList(customer1, customer2),
                0, 10, 2, 1, true, false, false, false
        );
    }

    @MockBean
    private ICustomerService customerService;

    @MockBean
    private JwtTokenUtil jwtTokenUtil;

    

    @Autowired
    private ObjectMapper objectMapper;

    private CustomerDTO customer1;
    private CustomerDTO customer2;
    private PagedResponse<CustomerDTO> pagedResponse;

    @Test
    void getAllCustomers_WithInvalidToken_ShouldReturn403() throws Exception {
        mockMvc.perform(get("/customers")
                .header("Authorization", "Bearer invalid-token"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void getAllCustomers_WithUserRole_ShouldReturn200() throws Exception {
        // Given
        List<CustomerDTO> customers = Arrays.asList(customer1, customer2);
        when(customerService.getAllCustomers()).thenReturn(customers);

        // When & Then
        mockMvc.perform(get("/customers"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Juan Pérez"))
                .andExpect(jsonPath("$[0].email").value("juan@example.com"));

        verify(customerService).getAllCustomers();
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void getCustomerById_ExistingId_ShouldReturn200() throws Exception {
        // Given
        when(customerService.getCustomerById(1L)).thenReturn(customer1);

        // When & Then
        mockMvc.perform(get("/customers/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Juan Pérez"))
                .andExpect(jsonPath("$.email").value("juan@example.com"));

        verify(customerService).getCustomerById(1L);
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void getCustomerById_NonExistingId_ShouldReturn404() throws Exception {
        // Given
        when(customerService.getCustomerById(999L))
                .thenThrow(new CustomerException("Customer not found with id: 999"));

        // When & Then
        mockMvc.perform(get("/customers/999"))
                .andExpect(status().isNotFound());

        verify(customerService).getCustomerById(999L);
    }

    @Test
    void createCustomer_WithInvalidToken_ShouldReturn403() throws Exception {
        CustomerDTO newCustomer = new CustomerDTO();
        newCustomer.setName("Nuevo Cliente");
        newCustomer.setEmail("nuevo@example.com");

        mockMvc.perform(post("/customers")
                .header("Authorization", "Bearer invalid-token")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newCustomer)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void createCustomer_WithUserRole_ShouldReturn403() throws Exception {
        CustomerDTO newCustomer = new CustomerDTO();
        newCustomer.setName("Nuevo Cliente");
        newCustomer.setEmail("nuevo@example.com");

        mockMvc.perform(post("/customers")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newCustomer)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void createCustomer_WithAdminRole_ShouldReturn201() throws Exception {
        // Given
        CustomerDTO newCustomer = new CustomerDTO();
        newCustomer.setName("Nuevo Cliente");
        newCustomer.setEmail("nuevo@example.com");

        CustomerDTO createdCustomer = new CustomerDTO();
        createdCustomer.setId(3L);
        createdCustomer.setName("Nuevo Cliente");
        createdCustomer.setEmail("nuevo@example.com");

        when(customerService.createCustomer(any(CustomerDTO.class))).thenReturn(createdCustomer);

        // When & Then
        mockMvc.perform(post("/customers")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newCustomer)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.name").value("Nuevo Cliente"))
                .andExpect(jsonPath("$.email").value("nuevo@example.com"));

        verify(customerService).createCustomer(any(CustomerDTO.class));
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void createCustomer_InvalidData_ShouldReturn400() throws Exception {
        // Given
        CustomerDTO invalidCustomer = new CustomerDTO();
        invalidCustomer.setName("");
        invalidCustomer.setEmail("invalid-email");

        // When & Then
        mockMvc.perform(post("/customers")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidCustomer)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void updateCustomer_WithAdminRole_ShouldReturn200() throws Exception {
        // Given
        CustomerDTO updateDTO = new CustomerDTO();
        updateDTO.setName("Juan Pérez Actualizado");
        updateDTO.setEmail("juan.nuevo@example.com");

        CustomerDTO updatedCustomer = new CustomerDTO();
        updatedCustomer.setId(1L);
        updatedCustomer.setName("Juan Pérez Actualizado");
        updatedCustomer.setEmail("juan.nuevo@example.com");

        when(customerService.updateCustomer(eq(1L), any(CustomerDTO.class))).thenReturn(updatedCustomer);

        // When & Then
        mockMvc.perform(put("/customers/1")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Juan Pérez Actualizado"))
                .andExpect(jsonPath("$.email").value("juan.nuevo@example.com"));

        verify(customerService).updateCustomer(eq(1L), any(CustomerDTO.class));
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void deleteCustomer_WithAdminRole_ShouldReturn204() throws Exception {
        // Given
        doNothing().when(customerService).deleteCustomer(1L);

        // When & Then
        mockMvc.perform(delete("/customers/1").with(csrf()))
                .andExpect(status().isNoContent());

        verify(customerService).deleteCustomer(1L);
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void getAllCustomersPaginated_ShouldReturn200() throws Exception {
        // Given
        when(customerService.getAllCustomersPaginated(any())).thenReturn(pagedResponse);

        // When & Then
        mockMvc.perform(get("/customers/paginated")
                .param("page", "0")
                .param("size", "10")
                .param("sort", "name")
                .param("direction", "asc"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.pageNumber").value(0))
                .andExpect(jsonPath("$.pageSize").value(10))
                .andExpect(jsonPath("$.totalElements").value(2))
                .andExpect(jsonPath("$.totalPages").value(1));

        verify(customerService).getAllCustomersPaginated(any());
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void searchCustomersByName_ShouldReturn200() throws Exception {
        // Given
        List<CustomerDTO> customers = Arrays.asList(customer1);
        when(customerService.searchCustomersByName("Juan", false)).thenReturn(customers);

        // When & Then
        mockMvc.perform(get("/customers/search")
                .param("name", "Juan")
                .param("exactMatch", "false"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Juan Pérez"));

        verify(customerService).searchCustomersByName("Juan", false);
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void searchCustomersByNamePaginated_ShouldReturn200() throws Exception {
        // Given
        PagedResponse<CustomerDTO> searchResult = new PagedResponse<>(
                Arrays.asList(customer1),
                0, 10, 1, 1, true, true, false, false
        );
        when(customerService.searchCustomersByNamePaginated(eq("Juan"), eq(false), any())).thenReturn(searchResult);

        // When & Then
        mockMvc.perform(get("/customers/search/paginated")
                .param("name", "Juan")
                .param("exactMatch", "false")
                .param("page", "0")
                .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].name").value("Juan Pérez"))
                .andExpect(jsonPath("$.totalElements").value(1));

        verify(customerService).searchCustomersByNamePaginated(eq("Juan"), eq(false), any());
    }
}