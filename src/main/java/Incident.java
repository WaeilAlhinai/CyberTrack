
import java.util.Objects;

public class Incident {
    private final String id;
    private String title;
    private String type;
    private IncidentSeverity severity;
    private String description;
    private final AffectedSystem affectedSystem;
    private String status;

    public Incident(String id, String title, String type,
                    IncidentSeverity severity, String description,
                    AffectedSystem affectedSystem) {

        if (id == null || id.isBlank()
                || title == null || title.isBlank()
                || type == null || type.isBlank()
                || description == null || description.isBlank()) {
            throw new IllegalArgumentException("Required fields cannot be empty.");
        }

        if (severity == null || affectedSystem == null) {
            throw new IllegalArgumentException(
                    "Severity and affected system are required.");
        }

        this.id = id.trim();
        this.title = title.trim();
        this.type = type.trim();
        this.severity = severity;
        this.description = description.trim();
        this.affectedSystem = affectedSystem;
        this.status = "OPEN";
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public IncidentSeverity getSeverity() {
        return severity;
    }

    public String getDescription() {
        return description;
    }

    public AffectedSystem getAffectedSystem() {
        return affectedSystem;
    }

    public String getStatus() {
        return status;
    }

    public void updateDetails(String title, String type,
                              IncidentSeverity severity, String description) {
        if (title == null || title.isBlank()
                || type == null || type.isBlank()
                || description == null || description.isBlank()
                || severity == null) {
            throw new IllegalArgumentException("Invalid incident details.");
        }

        this.title = title.trim();
        this.type = type.trim();
        this.severity = severity;
        this.description = description.trim();
    }

    public void updateStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Status cannot be empty.");
        }

        String normalized = status.trim().toUpperCase();

        if (!normalized.equals("OPEN")
                && !normalized.equals("IN_PROGRESS")
                && !normalized.equals("RESOLVED")) {
            throw new IllegalArgumentException("Invalid incident status.");
        }

        this.status = normalized;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Incident)) return false;
        Incident other = (Incident) obj;
        return id.equalsIgnoreCase(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id.toLowerCase());
    }

    @Override
    public String toString() {
        return "\nIncident ID: " + id
                + "\nTitle: " + title
                + "\nType: " + type
                + "\nSeverity: " + severity
                + "\nStatus: " + status
                + "\nDescription: " + description
                + "\nAffected System: " + affectedSystem;
    }


    // Keeps the Milestone 2 baseline search tests compatible.
    public Incident(String id, String title, String type,
                    String severity, String description) {
        this(id, title, type,
                IncidentSeverity.valueOf(severity.trim().toUpperCase()),
                description,
                new AffectedSystem(
                        "SYS-DEFAULT", "Unspecified System",
                        "Other", "Unassigned"));
    }

    public void markInProgress() {
        this.status = "In Progress";
    }
}