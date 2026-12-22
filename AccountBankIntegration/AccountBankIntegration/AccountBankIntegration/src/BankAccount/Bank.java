package BankAccount;

import java.util.HashMap;
import java.util.Map;
public class Bank {

    private String bankName;
    private String bankCode;
    private String bankAddress;
    private String bankPhoneNumber;

    private Map<String, Account> accounts;


    public Bank(String bankName, String bankCode,
                String bankAddress, String bankPhoneNumber) {

        this.bankName = bankName;
        this.bankCode = bankCode;
        this.bankAddress = bankAddress;
        this.bankPhoneNumber = bankPhoneNumber;
        this.accounts = new HashMap<>();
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

        return accounts.putIfAbsent(
                account.getAccountNumber(), account
        ) == null;
    }


    public Account findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }


    public boolean removeAccount(String accountNumber) {
        return accounts.remove(accountNumber) != null;
    }


    public int getNumberOfAccounts() {
        return accounts.size();
    }


   public boolean transfer(String senderAccount,
                            String receiverAccount,
                            double amount) {

        Account sender = findAccount(senderAccount);
        Account receiver = findAccount(receiverAccount);

        return sender != null
                && receiver != null
                && sender != receiver
                && sender.isActive()
                && receiver.isActive()
                && amount > 0
                && sender.withdraw(amount)
                && receiver.deposit(amount);
    }
}