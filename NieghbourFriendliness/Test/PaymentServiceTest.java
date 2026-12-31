package goodFriends;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PaymentServiceTest {

    @Test
    public void testThatPaymentCanBeRecorded() {
        PaymentService paymentService = new PaymentService();
        Payment payment = new Payment(
                "P001",
                "T001",
                "C001",
                new BigDecimal("5000"),
                LocalDateTime.now()
        );

        paymentService.recordPayment(payment);
        assertEquals(1, paymentService.getPayments().size());
    }

    @Test
    public void testThatPaymentCanBeRetrievedById() {
        PaymentService paymentService = new PaymentService();
        Payment payment = new Payment(
                "P001",
                "T001",
                "C001",
                new BigDecimal("5000"),
                LocalDateTime.now()
        );

        paymentService.recordPayment(payment);
        Payment retrievedPayment = paymentService.getPaymentById("P001");
        assertEquals(payment, retrievedPayment);
    }

    @Test
    public void testThatPaymentIdMustBeUnique() {
        PaymentService paymentService = new PaymentService();
        Payment firstPayment = new Payment(
                "P001",
                "T001",
                "C001",
                new BigDecimal("5000"),
                LocalDateTime.now()
        );

        Payment secondPayment = new Payment(
                "P001",
                "T002",
                "C002",
                new BigDecimal("3000"),
                LocalDateTime.now()
        );

        paymentService.recordPayment(firstPayment);
        paymentService.recordPayment(secondPayment);

        assertEquals(1, paymentService.getPayments().size());
    }

    @Test
    public void testThatPaymentAmountCannotBeZero() {
        PaymentService paymentService = new PaymentService();
        Payment payment = new Payment(
                "P002",
                "T001",
                "C001",
                new BigDecimal("0"),
                LocalDateTime.now()
        );

        paymentService.recordPayment(payment);
        assertEquals(0, paymentService.getPayments().size());
    }

    @Test
    public void testThatPaymentAmountCannotBeNegative() {
        PaymentService paymentService = new PaymentService();
        Payment payment = new Payment(
                "P003",
                "T001",
                "C001",
                new BigDecimal("-500"),
                LocalDateTime.now()
        );

        paymentService.recordPayment(payment);
        assertEquals(0, paymentService.getPayments().size());
    }

    @Test
    public void testThatNullIsReturnedWhenPaymentDoesNotExist() {
        PaymentService paymentService = new PaymentService();

        Payment foundPayment = paymentService.getPaymentById("P999");

        assertEquals(null, foundPayment);
    }
}