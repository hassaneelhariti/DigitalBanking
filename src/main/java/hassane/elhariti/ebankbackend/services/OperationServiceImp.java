package hassane.elhariti.ebankbackend.services;

import hassane.elhariti.ebankbackend.dtos.AccountHistoryDTO;
import hassane.elhariti.ebankbackend.dtos.OperationDTO;
import hassane.elhariti.ebankbackend.entities.BankAccount;
import hassane.elhariti.ebankbackend.entities.CurrentAccount;
import hassane.elhariti.ebankbackend.entities.Operation;
import hassane.elhariti.ebankbackend.entities.SavingAccount;
import hassane.elhariti.ebankbackend.exceptions.BankAccountNotFoundException;
import hassane.elhariti.ebankbackend.mappers.BankAccountMapperImpl;
import hassane.elhariti.ebankbackend.mappers.OperationsMapperimpl;
import hassane.elhariti.ebankbackend.repository.BankAccountRepository;
import hassane.elhariti.ebankbackend.repository.OperationRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OperationServiceImp implements OperationService {
    private final BankAccountRepository bankAccountRepository;
    private OperationRepository operationRepository;
    private OperationsMapperimpl operationsMapper;
    private BankAccountMapperImpl bankAccountMapper;
    @Override
    public List<OperationDTO> listOperations(long id,int page ,int size) {
        Pageable pageable= PageRequest.of(page,size);
        Page<Operation> operations = operationRepository.findOperationsByBankAccountId(id,pageable);
        List<OperationDTO> operationDTOs = new ArrayList<>();
        for (Operation operation : operations) {
            OperationDTO operationDTO = operationsMapper.toOperationDTO(operation);
            operationDTOs.add(operationDTO);
        }

        return operationDTOs;
    }

    @Override
    public AccountHistoryDTO getAccountHistory(long id, int page, int size) {
        BankAccount bankAccount=bankAccountRepository.findById(id).orElse(null);
        if(bankAccount==null) throw new BankAccountNotFoundException("Account not Found");
        Page<Operation> accountOperations = operationRepository.findByBankAccountIdOrderByOperationDateDesc(id, PageRequest.of(page, size));
        AccountHistoryDTO accountHistoryDTO=new AccountHistoryDTO();
        List<OperationDTO> accountOperationDTOS = accountOperations.getContent().stream().map(op -> operationsMapper.toOperationDTO(op)).collect(Collectors.toList());
        accountHistoryDTO.setAccountOperationDTOS(accountOperationDTOS);
            if(bankAccount instanceof CurrentAccount){
            accountHistoryDTO.setBankAccount(bankAccountMapper.mapToCurrentAccountDTO((CurrentAccount) bankAccount));
        }else{
            accountHistoryDTO.setBankAccount(bankAccountMapper.mapToSavingAccountDTO((SavingAccount) bankAccount));
        }
        accountHistoryDTO.setBalance(bankAccount.getBalance());
        accountHistoryDTO.setCurrentPage(page);
        accountHistoryDTO.setPageSize(size);
        accountHistoryDTO.setTotalPages(accountOperations.getTotalPages());
        return accountHistoryDTO;

    }


}
