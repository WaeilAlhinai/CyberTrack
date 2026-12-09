
import java.util.List;

public class IncidentSearch {

    public static Incident searchById(List<Incident> incidents, String targetId) {

        if (incidents == null) {
            throw new IllegalArgumentException("Incident list cannot be null.");
        }

        if (targetId == null || targetId.isBlank()) {
            throw new IllegalArgumentException("Target ID cannot be empty.");
        }

        for (Incident incident : incidents) {
            if (incident != null &&
                    incident.getId().equalsIgnoreCase(targetId.trim())) {
                return incident;
            }
        }

        return null;
    }
}
