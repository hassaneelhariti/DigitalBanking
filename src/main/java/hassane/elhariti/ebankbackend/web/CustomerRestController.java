package hassane.elhariti.ebankbackend.web;

import hassane.elhariti.ebankbackend.dtos.CustomerDTO;
import hassane.elhariti.ebankbackend.entities.Customer;
import hassane.elhariti.ebankbackend.repository.CustomerRepository;
import hassane.elhariti.ebankbackend.services.BankAccountService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.naming.Name;
import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
@CrossOrigin
public class CustomerRestController {
    private BankAccountService bankAccountService;

    @GetMapping("/customers")
    public List<CustomerDTO> getCustomers() {
        return bankAccountService.listCustomers();
    }

    @GetMapping("/customers/{id}")
    public CustomerDTO getCustomer(@PathVariable(name="id") long id) {
        return bankAccountService.getCustomerById(id);
    }

    @PostMapping("customer/add")
    public CustomerDTO addCustomer(@RequestBody CustomerDTO customerDTO) {
        return bankAccountService.saveCustomer(customerDTO);
    }

    @PutMapping("/customer/update/{customerId}")
    public CustomerDTO updateCustomer(@RequestBody CustomerDTO customerDTO,@PathVariable long customerId) {
        customerDTO.setId(customerId);
        return bankAccountService.updateCustomer(customerDTO);
    }


    @DeleteMapping("/customer/delete/{customerId}")
    public void deleteCustomer(@PathVariable long customerId) {
        bankAccountService.deleteCustomer(customerId);
    }

    @GetMapping("/customers/search")
    public List<CustomerDTO> searchCustomers(@RequestParam(name = "keyword" ,defaultValue = "") String keyword) {
        return bankAccountService.searchCustomersbykeyword(keyword);
    }
}
