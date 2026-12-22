import BankAccount.Account;
import BankAccount.Bank;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import BankAccount.ATM;
import static org.junit.jupiter.api.Assertions.*;

public class ATMTest {

    private ATM atm;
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
        atm = new ATM(bank, "ATM001", "Lagos");
    }


    @Test
    public void testThatATMCanBeCreated() {
        assertNotNull(atm);
    }

    @Test
    public void testThatATMHasCorrectId() {
        assertEquals("ATM001", atm.getAtmId());
    }

    @Test
    public void testThatATMHasCorrectLocation() {
        assertEquals("Lagos", atm.getAtmLocation());
    }

    @Test
    public void testThatCustomerCanLogin() {
        boolean result = atm.login("12345", "1234");
        assertTrue(result);
        assertTrue(atm.isLoggedIn());
    }

    @Test
    public void testThatCustomerCannotLoginWithIncorrectPassword() {
        boolean result = atm.login("12345", "9999");
        assertFalse(result);
        assertFalse(atm.isLoggedIn());
    }

    @Test
    public void testThatCustomerCannotLoginWithWrongAccountNumber() {
        boolean result = atm.login("99999", "1234");
        assertFalse(result);
        assertFalse(atm.isLoggedIn());
    }

    @Test
    public void testThatInactiveAccountCannotLogin() {
        account1.deactivateAccount();
        boolean result = atm.login("12345", "1234");
        assertFalse(result);
        assertFalse(atm.isLoggedIn());
    }

    @Test
    public void testThatCustomerCanLogout() {
        atm.login("12345", "1234");
        atm.logout();
        assertFalse(atm.isLoggedIn());
    }

    @Test
    public void testThatATMCanIdentifyLoggedInCustomer() {
        atm.login("12345", "1234");
        assertEquals(account1, atm.getCurrentAccount());
    }

    @Test
    public void testThatATMCanCheckAccountBalance() {
        account1.deposit(5000);
        atm.login("12345", "1234");

        assertEquals(5000.0, atm.checkBalance(), 0.001);
    }

    @Test
    public void testThatCustomerCanDepositMoneyThroughATM() {
        atm.login("12345", "1234");
        boolean result = atm.deposit(5000);
        assertTrue(result);
        assertEquals(5000.0, account1.getBalance(), 0.001);
    }

    @Test
    public void testThatCustomerCanWithdrawMoneyThroughATM() {
        account1.deposit(10000);
        atm.login("12345", "1234");

        boolean result = atm.withdraw(3000);
        assertTrue(result);
        assertEquals(7000.0, account1.getBalance(), 0.001);
    }

    @Test
    public void testThatCustomerCannotWithdrawMoreThanBalance() {
        account1.deposit(2000);
        atm.login("12345", "1234");
        boolean result = atm.withdraw(5000);
        assertFalse(result);
        assertEquals(2000.0, account1.getBalance(), 0.001);
    }

    @Test
    public void testThatCustomerCanTransferMoneyThroughATM() {
        account1.deposit(10000);
        atm.login("12345", "1234");
        boolean result = atm.transfer("67890", 3000);

        assertTrue(result);
        assertEquals(7000.0, account1.getBalance(), 0.001);
        assertEquals(3000.0, account2.getBalance(), 0.001);
    }

    @Test
    public void testThatCustomerCannotTransferToNonExistingAccount() {
        account1.deposit(5000);
        atm.login("12345", "1234");
        boolean result = atm.transfer("99999", 2000);
        assertFalse(result);
        assertEquals(5000.0, account1.getBalance(), 0.001);
    }

    @Test
    public void testThatCustomerCanChangePasswordThroughATM() {
        atm.login("12345", "1234");
        boolean result = atm.changePassword("1234", "5678");
        assertTrue(result);
        assertTrue(account1.validatePassword("5678"));
    }

    @Test
    public void testThatCustomerCannotChangePasswordWithWrongOldPassword() {
        atm.login("12345", "1234");
        boolean result = atm.changePassword("9999", "5678");

        assertFalse(result);
        assertTrue(account1.validatePassword("1234"));
    }

    @Test
    public void testThatCustomerCannotPerformTransactionWithoutLogin() {
        assertThrows(
                NullPointerException.class,
                () -> atm.checkBalance()
        );
    }
}