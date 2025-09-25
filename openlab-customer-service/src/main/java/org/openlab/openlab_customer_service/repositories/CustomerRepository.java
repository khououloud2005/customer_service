package org.openlab.openlab_customer_service.repositories;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.openlab.openlab_customer_service.entities.Customer;
public interface CustomerRepository extends JpaRepository<Customer, String>{

}
