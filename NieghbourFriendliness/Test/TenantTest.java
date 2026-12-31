package goodFriends;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class TenantTest {

    @Test
    public void testThatTenantCanBeCreated() {

        Tenant tenant = new Tenant(
                "T001",
                "John",
                "08012345678",
                "A101",
                "john@gmail.com"
        );

        assertEquals("T001", tenant.getTenantId());
        assertEquals("John", tenant.getFullName());
        assertEquals("08012345678", tenant.getPhoneNumber());
        assertEquals("A101", tenant.getRoomNumber());
        assertEquals("john@gmail.com", tenant.getEmail());
    }

    @Test
    public void testThatTenantNameCanBeUpdated() {

        Tenant tenant = new Tenant(
                "T001", "John", "08012345678",
                "A101", "john@gmail.com"
        );

        tenant.setFullName("Peter");

        assertEquals("Peter", tenant.getFullName());
    }

    @Test
    public void testThatTenantIdCanBeUpdated() {

        Tenant tenant = new Tenant(
                "T001", "John", "08012345678",
                "A101", "john@gmail.com"
        );

        tenant.setTenantId("T002");
        assertEquals("T002", tenant.getTenantId());
    }

    @Test
    public void testThatPhoneNumberCanBeUpdated() {

        Tenant tenant = new Tenant(
                "T001", "John", "08012345678",
                "A101", "john@gmail.com"
        );

        tenant.setPhoneNumber("08098765432");
        assertEquals("08098765432", tenant.getPhoneNumber());
    }

    @Test
    public void testThatRoomNumberCanBeUpdated() {

        Tenant tenant = new Tenant(
                "T001", "John", "08012345678",
                "A101", "john@gmail.com"
        );

        tenant.setRoomNumber("A105");
        assertEquals("A105", tenant.getRoomNumber());
    }

    @Test
    public void testThatEmailCanBeUpdated() {

        Tenant tenant = new Tenant(
                "T001", "John", "08012345678",
                "A101", "john@gmail.com"
        );

        tenant.setEmail("peter@gmail.com");
        assertEquals("peter@gmail.com", tenant.getEmail());
    }
}