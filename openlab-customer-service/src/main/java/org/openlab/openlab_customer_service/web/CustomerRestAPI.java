package org.openlab.openlab_customer_service.web;

import org.openlab.openlab_customer_service.dto.CustomerRequestDTO;
import org.openlab.openlab_customer_service.dto.CustomerResponseDTO;
import org.openlab.openlab_customer_service.services.CustomerService;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping(path="/api")
public class CustomerRestAPI {
    private CustomerService customerService;
    public CustomerRestAPI(CustomerService customerService) {
        this.customerService = customerService;
    }
    @GetMapping(path="/customers")
    public List<CustomerResponseDTO> allCustomers(){
        return customerService.ListCustomers();
    }
    @PostMapping(path="/customers")
    public CustomerResponseDTO save(@RequestBody CustomerRequestDTO customerRequestDTO){
       customerRequestDTO.setId(UUID.randomUUID().toString());
        return customerService.save(customerRequestDTO);
    }
    @GetMapping(path="/customers/{id}")
    public CustomerResponseDTO getCustomer(@PathVariable String id) {
        return customerService.getCustomer(id);
    }
}
