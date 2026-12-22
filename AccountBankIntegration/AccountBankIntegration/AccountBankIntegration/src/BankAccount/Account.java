package BankAccount;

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

        public boolean validatePassword(String password) {
            return this.password.equals(password);
        }

        public boolean deposit(double amount) {
            return active && amount > 0 && addMoney(amount);
        }

        private boolean addMoney(double amount) {
            balance += amount;
            return true;
        }

        public boolean withdraw(double amount) {
            return active && amount > 0
                    && amount <= balance && removeMoney(amount);
        }

        private boolean removeMoney(double amount) {
            balance -= amount;
            return true;
        }

        public boolean changePassword(String oldPassword, String newPassword) {
            return validatePassword(oldPassword)
                    && newPassword != null
                    && !newPassword.isBlank()
                    && updatePassword(newPassword);
        }

        private boolean updatePassword(String newPassword) {
            password = newPassword;
            return true;
        }

        public void deactivateAccount() {
            active = false;
        }

        public void activateAccount() {
            active = true;
        }
    }

