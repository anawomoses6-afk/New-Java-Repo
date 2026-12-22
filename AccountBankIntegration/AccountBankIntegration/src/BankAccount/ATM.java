package BankAccount;

import BankAccount.ATM;
import BankAccount.Account;
import BankAccount.Bank;
import java.util.Objects;

    public class ATM {

        private Bank bank;
        private Account currentAccount;

        private String atmId;
        private String atmLocation;

        public ATM(Bank bank, String atmId, String atmLocation) {

            this.bank = bank;
            this.atmId = atmId;
            this.atmLocation = atmLocation;
        }

        public String getAtmId() {
            return atmId;
        }

        public String getAtmLocation() {
            return atmLocation;
        }

        public boolean login(String accountNumber, String password) {

            currentAccount = bank.findAccount(accountNumber);

            return currentAccount != null
                    && currentAccount.isActive()
                    && currentAccount.validatePassword(password);
        }

        public void logout() {
            currentAccount = null;
        }

        public boolean isLoggedIn() {
            return currentAccount != null;
        }

        public Account getCurrentAccount() {
            return currentAccount;
        }

        public double checkBalance() {
            return Objects.requireNonNull(
                    currentAccount, "Please log in first"
            ).getBalance();
        }

        public boolean deposit(double amount) {
            return Objects.requireNonNull(
                    currentAccount, "Please log in first"
            ).deposit(amount);
        }

        public boolean withdraw(double amount) {
            return Objects.requireNonNull(
                    currentAccount, "Please log in first"
            ).withdraw(amount);
        }

        public boolean transfer(String receiverAccount, double amount) {

            return Objects.requireNonNull(
                    currentAccount, "Please log in first"
            ).isActive()
                    && bank.transfer(
                    currentAccount.getAccountNumber(),
                    receiverAccount,
                    amount
            );
        }

        public boolean changePassword(String oldPassword,
                                      String newPassword) {

            return Objects.requireNonNull(
                    currentAccount, "Please log in first"
            ).changePassword(oldPassword, newPassword);
        }
    }

