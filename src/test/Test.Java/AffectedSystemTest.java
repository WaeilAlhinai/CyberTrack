
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AffectedSystemTest {

    @Test
    void testValidConstruction() {
        AffectedSystem system = new AffectedSystem(
                "SYS-001", "Office Server", "Server", "IT");

        assertEquals("SYS-001", system.getSystemId());
        assertEquals("Office Server", system.getName());
    }

    @Test
    void testInvalidConstruction() {
        assertThrows(IllegalArgumentException.class, () ->
                new AffectedSystem("", "Server", "Server", "IT"));
    }

    @Test
    void testUpdateDetails() {
        AffectedSystem system = new AffectedSystem(
                "SYS-001", "Old Name", "Server", "IT");

        system.updateDetails("New Name", "Database", "Security");

        assertEquals("New Name", system.getName());
        assertEquals("Database", system.getSystemType());
        assertEquals("Security", system.getOwner());
    }

    @Test
    void testSystemEquality() {
        AffectedSystem first = new AffectedSystem(
                "SYS-001", "Server", "Server", "IT");

        AffectedSystem second = new AffectedSystem(
                "sys-001", "Different Name", "Laptop", "Security");

        assertEquals(first, second);
    }
}
