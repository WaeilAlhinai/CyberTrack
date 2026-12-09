
import java.util.Objects;

public class AffectedSystem {
    private final String systemId;
    private String name;
    private String systemType;
    private String owner;

    public AffectedSystem(String systemId, String name,
                          String systemType, String owner) {
        if (systemId == null || systemId.isBlank()
                || name == null || name.isBlank()
                || systemType == null || systemType.isBlank()
                || owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("System fields cannot be empty.");
        }

        this.systemId = systemId.trim();
        this.name = name.trim();
        this.systemType = systemType.trim();
        this.owner = owner.trim();
    }

    public String getSystemId() { return systemId; }
    public String getName() { return name; }
    public String getSystemType() { return systemType; }
    public String getOwner() { return owner; }

    public void updateDetails(String name, String systemType, String owner) {
        if (name == null || name.isBlank()
                || systemType == null || systemType.isBlank()
                || owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("System fields cannot be empty.");
        }

        this.name = name.trim();
        this.systemType = systemType.trim();
        this.owner = owner.trim();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof AffectedSystem)) return false;
        AffectedSystem other = (AffectedSystem) obj;
        return systemId.equalsIgnoreCase(other.systemId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(systemId.toLowerCase());
    }

    @Override
    public String toString() {
        return systemId + " - " + name + " (" + systemType
                + "), Owner: " + owner;
    }
}
