package BankAccount;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private String bankName;
    private String bankCode;
    private String bankAddress;
    private String bankPhoneNumber;

    private List<Account> accounts;

    public Bank(String bankName, String bankCode,
                String bankAddress, String bankPhoneNumber) {

        this.bankName = bankName;
        this.bankCode = bankCode;
        this.bankAddress = bankAddress;
        this.bankPhoneNumber = bankPhoneNumber;

        this.accounts = new ArrayList<>();
    }

    public String getBankName() {
        return bankName;
    }

    public String getBankCode() {
        return bankCode;
    }

    public String getBankAddress() {
        return bankAddress;
    }

    public String getBankPhoneNumber() {
        return bankPhoneNumber;
    }

    public boolean registerAccount(Account account) {

        if (account == null) {
            return false;
        }

        if (findAccount(account.getAccountNumber()) != null) {
            return false;
        }

        accounts.add(account);

        return true;
    }

    public Account findAccount(String accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    public boolean removeAccount(String accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return false;
        }

        accounts.remove(account);

        return true;
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public boolean transfer(String senderAccountNumber,
                            String receiverAccountNumber,
                            double amount) {

        Account sender = findAccount(senderAccountNumber);

        Account receiver = findAccount(receiverAccountNumber);

        if (sender == null || receiver == null) {
            return false;
        }

        if (sender == receiver) {
            return false;
        }

        if (!sender.isActive() || !receiver.isActive()) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (amount > sender.getBalance()) {
            return false;
        }

        sender.withdraw(amount);

        receiver.deposit(amount);

        return true;
    }
}