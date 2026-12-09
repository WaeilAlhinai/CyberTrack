
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IncidentQueueTest {

    private Incident createIncident(String id) {
        return new Incident(
                id,
                "Test Incident",
                "Security",
                IncidentSeverity.HIGH,
                "Test description",
                new AffectedSystem(
                        "SYS-001",
                        "Test System",
                        "Server",
                        "IT Department"
                )
        );
    }

    @Test
    void testNewQueueIsEmpty() {
        IncidentQueue queue = new IncidentQueue();
        assertTrue(queue.isEmpty());
    }

    @Test
    void testEnqueueOneIncident() {
        IncidentQueue queue = new IncidentQueue();
        queue.enqueue(createIncident("INC-001"));
        assertEquals(1, queue.size());
    }

    @Test
    void testEnqueueMultipleIncidents() {
        IncidentQueue queue = new IncidentQueue();
        queue.enqueue(createIncident("INC-001"));
        queue.enqueue(createIncident("INC-002"));
        queue.enqueue(createIncident("INC-003"));
        assertEquals(3, queue.size());
    }

    @Test
    void testPeekReturnsOldestIncident() {
        IncidentQueue queue = new IncidentQueue();
        queue.enqueue(createIncident("INC-001"));
        queue.enqueue(createIncident("INC-002"));

        assertEquals("INC-001", queue.peekNext().getId());
        assertEquals(2, queue.size());
    }

    @Test
    void testFourIncidentsFollowFifoOrder() {
        IncidentQueue queue = new IncidentQueue();

        for (int i = 1; i <= 4; i++) {
            queue.enqueue(createIncident("INC-00" + i));
        }

        for (int i = 1; i <= 4; i++) {
            assertEquals("INC-00" + i,
                    queue.processNext().getId());
        }

        assertTrue(queue.isEmpty());
    }

    @Test
    void testProcessReducesSize() {
        IncidentQueue queue = new IncidentQueue();
        queue.enqueue(createIncident("INC-001"));
        queue.enqueue(createIncident("INC-002"));

        queue.processNext();

        assertEquals(1, queue.size());
    }

    @Test
    void testProcessingUpdatesIncidentStatus() {
        IncidentQueue queue = new IncidentQueue();
        Incident incident = createIncident("INC-001");

        queue.enqueue(incident);
        queue.processNext();

        assertEquals("In Progress", incident.getStatus());
    }

    @Test
    void testProcessingFinalIncidentEmptiesQueue() {
        IncidentQueue queue = new IncidentQueue();
        queue.enqueue(createIncident("INC-001"));

        queue.processNext();

        assertTrue(queue.isEmpty());
    }

    @Test
    void testEmptyQueueReturnsNull() {
        IncidentQueue queue = new IncidentQueue();

        assertNull(queue.peekNext());
        assertNull(queue.processNext());
    }

    @Test
    void testDuplicateIncidentIdIsRejected() {
        IncidentQueue queue = new IncidentQueue();
        queue.enqueue(createIncident("INC-001"));

        assertThrows(IllegalArgumentException.class,
                () -> queue.enqueue(createIncident("INC-001")));
    }

    @Test
    void testNullIncidentIsRejected() {
        IncidentQueue queue = new IncidentQueue();

        assertThrows(IllegalArgumentException.class,
                () -> queue.enqueue(null));
    }

    @Test
    void testClearRemovesAllIncidents() {
        IncidentQueue queue = new IncidentQueue();
        queue.enqueue(createIncident("INC-001"));
        queue.enqueue(createIncident("INC-002"));

        queue.clear();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }
}
