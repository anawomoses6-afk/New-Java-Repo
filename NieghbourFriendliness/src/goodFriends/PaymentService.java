package goodFriends;

import java.util.ArrayList;
import java.util.List;
public class PaymentService {

    private List<Payment> payments = new ArrayList<>();
    public List<Payment> getPayments() {
        return payments;
    }

    public Payment getPaymentById(String paymentId) {
        return payments.stream()
                .filter(payment -> payment.getPaymentId().equals(paymentId))
                .findFirst()
                .orElse(null);
    }

    public void recordPayment(Payment payment) {
        if (payment.getAmount().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            return;
        }

        for (Payment existingPayment : payments) {

            if (existingPayment.getPaymentId().equals(payment.getPaymentId())) {
                return;
            }
        }

        payments.add(payment);
    }
}