package goodFriends;

import java.util.ArrayList;
import java.util.List;

public class ContributionService {
    private List<Contribution> contributions = new ArrayList<>();

    public void registerContribution(Contribution contribution) {
        contributions.add(contribution);
    }

    public List<Contribution> getContributions() {
        return contributions;
    }

}
