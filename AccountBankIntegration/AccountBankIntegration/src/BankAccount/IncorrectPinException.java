package BankAccount;

public class IncorrectPinException extends RuntimeException {

    public IncorrectPinException(String message) {
        super(message);
    }
}