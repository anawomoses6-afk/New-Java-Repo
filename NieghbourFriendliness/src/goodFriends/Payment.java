package goodFriends;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payments {

    private String paymentId;
    private String tenantId;
    private String contributionId;
    private BigDecimal amount;
    private LocalDateTime datePaid;

    public payment( String paymentId,String tenantId,
                    String contributionId, BigDecimal amount, LocalDateTime) {

        this.paymentId = paymentId;
        this.tenantId = tenantId;
        this.contributionId = contributionId;
        this.amount = amount;
        this.datePaid = datePaid;
    }
}
