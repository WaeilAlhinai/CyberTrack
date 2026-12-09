
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class IncidentSearchTest {

    @Test
    void testFirstIncidentFound() {
        List<Incident> incidents = new ArrayList<>();
        incidents.add(new Incident("INC-001", "Phishing", "Email", "High", "Suspicious email"));

        assertEquals("INC-001", IncidentSearch.searchById(incidents, "INC-001").getId());
    }

    @Test
    void testSecondIncidentFound() {
        List<Incident> incidents = new ArrayList<>();
        incidents.add(new Incident("INC-001", "Phishing", "Email", "High", "Email"));
        incidents.add(new Incident("INC-002", "Malware", "Software", "Critical", "Malware"));

        assertEquals("INC-002", IncidentSearch.searchById(incidents, "INC-002").getId());
    }

    @Test
    void testEmptyList() {
        assertNull(IncidentSearch.searchById(new ArrayList<>(), "INC-001"));
    }

    @Test
    void testSingleIncident() {
        List<Incident> incidents = new ArrayList<>();
        incidents.add(new Incident("INC-010", "Access", "Login", "Medium", "Login attempt"));

        assertNotNull(IncidentSearch.searchById(incidents, "INC-010"));
    }

    @Test
    void testMissingIncident() {
        List<Incident> incidents = new ArrayList<>();
        incidents.add(new Incident("INC-001", "Phishing", "Email", "High", "Email"));

        assertNull(IncidentSearch.searchById(incidents, "INC-999"));
    }

    @Test
    void testLastIncidentFound() {
        List<Incident> incidents = new ArrayList<>();
        incidents.add(new Incident("INC-001", "Phishing", "Email", "High", "Email"));
        incidents.add(new Incident("INC-002", "Malware", "Software", "Critical", "Malware"));
        incidents.add(new Incident("INC-003", "Access", "Login", "Low", "Login"));

        assertEquals("INC-003", IncidentSearch.searchById(incidents, "INC-003").getId());
    }

    @Test
    void testInvalidTargetId() {
        List<Incident> incidents = new ArrayList<>();

        assertThrows(IllegalArgumentException.class,
                () -> IncidentSearch.searchById(incidents, ""));
    }

    @Test
    void testNullIncidentList() {
        assertThrows(IllegalArgumentException.class,
                () -> IncidentSearch.searchById(null, "INC-001"));
    }
}

