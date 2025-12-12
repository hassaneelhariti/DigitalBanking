package hassane.elhariti.ebankbackend.dtos;

import hassane.elhariti.ebankbackend.entities.BankAccount;
import hassane.elhariti.ebankbackend.enums.Type;
import lombok.Data;
import java.util.Date;


@Data
public class OperationDTO {
    private long id;
    private Date operationDate;
    private double amount;
    private Type operationType;
    private String description;

}
