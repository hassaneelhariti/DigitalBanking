package hassane.elhariti.ebankbackend.mappers;

import hassane.elhariti.ebankbackend.dtos.OperationDTO;
import hassane.elhariti.ebankbackend.entities.CurrentAccount;
import hassane.elhariti.ebankbackend.entities.Operation;
import hassane.elhariti.ebankbackend.entities.SavingAccount;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OperationsMapperimpl {
    private BankAccountMapperImpl bankAccountMapper = new BankAccountMapperImpl();

    public OperationDTO toOperationDTO(Operation operation) {
        OperationDTO operationDTO = new OperationDTO();
        BeanUtils.copyProperties(operation, operationDTO);
        return operationDTO;
    }

    public Operation toOperation(OperationDTO operationDTO) {
        Operation operation = new Operation();
        BeanUtils.copyProperties(operationDTO, operation);
        return operation;
    }

}
