package hassane.elhariti.ebankbackend.services;

import hassane.elhariti.ebankbackend.dtos.AccountHistoryDTO;
import hassane.elhariti.ebankbackend.dtos.OperationDTO;

import java.util.List;

public interface OperationService {
    public List<OperationDTO> listOperations(long id,int page ,int size);

    AccountHistoryDTO getAccountHistory(long id, int page, int size);
}
