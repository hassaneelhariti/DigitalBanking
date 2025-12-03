package hassane.elhariti.ebankbackend.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jdk.jfr.Enabled;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@DiscriminatorValue("SA")

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SavingAccount extends BankAccount {
    private double inerestrate;
}
