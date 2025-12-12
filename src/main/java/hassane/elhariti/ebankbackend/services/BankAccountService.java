package hassane.elhariti.ebankbackend.services;

import hassane.elhariti.ebankbackend.dtos.BankAccountDTO;
import hassane.elhariti.ebankbackend.dtos.CurrentAccountDTO;
import hassane.elhariti.ebankbackend.dtos.CustomerDTO;
import hassane.elhariti.ebankbackend.dtos.SavingAccountDTO;
import hassane.elhariti.ebankbackend.entities.BankAccount;
import hassane.elhariti.ebankbackend.entities.CurrentAccount;
import hassane.elhariti.ebankbackend.entities.Customer;
import hassane.elhariti.ebankbackend.entities.SavingAccount;
import hassane.elhariti.ebankbackend.exceptions.BalanceNotSufficientException;
import hassane.elhariti.ebankbackend.exceptions.BankAccountNotFoundException;
import hassane.elhariti.ebankbackend.exceptions.CustomerNotFoundException;

import java.util.List;

public interface BankAccountService {
    CustomerDTO saveCustomer(CustomerDTO customer);
    CurrentAccountDTO saveCurrentAccount(double initialbalance, double overDraft, Long customerId) throws CustomerNotFoundException;
    SavingAccountDTO saveSavingAccount(double initialbalance, double interstRate, Long customerId) throws CustomerNotFoundException;
    List<CustomerDTO> listCustomers();
    List<BankAccountDTO> listBankAccounts();
    BankAccountDTO getBankAccountById(Long id);
    void debit(long accountId,double amount,String description) throws BalanceNotSufficientException;
    void credit(long accountId,double amount,String description) throws BankAccountNotFoundException;
    void transfer(long fromAccountId,long toAccountId,double amount) throws BalanceNotSufficientException, BankAccountNotFoundException;
    CustomerDTO getCustomerById(Long id);

    CustomerDTO updateCustomer(CustomerDTO customerDTO);

    void deleteCustomer(long customerId);

    List<CustomerDTO> searchCustomersbykeyword(String keyword);
}
