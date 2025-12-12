package hassane.elhariti.ebankbackend.dtos;


import lombok.Data;

@Data
public class TransferRequest {
    private long accountId;
    private double amount;
    private String description;
}
