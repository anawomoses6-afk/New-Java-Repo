package goodFriends;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class TenantServiceTest {

    @Test
    public void testThatTenantCanBeRegistered() {
        TenantService tenantService = new TenantService();
        Tenant tenant = new Tenant(
                "T001",
                "John",
                "08012345678",
                "A101",
                "john@gmail.com"
        );

        tenantService.registerTenant(tenant);
        assertEquals(1, tenantService.getTenants().size());

    }


    @Test
    public void testThatTenantCanBeFoundById() {
        TenantService tenantService = new TenantService();

        Tenant tenant = new Tenant(
                "T001",
                "John",
                "08012345678",
                "A101",
                "john@gmail.com"
        );

        tenantService.registerTenant(tenant);
        Tenant foundTenant = tenantService.getTenantById("T001");

        assertEquals("John", foundTenant.getFullName());
    }


    @Test
    public void testThatNullIsReturnedWhenTenantDoesNotExist() {
        TenantService tenantService = new TenantService();

        Tenant foundTenant = tenantService.getTenantById("T999");
        assertEquals(null, foundTenant);
    }


}