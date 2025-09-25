package org.openlab.openlab_customer_service.entities;


import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor



public class Customer {
    @Id
    private String id;
    private String name;
    private String email;
}
