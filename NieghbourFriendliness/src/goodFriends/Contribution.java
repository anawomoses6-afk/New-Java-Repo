package goodFriends;

import java.math.BigDecimal;
public class Contribution {

    private String contributionId;
    private String contributionName;
    private String description;
    private BigDecimal amount;
    private ContributionType contributionType;

    public Contribution(
            String contributionId,
            String contributionName,
            String description,
            BigDecimal amount,
            ContributionType contributionType) {

        this.contributionId = contributionId;
        this.contributionName = contributionName;
        this.description = description;
        this.amount = amount;
        this.contributionType = contributionType;
    }

    public String getContributionId() {
        return contributionId;
    }

    public void setContributionId(String contributionId) {
        this.contributionId = contributionId;
    }

    public String getContributionName() {
        return contributionName;
    }

    public void setContributionName(String contributionName) {
        this.contributionName = contributionName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public ContributionType getContributionType() {
        return contributionType;
    }

    public void setContributionType(ContributionType contributionType) {
        this.contributionType = contributionType;
    }
}