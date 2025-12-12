package hassane.elhariti.ebankbackend.mappers;

import hassane.elhariti.ebankbackend.dtos.CurrentAccountDTO;
import hassane.elhariti.ebankbackend.dtos.CustomerDTO;
import hassane.elhariti.ebankbackend.dtos.SavingAccountDTO;
import hassane.elhariti.ebankbackend.entities.CurrentAccount;
import hassane.elhariti.ebankbackend.entities.Customer;
import hassane.elhariti.ebankbackend.entities.SavingAccount;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;


@Service
public class BankAccountMapperImpl {
    public CustomerDTO mapToCustomerDTO(Customer customer){
        CustomerDTO customerDTO = new CustomerDTO();
        BeanUtils.copyProperties(customer,customerDTO);
        return customerDTO;
    }

    public Customer mapToCustomer(CustomerDTO customerDTO){
        Customer customer = new Customer();
        BeanUtils.copyProperties(customerDTO,customer);
        return customer;
    }

    public SavingAccountDTO mapToSavingAccountDTO(SavingAccount savingAccount){
        SavingAccountDTO savingAccountDTO = new SavingAccountDTO();
        BeanUtils.copyProperties(savingAccount,savingAccountDTO);
        savingAccountDTO.setCustomer(this.mapToCustomerDTO(savingAccount.getCustomer()));
        return savingAccountDTO;
    }

    public SavingAccount mapToSavingAccount(SavingAccountDTO savingAccountDTO){
        SavingAccount savingAccount = new SavingAccount();
        BeanUtils.copyProperties(savingAccountDTO,savingAccount);
        savingAccount.setCustomer(this.mapToCustomer(savingAccountDTO.getCustomer()));
        return savingAccount;

    }


    public CurrentAccountDTO mapToCurrentAccountDTO(CurrentAccount currentAccount){
        CurrentAccountDTO currentAccountDTO = new CurrentAccountDTO();
        BeanUtils.copyProperties(currentAccount,currentAccountDTO);
        currentAccountDTO.setCustomer(this.mapToCustomerDTO(currentAccount.getCustomer()));
        return currentAccountDTO;
    }

    public CurrentAccount mapToCurrentAccount(CurrentAccountDTO currentAccountDTO){
        CurrentAccount currentAccount = new CurrentAccount();
        BeanUtils.copyProperties(currentAccountDTO,currentAccount);
        currentAccount.setCustomer(this.mapToCustomer(currentAccountDTO.getCustomer()));
        return currentAccount;
    }
}
