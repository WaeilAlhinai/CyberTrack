
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class PriorityIncidentQueueTest {

    private Incident createIncident(String id, IncidentSeverity severity) {
        AffectedSystem system = new AffectedSystem(
                "SYS-" + id,
                "Test System",
                "Server",
                "IT"
        );

        return new Incident(
                id,
                "Incident " + id,
                "Cybersecurity",
                severity,
                "Test description",
                system
        );
    }

    @Test
    public void testEmptyQueue() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.pendingCount());
        assertNull(queue.peekNextIncident());
        assertNull(queue.processNextIncident());
    }

    @Test
    public void testCriticalIncidentComesFirst() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("1", IncidentSeverity.LOW));
        queue.submitIncident(createIncident("2", IncidentSeverity.CRITICAL));
        queue.submitIncident(createIncident("3", IncidentSeverity.MEDIUM));

        assertEquals(
                IncidentSeverity.CRITICAL,
                queue.peekNextIncident().getSeverity()
        );
    }

    @Test
    public void testSevenIncidentsPriorityOrder() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("1", IncidentSeverity.LOW));
        queue.submitIncident(createIncident("2", IncidentSeverity.HIGH));
        queue.submitIncident(createIncident("3", IncidentSeverity.CRITICAL));
        queue.submitIncident(createIncident("4", IncidentSeverity.MEDIUM));
        queue.submitIncident(createIncident("5", IncidentSeverity.HIGH));
        queue.submitIncident(createIncident("6", IncidentSeverity.LOW));
        queue.submitIncident(createIncident("7", IncidentSeverity.CRITICAL));

        List<Incident> result = queue.getPendingInPriorityOrder();

        assertEquals(7, result.size());
        assertEquals("3", result.get(0).getId());
        assertEquals("7", result.get(1).getId());
        assertEquals("2", result.get(2).getId());
        assertEquals("5", result.get(3).getId());
        assertEquals("4", result.get(4).getId());
        assertEquals("1", result.get(5).getId());
        assertEquals("6", result.get(6).getId());
    }

    @Test
    public void testEqualSeverityUsesArrivalOrder() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("A", IncidentSeverity.HIGH));
        queue.submitIncident(createIncident("B", IncidentSeverity.HIGH));
        queue.submitIncident(createIncident("C", IncidentSeverity.HIGH));

        assertEquals("A", queue.processNextIncident().getId());
        assertEquals("B", queue.processNextIncident().getId());
        assertEquals("C", queue.processNextIncident().getId());
    }

    @Test
    public void testAscendingInsertionOrder() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("1", IncidentSeverity.LOW));
        queue.submitIncident(createIncident("2", IncidentSeverity.MEDIUM));
        queue.submitIncident(createIncident("3", IncidentSeverity.HIGH));
        queue.submitIncident(createIncident("4", IncidentSeverity.CRITICAL));

        assertEquals(
                IncidentSeverity.CRITICAL,
                queue.processNextIncident().getSeverity()
        );
    }

    @Test
    public void testDescendingInsertionOrder() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("1", IncidentSeverity.CRITICAL));
        queue.submitIncident(createIncident("2", IncidentSeverity.HIGH));
        queue.submitIncident(createIncident("3", IncidentSeverity.MEDIUM));
        queue.submitIncident(createIncident("4", IncidentSeverity.LOW));

        assertEquals(
                IncidentSeverity.CRITICAL,
                queue.processNextIncident().getSeverity()
        );
    }

    @Test
    public void testRandomInsertionOrder() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        List<IncidentSeverity> values = new ArrayList<>(
                Arrays.asList(
                        IncidentSeverity.LOW,
                        IncidentSeverity.CRITICAL,
                        IncidentSeverity.MEDIUM,
                        IncidentSeverity.HIGH
                )
        );

        Collections.shuffle(values, new Random(42));

        for (int i = 0; i < values.size(); i++) {
            queue.submitIncident(
                    createIncident(String.valueOf(i), values.get(i))
            );
        }

        assertEquals(
                IncidentSeverity.CRITICAL,
                queue.peekNextIncident().getSeverity()
        );
    }

    @Test
    public void testPriorityUpdate() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("1", IncidentSeverity.LOW));
        queue.submitIncident(createIncident("2", IncidentSeverity.MEDIUM));

        assertTrue(queue.updatePriority("1", IncidentSeverity.CRITICAL));

        assertEquals("1", queue.peekNextIncident().getId());
        assertEquals(2, queue.pendingCount());
    }

    @Test
    public void testDuplicateIncidentRejected() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        Incident incident = createIncident("1", IncidentSeverity.HIGH);

        assertTrue(queue.submitIncident(incident));
        assertFalse(queue.submitIncident(incident));
        assertEquals(1, queue.pendingCount());
    }

    @Test
    public void testProcessingUpdatesStatus() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("1", IncidentSeverity.CRITICAL));

        Incident processed = queue.processNextIncident();

        assertEquals("IN_PROGRESS", processed.getStatus());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testPeekDoesNotRemoveIncident() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("1", IncidentSeverity.HIGH));

        assertNotNull(queue.peekNextIncident());
        assertEquals(1, queue.pendingCount());
    }

    @Test
    public void testPendingCount() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("1", IncidentSeverity.LOW));
        queue.submitIncident(createIncident("2", IncidentSeverity.HIGH));

        assertEquals(2, queue.pendingCount());

        queue.processNextIncident();

        assertEquals(1, queue.pendingCount());
    }

    @Test
    public void testClearQueue() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        queue.submitIncident(createIncident("1", IncidentSeverity.HIGH));
        queue.submitIncident(createIncident("2", IncidentSeverity.LOW));

        queue.clear();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.pendingCount());
    }

    @Test
    public void testUpdateUnknownIncident() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        assertFalse(
                queue.updatePriority("UNKNOWN", IncidentSeverity.CRITICAL)
        );
    }

    @Test
    public void testNullIncidentRejected() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();

        assertThrows(
                IllegalArgumentException.class,
                () -> queue.submitIncident(null)
        );
    }
}
