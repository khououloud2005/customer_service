package org.openlab.openlab_customer_service.services;

import org.openlab.openlab_customer_service.dto.CustomerRequestDTO;
import org.openlab.openlab_customer_service.dto.CustomerResponseDTO;
import java.util.List;
public interface CustomerService
{   CustomerResponseDTO save(CustomerRequestDTO customerRequestDTO);
    CustomerResponseDTO getCustomer(String id);
    CustomerResponseDTO update(CustomerRequestDTO customerRequestDTO);
    List<CustomerResponseDTO> ListCustomers();
    }
