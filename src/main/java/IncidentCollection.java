
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class IncidentCollection {

    private final ArrayList<Incident> incidents = new ArrayList<>();
    private final Map<String, Incident> incidentIndex = new HashMap<>();

    // Normalize IDs so lookup remains case-insensitive.
    private String normalizeId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }

        return id.trim().toLowerCase(Locale.ROOT);
    }

    // Add an incident while preventing duplicate IDs.
    public boolean addIncident(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null.");
        }

        String key = normalizeId(incident.getId());

        if (incidentIndex.containsKey(key)) {
            return false;
        }

        incidents.add(incident);
        incidentIndex.put(key, incident);
        return true;
    }

    // Retrieve an incident using its ID through the HashMap.
    public Incident getById(String id) {
        return incidentIndex.get(normalizeId(id));
    }

    // Check whether an incident ID exists.
    public boolean containsId(String id) {
        return incidentIndex.containsKey(normalizeId(id));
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

    // Remove an incident from both structures.
    public boolean removeIncident(String id) {
        String key = normalizeId(id);
        Incident incident = incidentIndex.remove(key);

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
        return incidentIndex.size();
    }

    public boolean isEmpty() {
        return incidentIndex.isEmpty();
    }

    // Remove all incidents from both structures.
    public void clear() {
        incidents.clear();
        incidentIndex.clear();
    }
}
