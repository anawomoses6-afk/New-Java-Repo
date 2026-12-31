package goodFriends;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PaymentTest {

    @Test
    public void testThatPaymentCanBeCreated() {
        LocalDateTime paymentDate = LocalDateTime.now();
        Payment payment = new Payment(
                "P001",
                "T001",
                "C001",
                new BigDecimal("5000"),
                paymentDate
        );

        assertEquals("P001", payment.getPaymentId());
        assertEquals("T001", payment.getTenantId());
        assertEquals("C001", payment.getContributionId());
        assertEquals(new BigDecimal("5000"), payment.getAmount());
        assertEquals(paymentDate, payment.getDatePaid());
    }

    @Test
    public void testThatPaymentIdCanBeUpdated() {
        Payment payment = new Payment(
                "P001", "T001", "C001",
                new BigDecimal("5000"), LocalDateTime.now()
        );

        payment.setPaymentId("P002");
        assertEquals("P002", payment.getPaymentId());
    }

    @Test
    public void testThatTenantIdCanBeUpdated() {
        Payment payment = new Payment(
                "P001", "T001", "C001",
                new BigDecimal("5000"), LocalDateTime.now()
        );

        payment.setTenantId("T002");
        assertEquals("T002", payment.getTenantId());
    }

    @Test
    public void testThatContributionIdCanBeUpdated() {
        Payment payment = new Payment(
                "P001", "T001", "C001",
                new BigDecimal("5000"), LocalDateTime.now()
        );

        payment.setContributionId("C002");
        assertEquals("C002", payment.getContributionId());
    }

    @Test
    public void testThatAmountCanBeUpdated() {
        Payment payment = new Payment(
                "P001", "T001", "C001",
                new BigDecimal("5000"), LocalDateTime.now()
        );

        payment.setAmount(new BigDecimal("7000"));
        assertEquals(new BigDecimal("7000"), payment.getAmount());
    }

    @Test
    public void testThatPaymentDateCanBeUpdated() {
        Payment payment = new Payment(
                "P001", "T001", "C001",
                new BigDecimal("5000"), LocalDateTime.now()
        );

        LocalDateTime newPaymentDate = LocalDateTime.now().plusDays(1);
        payment.setDatePaid(newPaymentDate);
        assertEquals(newPaymentDate, payment.getDatePaid());
    }
}