
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ReleaseIntegrationTest {

    private AffectedSystem createSystem(String id) {
        return new AffectedSystem(
                id, "Test System", "Other", "Unassigned"
        );
    }

    private Incident createIncident(
            String id, IncidentSeverity severity) {
        return new Incident(
                id,
                "Test Incident",
                "Security",
                severity,
                "Test description",
                createSystem("SYS-" + id)
        );
    }

    @Test
    void collectionAddUpdatesAllIndexes() {
        IncidentCollection collection = new IncidentCollection();
        Incident incident = createIncident("INC-101", IncidentSeverity.HIGH);

        assertTrue(collection.addIncident(incident));
        assertSame(incident, collection.getById("INC-101"));
        assertSame(incident, collection.getFromTree("INC-101"));
    }

    @Test
    void collectionLookupIgnoresIdCaseAndWhitespace() {
        IncidentCollection collection = new IncidentCollection();
        Incident incident = createIncident("INC-102", IncidentSeverity.LOW);
        collection.addIncident(incident);

        assertSame(incident, collection.getById(" inc-102 "));
    }

    @Test
    void collectionRejectsDuplicateIds() {
        IncidentCollection collection = new IncidentCollection();

        assertTrue(collection.addIncident(
                createIncident("INC-103", IncidentSeverity.LOW)));

        assertFalse(collection.addIncident(
                createIncident("inc-103", IncidentSeverity.HIGH)));

        assertEquals(1, collection.getAll().size());
    }

    @Test
    void collectionUpdateChangesIncidentDetails() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(
                createIncident("INC-104", IncidentSeverity.LOW));

        assertTrue(collection.updateIncident(
                "INC-104",
                "Updated Incident",
                "Phishing",
                IncidentSeverity.CRITICAL,
                "Updated description"
        ));

        assertEquals(
                IncidentSeverity.CRITICAL,
                collection.getById("INC-104").getSeverity()
        );
    }

    @Test
    void collectionRemovalUpdatesListMapAndTree() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(
                createIncident("INC-105", IncidentSeverity.HIGH));

        assertTrue(collection.removeIncident("INC-105"));

        assertTrue(collection.getAll().isEmpty());
        assertNull(collection.getById("INC-105"));
        assertFalse(collection.treeContains("INC-105"));
        assertEquals(0, collection.getTreeSize());
    }

    @Test
    void collectionDoesNotAllowExternalListModification() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(
                createIncident("INC-106", IncidentSeverity.MEDIUM));

        assertThrows(
                UnsupportedOperationException.class,
                () -> collection.getAll().clear()
        );
    }

    @Test
    void fifoQueueProcessesIncidentsInArrivalOrder() {
        IncidentQueue queue = new IncidentQueue();
        Incident first = createIncident("INC-107", IncidentSeverity.LOW);
        Incident second = createIncident("INC-108", IncidentSeverity.CRITICAL);

        queue.enqueue(first);
        queue.enqueue(second);

        assertSame(first, queue.processNext());
        assertSame(second, queue.processNext());
        assertTrue(queue.isEmpty());
    }

    @Test
    void fifoQueueEmptyProcessingReturnsNull() {
        IncidentQueue queue = new IncidentQueue();

        assertNull(queue.peekNext());
        assertNull(queue.processNext());
        assertEquals(0, queue.size());
    }

    @Test
    void priorityQueueProcessesCriticalBeforeLow() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();
        Incident low = createIncident("INC-109", IncidentSeverity.LOW);
        Incident critical = createIncident("INC-110", IncidentSeverity.CRITICAL);

        queue.submitIncident(low);
        queue.submitIncident(critical);

        assertSame(critical, queue.processNextIncident());
        assertSame(low, queue.processNextIncident());
        assertTrue(queue.isEmpty());
    }

    @Test
    void priorityQueuePreservesArrivalOrderForEqualSeverity() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();
        Incident first = createIncident("INC-111", IncidentSeverity.HIGH);
        Incident second = createIncident("INC-112", IncidentSeverity.HIGH);

        queue.submitIncident(first);
        queue.submitIncident(second);

        assertSame(first, queue.processNextIncident());
        assertSame(second, queue.processNextIncident());
    }

    @Test
    void priorityUpdateChangesNextIncident() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();
        Incident first = createIncident("INC-113", IncidentSeverity.LOW);
        Incident second = createIncident("INC-114", IncidentSeverity.HIGH);

        queue.submitIncident(first);
        queue.submitIncident(second);

        assertTrue(queue.updatePriority("INC-113", IncidentSeverity.CRITICAL));
        assertSame(first, queue.peekNextIncident());
    }

    @Test
    void priorityQueueRejectsDuplicatePendingIncident() {
        PriorityIncidentQueue queue = new PriorityIncidentQueue();
        Incident incident = createIncident("INC-115", IncidentSeverity.MEDIUM);

        assertTrue(queue.submitIncident(incident));
        assertFalse(queue.submitIncident(
                createIncident("INC-115", IncidentSeverity.HIGH)));

        assertEquals(1, queue.pendingCount());
    }
}
