package goodFriends;

import java.util.ArrayList;
import java.util.List;
public class TenantService {

    private List<Tenant> tenants = new ArrayList<>();

    public void registerTenant(Tenant tenant) {
        tenants.add(tenant);
    }

    public List<Tenant> getTenants() {
        return tenants;
    }

    public Tenant getTenantById(String tenantId) {

        for (Tenant tenant : tenants) {

            if (tenant.getTenantId().equals(tenantId)) {
                return tenant;
            }
        }

        return null;
    }
}
