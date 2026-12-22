import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    private Account account;

    @BeforeEach
    public void setup() {
        account = new Account("0073088793", "085213");
    }

    @Test
    public void testThatTheAccountIsCreated() {
        assertNotNull(account);
    }

    @Test
    public void testThatAccountCanHaveAccountNumber() {
        assertEquals("0073088793", account.getAccountNumber());
    }

    @Test
    public void testThatAccountStartsWithZeroBalance() {
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCanDepositMoney() {
        account.deposit(5000);

        assertEquals(5000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCanDepositMoneyMultipleTimes() {
        account.deposit(5000);
        account.deposit(5000);

        assertEquals(10000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCannotAcceptInvalidDeposits() {

        assertThrows(IllegalArgumentException.class,
                new Executable() {
                    @Override
                    public void execute() {
                        account.deposit(0);
                    }
                });

        assertThrows(IllegalArgumentException.class,
                new Executable() {
                    @Override
                    public void execute() {
                        account.deposit(-5000);
                    }
                });
    }

    @Test
    public void testThatWrongPasswordReturnsFalse() {
        assertFalse(account.checkPassword("wrong123"));
    }

    @Test
    public void testThatCorrectPasswordReturnsTrue() {
        assertTrue(account.checkPassword("085213"));
    }

    @Test
    public void testThatTheAccountCanWithdrawMoney() {
        account.deposit(10000);
        account.withdraw(5000);

        assertEquals(5000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCannotWithdrawInvalidAmount() {

        account.deposit(5000);

        assertThrows(IllegalArgumentException.class,
                new Executable() {
                    @Override
                    public void execute() {
                        account.withdraw(0);
                    }
                });

        assertThrows(IllegalArgumentException.class,
                new Executable() {
                    @Override
                    public void execute() {
                        account.withdraw(-2000);
                    }
                });

        assertThrows(IllegalArgumentException.class,
                new Executable() {
                    @Override
                    public void execute() {
                        account.withdraw(6000);
                    }
                });

        assertEquals(5000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCanTransferMoney() {

        Account receiver = new Account("0987654321", "332456");

        account.deposit(10000);

        account.transferTo(receiver, 3000);

        assertEquals(7000.0, account.getBalance(), 0.001);
        assertEquals(3000.0, receiver.getBalance(), 0.001);
    }
}
