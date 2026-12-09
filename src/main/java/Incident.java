
public class Incident {

    private String id;
    private String title;
    private String type;
    private String severity;
    private String description;

    public Incident(String id, String title, String type,
                    String severity, String description) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Incident ID cannot be empty.");
        }

        this.id = id;
        this.title = title;
        this.type = type;
        this.severity = severity;
        this.description = description;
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

    public String getSeverity() {
        return severity;
    }

    public String getDescription() {
        return description;
    }

}
