
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class IncidentCollectionTest {

    private AffectedSystem createSystem() {
        return new AffectedSystem(
                "SYS-001", "Office Server", "Server", "IT");
    }

    private Incident createIncident(String id) {
        return new Incident(
                id, "Phishing Email", "Phishing",
                IncidentSeverity.HIGH,
                "Suspicious email detected.", createSystem());
    }

    @Test
    void testAddIncident() {
        IncidentCollection collection = new IncidentCollection();

        assertTrue(collection.addIncident(createIncident("INC-001")));
        assertEquals(1, collection.size());
    }

    @Test
    void testAddMultipleIncidents() {
        IncidentCollection collection = new IncidentCollection();

        collection.addIncident(createIncident("INC-001"));
        collection.addIncident(createIncident("INC-002"));

        assertEquals(2, collection.size());
    }

    @Test
    void testRejectDuplicateId() {
        IncidentCollection collection = new IncidentCollection();

        collection.addIncident(createIncident("INC-001"));

        assertFalse(collection.addIncident(createIncident("INC-001")));
        assertEquals(1, collection.size());
    }

    @Test
    void testRejectNullIncident() {
        IncidentCollection collection = new IncidentCollection();

        assertThrows(IllegalArgumentException.class,
                () -> collection.addIncident(null));
    }

    @Test
    void testRetrieveIncident() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(createIncident("INC-001"));

        assertEquals("INC-001",
                collection.getById("INC-001").getId());
    }

    @Test
    void testMissingIncident() {
        IncidentCollection collection = new IncidentCollection();

        assertNull(collection.getById("INC-999"));
    }

    @Test
    void testRetrieveByIndex() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(createIncident("INC-001"));
        collection.addIncident(createIncident("INC-002"));

        assertEquals("INC-002", collection.getAt(1).getId());
    }

    @Test
    void testInvalidIndex() {
        IncidentCollection collection = new IncidentCollection();

        assertThrows(IndexOutOfBoundsException.class,
                () -> collection.getAt(0));
    }

    @Test
    void testUpdateIncident() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(createIncident("INC-001"));

        boolean updated = collection.updateIncident(
                "INC-001", "Updated Title", "Malware",
                IncidentSeverity.CRITICAL, "Updated description");

        assertTrue(updated);
        assertEquals("Updated Title",
                collection.getById("INC-001").getTitle());
        assertEquals(IncidentSeverity.CRITICAL,
                collection.getById("INC-001").getSeverity());
    }

    @Test
    void testUpdateMissingIncident() {
        IncidentCollection collection = new IncidentCollection();

        assertFalse(collection.updateIncident(
                "INC-999", "Title", "Type",
                IncidentSeverity.LOW, "Description"));
    }

    @Test
    void testRemoveFirstIncident() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(createIncident("INC-001"));
        collection.addIncident(createIncident("INC-002"));

        assertTrue(collection.removeIncident("INC-001"));
        assertEquals("INC-002", collection.getAt(0).getId());
    }

    @Test
    void testRemoveMiddleIncident() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(createIncident("INC-001"));
        collection.addIncident(createIncident("INC-002"));
        collection.addIncident(createIncident("INC-003"));

        assertTrue(collection.removeIncident("INC-002"));
        assertEquals(2, collection.size());
        assertEquals("INC-003", collection.getAt(1).getId());
    }

    @Test
    void testRemoveFinalIncident() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(createIncident("INC-001"));

        assertTrue(collection.removeIncident("INC-001"));
        assertTrue(collection.isEmpty());
    }

    @Test
    void testRemoveMissingIncident() {
        IncidentCollection collection = new IncidentCollection();

        assertFalse(collection.removeIncident("INC-999"));
    }

    @Test
    void testEmptyDisplay() {
        IncidentCollection collection = new IncidentCollection();

        assertEquals("No incidents registered.",
                collection.displayAll());
    }

    @Test
    void testCountBySeverity() {
        IncidentCollection collection = new IncidentCollection();

        collection.addIncident(createIncident("INC-001"));
        collection.addIncident(createIncident("INC-002"));

        assertEquals(2,
                collection.countBySeverity(IncidentSeverity.HIGH));
        assertEquals(0,
                collection.countBySeverity(IncidentSeverity.CRITICAL));
    }

    @Test
    void testGetAllIsReadOnly() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(createIncident("INC-001"));

        List<Incident> results = collection.getAll();

        assertThrows(UnsupportedOperationException.class,
                () -> results.clear());
    }

    @Test
    void testInvalidSearchId() {
        IncidentCollection collection = new IncidentCollection();

        assertThrows(IllegalArgumentException.class,
                () -> collection.getById(""));
    }
}
