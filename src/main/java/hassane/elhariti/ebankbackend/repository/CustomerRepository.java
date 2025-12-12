package hassane.elhariti.ebankbackend.repository;

import hassane.elhariti.ebankbackend.dtos.CustomerDTO;
import hassane.elhariti.ebankbackend.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    CustomerDTO getCustomersById(long id);

    @Query("select c from Customer c where c.name like %:kw% ")
    List<Customer> searchCustomersbykeyword(@Param("kw") String keyword);
}
