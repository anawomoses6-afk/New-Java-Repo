package goodFriends;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContributionTest {


    @Test
    public void testThatContributionCanBeCreated() {
        Contribution contribution = new Contribution(
                "C001",
                "Security",
                "Monthly security contribution",
                new BigDecimal("5000"),
                ContributionType.SECURITY
        );

        assertEquals("C001", contribution.getContributionId());
        assertEquals("Security", contribution.getContributionName());
        assertEquals("Monthly security contribution", contribution.getDescription());
        assertEquals(new BigDecimal("5000"), contribution.getAmount());
        assertEquals(ContributionType.SECURITY, contribution.getContributionType());
    }

    @Test
    public void testThatContributionIdCanBeUpdated() {
        Contribution contribution = new Contribution(
                "C001", "Security", "Monthly security contribution",
                new BigDecimal("5000"), ContributionType.SECURITY
        );

        contribution.setContributionId("C002");
        assertEquals("C002", contribution.getContributionId());
    }

    @Test
    public void testThatContributionNameCanBeUpdated() {
        Contribution contribution = new Contribution(
                "C001", "Security", "Monthly security contribution",
                new BigDecimal("5000"), ContributionType.SECURITY
        );

        contribution.setContributionName("Water");
        assertEquals("Water", contribution.getContributionName());
    }

    @Test
    public void testThatDescriptionCanBeUpdated() {
        Contribution contribution = new Contribution(
                "C001", "Security", "Monthly security contribution",
                new BigDecimal("5000"), ContributionType.SECURITY
        );

        contribution.setDescription("Monthly water contribution");
        assertEquals("Monthly water contribution", contribution.getDescription());
    }


    @Test
    public void testThatAmountCanBeUpdated() {
        Contribution contribution = new Contribution(
                "C001", "Security", "Monthly security contribution",
                new BigDecimal("5000"), ContributionType.SECURITY
        );

        contribution.setAmount(new BigDecimal("7000"));
        assertEquals(new BigDecimal("7000"), contribution.getAmount());
    }


    @Test
    public void testThatContributionTypeCanBeUpdated() {
        Contribution contribution = new Contribution(
                "C001", "Security", "Monthly security contribution",
                new BigDecimal("5000"), ContributionType.SECURITY
        );

        contribution.setContributionType(ContributionType.WATER);
        assertEquals(ContributionType.WATER, contribution.getContributionType());
    }




}
