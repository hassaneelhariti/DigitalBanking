package hassane.elhariti.ebankbackend.dtos;

import hassane.elhariti.ebankbackend.entities.BankAccount;
import hassane.elhariti.ebankbackend.enums.Status;
import lombok.Data;
import java.util.Date;


@Data
public class SavingAccountDTO extends BankAccountDTO {
    private long id;
    private Date createdate;
    private double balance;
    private Status accStatus;
    private CustomerDTO customer;
    private double inerestrate;
}
