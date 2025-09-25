package org.openlab.openlab_customer_service.mappers;

import org.mapstruct.Mapper;
import org.openlab.openlab_customer_service.dto.CustomerRequestDTO;
import org.openlab.openlab_customer_service.dto.CustomerResponseDTO;
import org.openlab.openlab_customer_service.entities.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerResponseDTO customerToCustomerResponseDTO(Customer customer);
    Customer customerRequestDTOCustomer(CustomerRequestDTO customerRequestDTO);

}
