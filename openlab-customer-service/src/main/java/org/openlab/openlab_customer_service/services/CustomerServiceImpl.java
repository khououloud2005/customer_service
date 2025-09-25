package org.openlab.openlab_customer_service.services;

import org.openlab.openlab_customer_service.dto.CustomerRequestDTO;
import org.openlab.openlab_customer_service.dto.CustomerResponseDTO;
import org.openlab.openlab_customer_service.entities.Customer;
import org.openlab.openlab_customer_service.mappers.CustomerMapper;
import org.openlab.openlab_customer_service.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
//import java.util.UUID;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    private CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    public CustomerResponseDTO save(CustomerRequestDTO customerRequestDTO) {
        /*
         Mapping objet objet
        */
       // Customer customer = new Customer();
        //customer.setId(customerRequestDTO.getId());
        //customer.setName(customerRequestDTO.getName());
        //customer.setEmail(customerRequestDTO.getEmail());

        Customer customer=customerMapper.customerRequestDTOCustomer(customerRequestDTO);        //customer.setId(UUID.randomUUID().toString());
        Customer saveCustomer=customerRepository.save(customer);
        /*
         Mapping objet objet
        */

        //CustomerResponseDTO customerResponseDTO=new CustomerResponseDTO();
        //customerResponseDTO.setId(saveCustomer.getId());
        //customerResponseDTO.setName(saveCustomer.getName());
        //customerResponseDTO.setEmail(saveCustomer.getEmail());

        CustomerResponseDTO customerResponseDTO=customerMapper.customerToCustomerResponseDTO(saveCustomer);
        return customerResponseDTO;
    }

    @Override
    public CustomerResponseDTO getCustomer(String id) {
        Customer customer=customerRepository.findById(id).get();
        return customerMapper.customerToCustomerResponseDTO(customer);
    }

    @Override
    public CustomerResponseDTO update(CustomerRequestDTO customerRequestDTO) {
        Customer customer=customerMapper.customerRequestDTOCustomer(customerRequestDTO);
        Customer updatedCustomer = customerRepository.save(customer);
        return customerMapper.customerToCustomerResponseDTO(updatedCustomer);
    }

    @Override
    public List<CustomerResponseDTO> ListCustomers() {
        List<Customer> customers=customerRepository.findAll();
        List<CustomerResponseDTO> customerResponseDTOS=
                customers.stream()
                        .map(cust->customerMapper.customerToCustomerResponseDTO(cust))
                        .collect(Collectors.toList());
        return customerResponseDTOS;
    }
}
