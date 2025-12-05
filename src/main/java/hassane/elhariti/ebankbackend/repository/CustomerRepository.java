package hassane.elhariti.ebankbackend.repository;

import hassane.elhariti.ebankbackend.dtos.CustomerDTO;
import hassane.elhariti.ebankbackend.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    CustomerDTO getCustomersById(long id);
}
