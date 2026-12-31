package goodFriends;

import java.math.BigDecimal;
import java.time.LocalDateTime;
public class Payment {

    private String paymentId;
    private String tenantId;
    private String contributionId;
    private BigDecimal amount;
    private LocalDateTime datePaid;

    public Payment(String paymentId, String tenantId,
                   String contributionId, BigDecimal amount,
                   LocalDateTime datePaid) {

        this.paymentId = paymentId;
        this.tenantId = tenantId;
        this.contributionId = contributionId;
        this.amount = amount;
        this.datePaid = datePaid;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getContributionId() {
        return contributionId;
    }

    public void setContributionId(String contributionId) {
        this.contributionId = contributionId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getDatePaid() {
        return datePaid;
    }

    public void setDatePaid(LocalDateTime datePaid) {
        this.datePaid = datePaid;
    }
}