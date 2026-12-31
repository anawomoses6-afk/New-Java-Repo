package goodFriends;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContributionServiceTest {

    @Test
    public void testThatContributionCanBeRegistered() {
        ContributionService contributionService = new ContributionService();
        Contribution contribution = new Contribution(
                "C001",
                "Security Levy",
                "Monthly security contribution",
                new BigDecimal("5000"),
                ContributionType.SECURITY
        );

        contributionService.registerContribution(contribution);
        assertEquals(1, contributionService.getContributions().size());
    }

    @Test
    public void testThatAllContributionsCanBeRetrieved() {
        ContributionService contributionService = new ContributionService();
        Contribution contributionOne = new Contribution(
                "C001",
                "Security Levy",
                "Monthly security contribution",
                new BigDecimal("5000"),
                ContributionType.SECURITY
        );

        Contribution contributionTwo = new Contribution(
                "C002",
                "Water Levy",
                "Monthly water contribution",
                new BigDecimal("2000"),
                ContributionType.WATER
        );
        contributionService.registerContribution(contributionOne);
        contributionService.registerContribution(contributionTwo);

        assertEquals(2, contributionService.getContributions().size());
    }


    @Test
    public void testThatElectricityLevyCanBeRegistered() {
        ContributionService contributionService = new ContributionService();

        Contribution contribution = new Contribution(
                "C003",
                "Electricity Levy",
                "Monthly electricity contribution",
                new BigDecimal("3000"),
                ContributionType.ELECTRICITY
        );

        contributionService.registerContribution(contribution);
        assertEquals(ContributionType.ELECTRICITY,
                contributionService.getContributions().get(0).getContributionType());
    }

    @Test
    public void testThatMaintenanceLevyCanBeRegistered() {
        ContributionService contributionService = new ContributionService();

        Contribution contribution = new Contribution(
                "C004",
                "Maintenance Levy",
                "Monthly building maintenance contribution",
                new BigDecimal("2500"),
                ContributionType.MAINTENANCE
        );

        contributionService.registerContribution(contribution);
        assertEquals(ContributionType.MAINTENANCE,
                contributionService.getContributions().get(0).getContributionType());
    }

    @Test
    public void testThatSanitationLevyCanBeRegistered() {
        ContributionService contributionService = new ContributionService();

        Contribution contribution = new Contribution(
                "C005",
                "Sanitation Levy",
                "Monthly sanitation contribution",
                new BigDecimal("1500"),
                ContributionType.SANITATION
        );

        contributionService.registerContribution(contribution);
        assertEquals(ContributionType.SANITATION,
                contributionService.getContributions().get(0).getContributionType());
    }

    @Test
    public void testThatCommunityDevelopmentLevyCanBeRegistered() {
        ContributionService contributionService = new ContributionService();

        Contribution contribution = new Contribution(
                "C006",
                "Community Development Levy",
                "Community development contribution",
                new BigDecimal("4000"),
                ContributionType.COMMUNITY_DEVELOPMENT
        );

        contributionService.registerContribution(contribution);
        assertEquals(ContributionType.COMMUNITY_DEVELOPMENT,
                contributionService.getContributions().get(0).getContributionType());
    }

}

