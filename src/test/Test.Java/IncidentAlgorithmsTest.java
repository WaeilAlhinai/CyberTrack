
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class IncidentAlgorithmsTest {

    private AffectedSystem createSystem() {
        return new AffectedSystem(
                "SYS-001",
                "Test System",
                "Other",
                "Unassigned"
        );
    }

    private Incident createIncident(String id, String severity) {
        return new Incident(
                id,
                "Test Incident " + id,
                "Security",
                IncidentSeverity.valueOf(severity),
                "Test description",
                createSystem()
        );
    }

    private List<Incident> sampleIncidents() {
        return new ArrayList<>(List.of(
                createIncident("INC-003", "LOW"),
                createIncident("INC-001", "CRITICAL"),
                createIncident("INC-002", "HIGH"),
                createIncident("INC-004", "MEDIUM"),
                createIncident("INC-005", "HIGH")
        ));
    }

    // SEQUENTIAL SEARCH TESTS

    @Test
    void testSequentialSearchFirstElement() {
        List<Incident> list = sampleIncidents();
        assertEquals("INC-003",
                IncidentAlgorithms.sequentialSearch(list, "INC-003").getId());
    }

    @Test
    void testSequentialSearchMiddleElement() {
        List<Incident> list = sampleIncidents();
        assertEquals("INC-002",
                IncidentAlgorithms.sequentialSearch(list, "INC-002").getId());
    }

    @Test
    void testSequentialSearchLastElement() {
        List<Incident> list = sampleIncidents();
        assertEquals("INC-005",
                IncidentAlgorithms.sequentialSearch(list, "INC-005").getId());
    }

    @Test
    void testSequentialSearchMissingElement() {
        assertNull(IncidentAlgorithms.sequentialSearch(
                sampleIncidents(), "INC-999"));
    }

    @Test
    void testSequentialSearchEmptyList() {
        assertNull(IncidentAlgorithms.sequentialSearch(
                new ArrayList<>(), "INC-001"));
    }

    @Test
    void testSequentialSearchSingleElement() {
        List<Incident> list = new ArrayList<>(
                List.of(createIncident("INC-001", "HIGH")));

        assertNotNull(
                IncidentAlgorithms.sequentialSearch(list, "INC-001"));
    }

    @Test
    void testSequentialSearchDuplicateIdsReturnsFirst() {
        List<Incident> list = new ArrayList<>(List.of(
                createIncident("INC-001", "HIGH"),
                createIncident("INC-001", "LOW")
        ));

        assertEquals("HIGH",
                IncidentAlgorithms.sequentialSearch(list, "INC-001")
                        .getSeverity().name());
    }

    // BINARY SEARCH TESTS

    @Test
    void testBinarySearchFirstElement() {
        List<Incident> list = new ArrayList<>(List.of(
                createIncident("INC-001", "HIGH"),
                createIncident("INC-002", "LOW"),
                createIncident("INC-003", "MEDIUM")
        ));

        assertEquals("INC-001",
                IncidentAlgorithms.binarySearch(list, "INC-001").getId());
    }

    @Test
    void testBinarySearchMiddleElement() {
        List<Incident> list = new ArrayList<>(List.of(
                createIncident("INC-001", "HIGH"),
                createIncident("INC-002", "LOW"),
                createIncident("INC-003", "MEDIUM")
        ));

        assertEquals("INC-002",
                IncidentAlgorithms.binarySearch(list, "INC-002").getId());
    }

    @Test
    void testBinarySearchLastElement() {
        List<Incident> list = new ArrayList<>(List.of(
                createIncident("INC-001", "HIGH"),
                createIncident("INC-002", "LOW"),
                createIncident("INC-003", "MEDIUM")
        ));

        assertEquals("INC-003",
                IncidentAlgorithms.binarySearch(list, "INC-003").getId());
    }

    @Test
    void testBinarySearchMissingElement() {
        List<Incident> list = new ArrayList<>(List.of(
                createIncident("INC-001", "HIGH"),
                createIncident("INC-002", "LOW")
        ));

        assertNull(IncidentAlgorithms.binarySearch(list, "INC-999"));
    }

    @Test
    void testBinarySearchRejectsUnsortedList() {
        List<Incident> list = new ArrayList<>(List.of(
                createIncident("INC-002", "HIGH"),
                createIncident("INC-001", "LOW")
        ));

        assertThrows(IllegalArgumentException.class,
                () -> IncidentAlgorithms.binarySearch(list, "INC-001"));
    }

    @Test
    void testBinarySearchEmptyList() {
        assertNull(IncidentAlgorithms.binarySearch(
                new ArrayList<>(), "INC-001"));
    }

    @Test
    void testBinarySearchSingleElement() {
        List<Incident> list = new ArrayList<>(
                List.of(createIncident("INC-001", "HIGH")));

        assertNotNull(IncidentAlgorithms.binarySearch(list, "INC-001"));
    }

    // SELECTION SORT TESTS

    @Test
    void testSelectionSortOrdersIncidents() {
        List<Incident> result =
                IncidentAlgorithms.selectionSort(sampleIncidents());

        assertEquals("INC-001", result.get(0).getId());
        assertEquals("INC-002", result.get(1).getId());
    }

    @Test
    void testSelectionSortEmptyList() {
        assertTrue(IncidentAlgorithms.selectionSort(
                new ArrayList<>()).isEmpty());
    }

    @Test
    void testSelectionSortSingleElement() {
        List<Incident> list = new ArrayList<>(
                List.of(createIncident("INC-001", "HIGH")));

        assertEquals(1, IncidentAlgorithms.selectionSort(list).size());
    }

    // MERGE SORT TESTS

    @Test
    void testMergeSortOrdersIncidents() {
        List<Incident> result =
                IncidentAlgorithms.mergeSort(sampleIncidents());

        assertEquals("INC-001", result.get(0).getId());
        assertEquals("INC-002", result.get(1).getId());
    }

    @Test
    void testMergeSortEmptyList() {
        assertTrue(IncidentAlgorithms.mergeSort(
                new ArrayList<>()).isEmpty());
    }

    @Test
    void testMergeSortSingleElement() {
        List<Incident> list = new ArrayList<>(
                List.of(createIncident("INC-001", "HIGH")));

        assertEquals(1, IncidentAlgorithms.mergeSort(list).size());
    }

    // SORT COMPARISON AND DATA PRESERVATION

    @Test
    void testBothSortsProduceSameOrder() {
        List<Incident> original = sampleIncidents();

        List<Incident> selection =
                IncidentAlgorithms.selectionSort(original);

        List<Incident> merge =
                IncidentAlgorithms.mergeSort(original);

        assertEquals(
                selection.stream().map(Incident::getId).toList(),
                merge.stream().map(Incident::getId).toList()
        );
    }

    @Test
    void testSortingPreservesOriginalList() {
        List<Incident> original = sampleIncidents();
        List<String> originalIds = original.stream()
                .map(Incident::getId)
                .toList();

        IncidentAlgorithms.selectionSort(original);
        IncidentAlgorithms.mergeSort(original);

        assertEquals(originalIds,
                original.stream().map(Incident::getId).toList());
    }

    @Test
    void testEqualSeverityUsesAscendingId() {
        List<Incident> list = new ArrayList<>(List.of(
                createIncident("INC-003", "HIGH"),
                createIncident("INC-001", "HIGH"),
                createIncident("INC-002", "HIGH")
        ));

        List<Incident> result = IncidentAlgorithms.mergeSort(list);

        assertEquals("INC-001", result.get(0).getId());
        assertEquals("INC-002", result.get(1).getId());
        assertEquals("INC-003", result.get(2).getId());
    }
}
