import BankAccount.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import BankAccount.Bank;
import BankAccount.Bank;
import static org.junit.jupiter.api.Assertions.*;

    public class BankTest {

        private Bank bank;
        private Account account1;
        private Account account2;

        @BeforeEach
        public void setUp() {

            bank = new Bank(
                    "GTB Bank",
                    "011",
                    "Lagos",
                    "08012345678"
            );

            account1 = new Account("12345", "Moses", "1234");

            account2 = new Account("67890", "John", "5678");

            bank.registerAccount(account1);
            bank.registerAccount(account2);
        }

        @Test
        public void testThatBankCanBeCreated() {
            assertNotNull(bank);
        }

        @Test
        public void testThatBankHasCorrectName() {
            assertEquals("First Bank", bank.getBankName());
        }

        @Test
        public void testThatBankHasCorrectCode() {
            assertEquals("011", bank.getBankCode());
        }

        @Test
        public void testThatBankHasCorrectAddress() {
            assertEquals("Lagos", bank.getBankAddress());
        }

        @Test
        public void testThatBankHasCorrectPhoneNumber() {
            assertEquals("08012345678", bank.getBankPhoneNumber());
        }

        @Test
        public void testThatBankCanRegisterAccount() {

            Account account3 = new Account(
                    "11111", "Peter", "2222"
            );

            boolean result = bank.registerAccount(account3);

            assertTrue(result);
            assertEquals(3, bank.getNumberOfAccounts());
        }

        @Test
        public void testThatBankCannotRegisterDuplicateAccount() {

            Account duplicate = new Account(
                    "12345", "Another Person", "9999"
            );

            boolean result = bank.registerAccount(duplicate);

            assertFalse(result);
            assertEquals(2, bank.getNumberOfAccounts());
        }

        @Test
        public void testThatBankCanFindAccount() {

            Account result = bank.findAccount("12345");

            assertNotNull(result);
            assertEquals("12345", result.getAccountNumber());
        }

        @Test
        public void testThatBankCannotFindNonExistingAccount() {

            Account result = bank.findAccount("99999");

            assertNull(result);
        }

        @Test
        public void testThatBankCanRemoveAccount() {

            boolean result = bank.removeAccount("12345");

            assertTrue(result);
            assertEquals(1, bank.getNumberOfAccounts());
        }

        @Test
        public void testThatBankCannotRemoveNonExistingAccount() {

            boolean result = bank.removeAccount("99999");

            assertFalse(result);
            assertEquals(2, bank.getNumberOfAccounts());
        }

        @Test
        public void testThatBankCanCountRegisteredAccounts() {

            assertEquals(2, bank.getNumberOfAccounts());
        }

        @Test
        public void testThatBankCanTransferMoneyBetweenAccounts() {

            account1.deposit(10000);

            boolean result = bank.transfer("12345", "67890", 3000);

            assertTrue(result);
            assertEquals(7000.0, account1.getBalance(), 0.001);
            assertEquals(3000.0, account2.getBalance(), 0.001);
        }

        @Test
        public void testThatBankCannotTransferMoreThanAvailableBalance() {
            account1.deposit(2000);
            boolean result = bank.transfer("12345", "67890", 5000);

            assertFalse(result);
            assertEquals(2000.0, account1.getBalance(), 0.001);
            assertEquals(0.0, account2.getBalance(), 0.001);
        }

        @Test
        public void testThatBankCannotTransferToNonExistingAccount() {
            account1.deposit(5000);
            boolean result = bank.transfer("12345", "99999", 2000);

            assertFalse(result);
            assertEquals(5000.0, account1.getBalance(), 0.001);
        }

        @Test
        public void testThatBankCannotTransferNegativeAmount() {
            account1.deposit(5000);
            boolean result = bank.transfer("12345", "67890", -2000);

            assertFalse(result);
            assertEquals(5000.0, account1.getBalance(), 0.001);
        }

        @Test
        public void testThatBankCannotTransferToSameAccount() {
            account1.deposit(5000);
            boolean result = bank.transfer("12345", "12345", 2000);

            assertFalse(result);
            assertEquals(5000.0, account1.getBalance(), 0.001);
        }

        @Test
        public void testThatInactiveAccountCannotSendMoney() {
            account1.deposit(5000);
            account1.deactivateAccount();

            boolean result = bank.transfer("12345", "67890", 2000);
            assertFalse(result);
            assertEquals(5000.0, account1.getBalance(), 0.001);
        }
    }

