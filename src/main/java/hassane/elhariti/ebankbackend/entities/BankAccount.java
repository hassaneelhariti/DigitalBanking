package hassane.elhariti.ebankbackend.entities;

import hassane.elhariti.ebankbackend.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="TYPE",length=2)
@Data @NoArgsConstructor
@AllArgsConstructor
public class BankAccount {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Date createdate;
    private double balance;
    @Enumerated(EnumType.STRING) //ou bien @Enumerated(EnumType.ORDINAL)
    private Status accStatus;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
    @OneToMany(mappedBy = "bankAccount")
    private List<Operation> operations;
}
