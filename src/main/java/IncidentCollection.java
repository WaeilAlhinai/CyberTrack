
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class IncidentCollection {

    private final ArrayList<Incident> incidents = new ArrayList<>();
    private final Map<String, Incident> incidentIndex = new HashMap<>();
    private final IncidentTree incidentTree = new IncidentTree();

    private String normalizeId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        return id.trim().toLowerCase(Locale.ROOT);
    }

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
        incidentTree.insert(incident);

        return true;
    }

    public Incident getById(String id) {
        return incidentIndex.get(normalizeId(id));
    }

    public boolean containsId(String id) {
        return incidentIndex.containsKey(normalizeId(id));
    }

    public Incident getAt(int index) {
        return incidents.get(index);
    }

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

    public boolean removeIncident(String id) {
        String key = normalizeId(id);
        Incident incident = incidentIndex.remove(key);

        if (incident == null) {
            return false;
        }

        incidents.remove(incident);
        incidentTree.remove(key);
        return true;
    }

    public List<Incident> getAll() {
        return Collections.unmodifiableList(incidents);
    }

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

    // Milestone 7 tree operations

    public Incident getFromTree(String id) {
        return incidentTree.search(id);
    }

    public boolean treeContains(String id) {
        return incidentTree.contains(id);
    }

    public List<Incident> getTreeInorder() {
        return incidentTree.inorderTraversal();
    }

    public List<Incident> getTreePreorder() {
        return incidentTree.preorderTraversal();
    }

    public List<Incident> getTreePostorder() {
        return incidentTree.postorderTraversal();
    }

    public List<Incident> getTreeLevelOrder() {
        return incidentTree.levelOrderTraversal();
    }

    public int getTreeHeight() {
        return incidentTree.height();
    }

    public int getTreeSize() {
        return incidentTree.size();
    }

    public Incident getMinimumIncident() {
        return incidentTree.minimum();
    }

    public Incident getMaximumIncident() {
        return incidentTree.maximum();
    }

    public int size() {
        return incidentIndex.size();
    }

    public boolean isEmpty() {
        return incidentIndex.isEmpty();
    }

    public void clear() {
        incidents.clear();
        incidentIndex.clear();
        incidentTree.clear();
    }
}
