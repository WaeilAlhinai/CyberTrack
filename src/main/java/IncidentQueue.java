
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class IncidentQueue {

    private final Queue<Incident> incidents = new ArrayDeque<>();

    // Adds an incident to the rear of the queue.
    public void enqueue(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null.");
        }

        for (Incident existing : incidents) {
            if (existing.getId().equalsIgnoreCase(incident.getId())) {
                throw new IllegalArgumentException("Duplicate incident ID.");
            }
        }

        incidents.offer(incident);
    }

    // Returns the oldest incident without removing it.
    public Incident peekNext() {
        return incidents.peek();
    }

    // Processes and removes the oldest incident.
    public Incident processNext() {
        Incident incident = incidents.poll();

        if (incident != null) {
            incident.markInProgress();
        }

        return incident;
    }

    public int size() {
        return incidents.size();
    }

    public boolean isEmpty() {
        return incidents.isEmpty();
    }

    public void clear() {
        incidents.clear();
    }

    // Returns a copy in FIFO processing order.
    public List<Incident> getWaitingIncidents() {
        return new ArrayList<>(incidents);
    }
}
