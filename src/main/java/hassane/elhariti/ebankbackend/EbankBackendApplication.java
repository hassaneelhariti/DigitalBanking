package hassane.elhariti.ebankbackend;

import hassane.elhariti.ebankbackend.entities.CurrentAccount;
import hassane.elhariti.ebankbackend.entities.Customer;
import hassane.elhariti.ebankbackend.entities.Operation;
import hassane.elhariti.ebankbackend.entities.SavingAccount;
import hassane.elhariti.ebankbackend.enums.Status;
import hassane.elhariti.ebankbackend.enums.Type;
import hassane.elhariti.ebankbackend.repository.BankAccountRepository;
import hassane.elhariti.ebankbackend.repository.CustomerRepository;
import hassane.elhariti.ebankbackend.repository.OperationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class EbankBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(EbankBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CustomerRepository customerRepository,
                            BankAccountRepository bankAccountRepository,
                            OperationRepository operationRepository) {
        return args -> {
            Stream.of("hassan","yassine","aicha").forEach(name -> {
                Customer customer = new Customer();
                customer.setName(name);
                customer.setEmail(name+"@gmail.com");
                customerRepository.save(customer);
            });
            customerRepository.findAll().forEach(customer -> {
                CurrentAccount currentAccount = new CurrentAccount();
                currentAccount.setCustomer(customer);
                currentAccount.setBalance(Math.random() * 10000);
                currentAccount.setCreatedate(new Date());
                currentAccount.setAccStatus(Status.ACTIVATED);
                currentAccount.setOverdraft(10000);
                bankAccountRepository.save(currentAccount);

                SavingAccount savingAccount = new SavingAccount();
                savingAccount.setCustomer(customer);
                savingAccount.setBalance(Math.random() * 10000);
                savingAccount.setCreatedate(new Date());
                savingAccount.setAccStatus(Status.ACTIVATED);
                savingAccount.setInerestrate(5.5);
                bankAccountRepository.save(savingAccount);
            });
            bankAccountRepository.findAll().forEach(bankAccount -> {
                if (bankAccount != null && bankAccount.getBalance() > 0) {
                    Operation operation = new Operation();
                    operation.setOperationDate(new Date());
                    operation.setAmount(Math.random() * bankAccount.getBalance());
                    operation.setOperationType(Math.random()>0.5 ? Type.CREDIT: Type.DEBIT);
                    operation.setBankAccount(bankAccount);
                    operationRepository.save(operation);
                }
            });

        };
    }
}
