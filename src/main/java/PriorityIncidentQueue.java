
import java.util.*;

public class PriorityIncidentQueue {

    private static class QueueEntry {
        private final Incident incident;
        private final long sequence;

        public QueueEntry(Incident incident, long sequence) {
            this.incident = incident;
            this.sequence = sequence;
        }
    }

    private final PriorityQueue<QueueEntry> queue;
    private final Map<String, QueueEntry> pendingIncidents;
    private long nextSequence;

    public PriorityIncidentQueue() {
        queue = new PriorityQueue<>(
                Comparator
                        .comparingInt((QueueEntry entry) ->
                                entry.incident.getSeverity().ordinal())
                        .thenComparingLong(entry -> entry.sequence)
                        .thenComparing(entry ->
                                        entry.incident.getId(),
                                String.CASE_INSENSITIVE_ORDER)
        );

        pendingIncidents = new HashMap<>();
        nextSequence = 0;
    }

    public boolean submitIncident(Incident incident) {
        if (incident == null || incident.getId() == null
                || incident.getId().isBlank()) {
            throw new IllegalArgumentException("Invalid incident.");
        }

        String id = incident.getId().toLowerCase();

        if (pendingIncidents.containsKey(id)) {
            return false;
        }

        QueueEntry entry = new QueueEntry(incident, nextSequence++);

        queue.offer(entry);
        pendingIncidents.put(id, entry);

        return true;
    }

    public Incident peekNextIncident() {
        QueueEntry entry = queue.peek();
        return entry == null ? null : entry.incident;
    }

    public Incident processNextIncident() {
        QueueEntry entry = queue.poll();

        if (entry == null) {
            return null;
        }

        pendingIncidents.remove(
                entry.incident.getId().toLowerCase());

        entry.incident.updateStatus("IN_PROGRESS");

        return entry.incident;
    }

    public boolean updatePriority(
            String incidentId, IncidentSeverity newSeverity) {

        if (incidentId == null || incidentId.isBlank()
                || newSeverity == null) {
            throw new IllegalArgumentException("Invalid priority update.");
        }

        String id = incidentId.toLowerCase();
        QueueEntry oldEntry = pendingIncidents.get(id);

        if (oldEntry == null) {
            return false;
        }

        Incident incident = oldEntry.incident;

        queue.remove(oldEntry);

        incident.updateDetails(
                incident.getTitle(),
                incident.getType(),
                newSeverity,
                incident.getDescription()
        );

        QueueEntry updatedEntry =
                new QueueEntry(incident, oldEntry.sequence);

        queue.offer(updatedEntry);
        pendingIncidents.put(id, updatedEntry);

        return true;
    }

    public int pendingCount() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void clear() {
        queue.clear();
        pendingIncidents.clear();
    }

    public List<Incident> getPendingInPriorityOrder() {
        PriorityQueue<QueueEntry> copy =
                new PriorityQueue<>(queue);

        List<Incident> result = new ArrayList<>();

        while (!copy.isEmpty()) {
            result.add(copy.poll().incident);
        }

        return result;
    }
}
