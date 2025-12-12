package hassane.elhariti.ebankbackend.web;

import hassane.elhariti.ebankbackend.dtos.AccountHistoryDTO;
import hassane.elhariti.ebankbackend.dtos.BankAccountDTO;
import hassane.elhariti.ebankbackend.dtos.OperationDTO;
import hassane.elhariti.ebankbackend.dtos.TransferRequest;
import hassane.elhariti.ebankbackend.services.BankAccountService;
import hassane.elhariti.ebankbackend.services.OperationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin
public class BankAccountRestApi {
    private BankAccountService bankAccountService;
    private OperationService operationService;
    @GetMapping("/accounts/{accountId}")
    public BankAccountDTO getBankAccountById(@PathVariable Long accountId) {
        return bankAccountService.getBankAccountById(accountId);
    }

    @GetMapping("/accounts")
    public List<BankAccountDTO> listBankAccounts() {
        return bankAccountService.listBankAccounts();
    }

    @GetMapping("/accounts/{id}/operations")
    public AccountHistoryDTO listOperations(@PathVariable long id, @RequestParam(name="page",defaultValue = "0") int page,
                                            @RequestParam(name="size",defaultValue = "5") int size){
        return operationService.getAccountHistory( id, page, size);
    }

    @GetMapping("/accounthistory/{id}")
    public AccountHistoryDTO accountHistory(@PathVariable long id,@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "5") int size){
        return operationService.getAccountHistory( id, page, size);
    }

    @PostMapping("/accounts/{accountId}/debit")
    public void debitAccount(@PathVariable Long accountId ,@RequestBody TransferRequest request) {
        bankAccountService.debit(accountId, request.getAmount(), request.getDescription());

    }

    @PostMapping("/accounts/{accountId}/credit")
    public void creditAccount(@PathVariable Long accountId ,@RequestBody TransferRequest request) {
        bankAccountService.credit(accountId, request.getAmount(), request.getDescription());

    }

    @PostMapping("/accounts/{accountId}/transfer")
    public void transfer(@PathVariable Long accountId ,@RequestBody TransferRequest request) {
        bankAccountService.transfer(accountId, request.getAccountId(),request.getAmount());

    }
}
