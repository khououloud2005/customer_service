package org.openlab.openlab_customer_service;

import org.openlab.openlab_customer_service.dto.CustomerRequestDTO;
import org.springframework.boot.SpringApplication;
import org.openlab.openlab_customer_service.services.CustomerService;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;




@SpringBootApplication
public class OpenlabCustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OpenlabCustomerServiceApplication.class, args);
	}
     @Bean
    CommandLineRunner start(CustomerService customerService) {
        return args -> {
            customerService.save(new CustomerRequestDTO("C01","Adria","adria@gmail.com"));
            customerService.save(new CustomerRequestDTO("C02","OpenLab","openLab@gmail.com"));

        };
}
}
