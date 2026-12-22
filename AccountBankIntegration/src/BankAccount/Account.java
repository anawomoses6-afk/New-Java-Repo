package BankAccount;
import java.util.Objects;

public class Account {

    private String accountNumber;
    private String accountHolderName;
    private String password;
    private double balance;
    private boolean active;

    public Account(String accountNumber, String accountHolderName, String password) {

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.password = password;
        this.balance = 0.0;
        this.active = true;
    }

    public String getAccountNumber() {
        return accountNumber;
    }


    public String getAccountHolderName() {
        return accountHolderName;
    }


    public double getBalance() {
        return balance;
    }


    public boolean isActive() {
        return active;
    }

    public boolean deposit(double amount) {

        validateActiveAccount();

        validatePositiveAmount(amount,
                "Deposit amount must be greater than zero");

        balance += amount;

        return true;
    }

    public boolean withdraw(double amount) {

        validateActiveAccount();

        validatePositiveAmount(amount,
                "Withdrawal amount must be greater than zero");

        validateSufficientBalance(amount);

        balance -= amount;

        return true;
    }

    public boolean withdraw(double amount, String pin) {

        validateActiveAccount();

        validatePin(pin);

        return withdraw(amount);
    }


    private void validatePin(String pin) {

        Objects.requireNonNull(pin, "PIN cannot be null");

        throwExceptionIf(!password.equals(pin),
                new IncorrectPinException("Incorrect PIN"));
    }

    public boolean validatePassword(String password) {

        Objects.requireNonNull(password,
                "Password cannot be null");

        throwExceptionIf(!this.password.equals(password),
                new IllegalArgumentException("Incorrect password"));

        return true;
    }

    public boolean changePassword(String oldPassword, String newPassword) {

        Objects.requireNonNull(newPassword,
                "New password cannot be null");

        boolean validPassword = Objects.equals(this.password, oldPassword);

        this.password = newPassword;

        return validPassword;
    }

    public void deactivateAccount() {
        active = false;
    }

    public void activateAccount() {
        active = true;
    }

    private void validateActiveAccount() {

        throwExceptionIf(!active,
                new IllegalArgumentException("Account is inactive"));
    }

    private void validatePositiveAmount(double amount, String message) {

        throwExceptionIf(amount <= 0,
                new IllegalArgumentException(message));
    }

    private void validateSufficientBalance(double amount) {

        throwExceptionIf(amount > balance,
                new IllegalArgumentException("Insufficient balance"));
    }

    private void throwExceptionIf(boolean condition, RuntimeException exception) {

        Objects.requireNonNull(exception);

        java.util.Optional.of(condition)
                .filter(value -> value)
                .ifPresent(value -> {
                    throw exception;
                });
    }
}