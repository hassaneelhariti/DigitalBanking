package hassane.elhariti.ebankbackend.exceptions;

public class BalanceNotSufficientException extends RuntimeException {
    public BalanceNotSufficientException(String balanceInssufissant) {
        super(balanceInssufissant);
    }
}
