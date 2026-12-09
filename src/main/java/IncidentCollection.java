
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class IncidentCollection {
    private final ArrayList<Incident> incidents = new ArrayList<>();

    // Add an incident while preventing duplicate IDs.
    public boolean addIncident(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null.");
        }

        if (getById(incident.getId()) != null) {
            return false;
        }

        incidents.add(incident);
        return true;
    }

    // Retrieve an incident using its ID.
    public Incident getById(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }

        for (Incident incident : incidents) {
            if (incident.getId().equalsIgnoreCase(id.trim())) {
                return incident;
            }
        }

        return null;
    }

    // Retrieve an incident using its position.
    public Incident getAt(int index) {
        return incidents.get(index);
    }

    // Update an existing incident.
    public boolean updateIncident(String id, String title, String type,
                                  IncidentSeverity severity,
                                  String description) {
        Incident incident = getById(id);

        if (incident == null) {
            return false;
        }

        incident.updateDetails(title, type, severity, description);
        return true;
    }

    // Remove an incident using its ID.
    public boolean removeIncident(String id) {
        Incident incident = getById(id);

        if (incident == null) {
            return false;
        }

        incidents.remove(incident);
        return true;
    }

    // Return a read-only view of the collection.
    public List<Incident> getAll() {
        return Collections.unmodifiableList(incidents);
    }

    // Display all incidents.
    public String displayAll() {
        if (incidents.isEmpty()) {
            return "No incidents registered.";
        }

        StringBuilder result = new StringBuilder();

        for (Incident incident : incidents) {
            result.append(incident).append("\n");
        }

        return result.toString();
    }

    // Count incidents with a particular severity.
    public int countBySeverity(IncidentSeverity severity) {
        if (severity == null) {
            throw new IllegalArgumentException("Severity cannot be null.");
        }

        int count = 0;

        for (Incident incident : incidents) {
            if (incident.getSeverity() == severity) {
                count++;
            }
        }

        return count;
    }

    public int size() {
        return incidents.size();
    }

    public boolean isEmpty() {
        return incidents.isEmpty();
    }
}
