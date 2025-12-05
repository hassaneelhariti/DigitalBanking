package hassane.elhariti.ebankbackend.services;

import hassane.elhariti.ebankbackend.dtos.CustomerDTO;
import hassane.elhariti.ebankbackend.entities.*;
import hassane.elhariti.ebankbackend.enums.Type;
import hassane.elhariti.ebankbackend.exceptions.BalanceNotSufficientException;
import hassane.elhariti.ebankbackend.exceptions.BankAccountNotFoundException;
import hassane.elhariti.ebankbackend.exceptions.CustomerNotFoundException;
import hassane.elhariti.ebankbackend.mappers.BankAccountMapperImpl;
import hassane.elhariti.ebankbackend.repository.BankAccountRepository;
import hassane.elhariti.ebankbackend.repository.CustomerRepository;
import hassane.elhariti.ebankbackend.repository.OperationRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class BankAccountServiceImp implements BankAccountService {
    private BankAccountRepository bankAccountRepository;
    private CustomerRepository customerRepository;
    private OperationRepository operationRepository;
    private BankAccountMapperImpl bankAccountMapperImpl;


    @Override
    public CustomerDTO saveCustomer(CustomerDTO customerDTO) {
        log.info("Saving customer with id {}", customerDTO.getId());
        Customer customer=bankAccountMapperImpl.mapToCustomer(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return bankAccountMapperImpl.mapToCustomerDTO(savedCustomer);
    }

    @Override
    public CurrentAccount saveCurrentAccount(double initialbalance,double overDraft, Long customerId) throws CustomerNotFoundException {
        log.info("Saving current bank account with id {}", customerId);
        CurrentAccount currentAccount =new CurrentAccount();
        Customer customer= customerRepository.findById(customerId).orElse(null);
        if(customer == null){
            throw new CustomerNotFoundException("Customer with id " + customerId + " not found");
        }
        currentAccount.setOverdraft(overDraft);
        currentAccount.setBalance(initialbalance);
        currentAccount.setCreatedate(new Date());
        currentAccount.setCustomer(customer);
        bankAccountRepository.save(currentAccount);
        return currentAccount;
    }

    @Override
    public SavingAccount saveSavingAccount(double initialbalance, double interstRate, Long customerId) throws CustomerNotFoundException {
        log.info("Saving current bank account with id {}", customerId);
        SavingAccount savingAccount =new SavingAccount();
        Customer customer= customerRepository.findById(customerId).orElse(null);
        if(customer == null){
            throw new CustomerNotFoundException("Customer with id " + customerId + " not found");
        }
        savingAccount.setInerestrate(interstRate);
        savingAccount.setBalance(initialbalance);
        savingAccount.setCreatedate(new Date());
        savingAccount.setCustomer(customer);
        bankAccountRepository.save(savingAccount);
        return savingAccount;
    }

    @Override
    public List<CustomerDTO> listCustomers() {
        List<Customer> customers= customerRepository.findAll();
        List<CustomerDTO> customerDTOs=new ArrayList<>();
        for (Customer customer : customers){
            CustomerDTO customerDTO=new CustomerDTO();
            customerDTO= bankAccountMapperImpl.mapToCustomerDTO(customer);
            customerDTOs.add(customerDTO);
        }
        return customerDTOs;
    }

    @Override
    public List<BankAccount> listBankAccounts() {
        return bankAccountRepository.findAll();
    }

    @Override
    public BankAccount getBankAccountById(Long id) {
        BankAccount bankAccount = bankAccountRepository.findById(id).orElse(null);
        return bankAccount;
    }

    @Override
    public void debit(long accountId, double amount, String description) throws BalanceNotSufficientException {
        BankAccount bankAccount = bankAccountRepository.findById(accountId).orElse(null);
        if(bankAccount == null) {throw new BankAccountNotFoundException("account n'est pas trouver");}
        if(bankAccount.getBalance() < amount)
            throw new BalanceNotSufficientException("balance inssufissant ");
        log.info("Debit account with id {}", accountId);
        log.info("Debit amount {}", amount);
        bankAccount.setBalance(bankAccount.getBalance()-amount);
        bankAccountRepository.save(bankAccount);
        log.info("saving operation");
        Operation operation = new Operation();
        operation.setAmount(amount);
        operation.setBankAccount(bankAccount);
        operation.setOperationType(Type.DEBIT);
        operation.setDescription(description);
        operationRepository.save(operation);
    }

    @Override
    public void credit(long accountId, double amount, String description) throws BankAccountNotFoundException {
        BankAccount bankAccount = bankAccountRepository.findById(accountId).orElse(null);
        if(bankAccount == null) throw new BankAccountNotFoundException("account n'est pas trouver");

        log.info("credit account with id {}", accountId);
        log.info("credit amount {}", amount);
        bankAccount.setBalance(bankAccount.getBalance()+amount);
        bankAccountRepository.save(bankAccount);
        log.info("saving operation");
        Operation operation = new Operation();
        operation.setAmount(amount);
        operation.setBankAccount(bankAccount);
        operation.setOperationType(Type.CREDIT);
        operation.setDescription(description);
        operationRepository.save(operation);
    }

    @Override
    public void transfer(long fromAccountId, long toAccountId, double amount) throws BalanceNotSufficientException, BankAccountNotFoundException {
        debit(fromAccountId, amount, "transfer to "+toAccountId);
        credit(toAccountId, amount, "transfer from "+fromAccountId);


    }

    @Override
    public CustomerDTO getCustomerById(Long id) {
        Customer customer=customerRepository.findById(id).orElseThrow(()-> new CustomerNotFoundException("Customer not find "));
        return bankAccountMapperImpl.mapToCustomerDTO(customer);
    }

    @Override
    public CustomerDTO updateCustomer(CustomerDTO customerDTO) {
        log.info("Saving customer with id {}", customerDTO.getId());
        Customer customer=bankAccountMapperImpl.mapToCustomer(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return bankAccountMapperImpl.mapToCustomerDTO(savedCustomer);
    }

    @Override
    public void deleteCustomer(long customerId){
        customerRepository.deleteById(customerId);
    }
}
