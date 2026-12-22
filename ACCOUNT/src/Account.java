import java.util.Objects;

public class Account {

    private String accountNumber;
    private String password;
    private double balance;

    // Constructor with parameters
    public Account(String accountNumber, String password) {
        this.accountNumber = accountNumber;
        this.password = password;
        this.balance = 0.0;
    }

    // Default constructor
    public Account() {
        this.balance = 0.0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        Objects.requireNonNull(amount > 0,
                "Deposit amount must be greater than zero");

        balance += amount;
    }

    public void withdraw(double amount) {

        Objects.requireNonNull(amount > 0,
                "Withdrawal amount must be greater than zero");

        Objects.requireNonNull(amount <= balance,
                "Insufficient balance");

        balance -= amount;
    }

    public boolean checkPassword(String password) {
        return Objects.equals(this.password, password);
    }

    public void transferTo(Account receiver, double amount) {

        Objects.requireNonNull(receiver,
                "Receiver account cannot be null");

        Objects.requireNonNull(receiver != this,
                "Cannot transfer to the same account");

        withdraw(amount);
        receiver.deposit(amount);
    }
}