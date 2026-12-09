
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class IncidentAlgorithms {

    // Sequential search by incident ID.
    public static Incident sequentialSearch(List<Incident> incidents, String targetId) {
        validateSearchInput(incidents, targetId);

        for (Incident incident : incidents) {
            if (incident == null) {
                throw new IllegalArgumentException("Incident list cannot contain null.");
            }

            if (incident.getId().equalsIgnoreCase(targetId.trim())) {
                return incident;
            }
        }

        return null;
    }

    // Binary search requires incidents sorted by ID.
    public static Incident binarySearch(List<Incident> incidents, String targetId) {
        validateSearchInput(incidents, targetId);

        for (int i = 0; i < incidents.size(); i++) {
            if (incidents.get(i) == null) {
                throw new IllegalArgumentException("Incident list cannot contain null.");
            }

            if (i > 0 && compareIds(
                    incidents.get(i - 1).getId(),
                    incidents.get(i).getId()) > 0) {
                throw new IllegalArgumentException(
                        "Binary search requires incidents sorted by ID.");
            }
        }

        int low = 0;
        int high = incidents.size() - 1;

        while (low <= high) {
            int middle = low + (high - low) / 2;
            int comparison = compareIds(
                    incidents.get(middle).getId(), targetId.trim());

            if (comparison == 0) {
                return incidents.get(middle);
            } else if (comparison < 0) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }

        return null;
    }

    // Selection sort: highest severity first, then ID ascending.
    public static List<Incident> selectionSort(List<Incident> incidents) {
        List<Incident> result = copyAndValidate(incidents);

        for (int i = 0; i < result.size() - 1; i++) {
            int best = i;

            for (int j = i + 1; j < result.size(); j++) {
                if (PRIORITY_ORDER.compare(result.get(j), result.get(best)) < 0) {
                    best = j;
                }
            }

            Incident temporary = result.get(i);
            result.set(i, result.get(best));
            result.set(best, temporary);
        }

        return result;
    }

    // Merge sort: uses the same ordering rule as selection sort.
    public static List<Incident> mergeSort(List<Incident> incidents) {
        List<Incident> result = copyAndValidate(incidents);
        mergeSortHelper(result, 0, result.size() - 1);
        return result;
    }

    // Shared priority and ID comparison rule.
    private static final Comparator<Incident> PRIORITY_ORDER =
            Comparator.comparingInt(
                            (Incident incident) -> severityRank(incident.getSeverity()))
                    .thenComparing(Incident::getId, String.CASE_INSENSITIVE_ORDER);

    private static int severityRank(Object severity) {
        String value = String.valueOf(severity).trim().toUpperCase();

        switch (value) {
            case "CRITICAL": return 1;
            case "HIGH": return 2;
            case "MEDIUM": return 3;
            case "LOW": return 4;
            default:
                throw new IllegalArgumentException("Invalid incident severity: " + value);
        }
    }

    private static int compareIds(String first, String second) {
        return first.compareToIgnoreCase(second);
    }

    private static void validateSearchInput(List<Incident> incidents, String targetId) {
        if (incidents == null) {
            throw new IllegalArgumentException("Incident list cannot be null.");
        }

        if (targetId == null || targetId.isBlank()) {
            throw new IllegalArgumentException("Search ID cannot be empty.");
        }
    }

    private static List<Incident> copyAndValidate(List<Incident> incidents) {
        if (incidents == null) {
            throw new IllegalArgumentException("Incident list cannot be null.");
        }

        List<Incident> result = new ArrayList<>(incidents);

        for (Incident incident : result) {
            if (incident == null) {
                throw new IllegalArgumentException("Incident list cannot contain null.");
            }
        }

        return result;
    }

    private static void mergeSortHelper(List<Incident> list, int left, int right) {
        if (left >= right) {
            return;
        }

        int middle = left + (right - left) / 2;

        mergeSortHelper(list, left, middle);
        mergeSortHelper(list, middle + 1, right);
        merge(list, left, middle, right);
    }

    private static void merge(List<Incident> list, int left, int middle, int right) {
        List<Incident> temporary = new ArrayList<>();

        int i = left;
        int j = middle + 1;

        while (i <= middle && j <= right) {
            if (PRIORITY_ORDER.compare(list.get(i), list.get(j)) <= 0) {
                temporary.add(list.get(i++));
            } else {
                temporary.add(list.get(j++));
            }
        }

        while (i <= middle) {
            temporary.add(list.get(i++));
        }

        while (j <= right) {
            temporary.add(list.get(j++));
        }

        for (int k = 0; k < temporary.size(); k++) {
            list.set(left + k, temporary.get(k));
        }
    }
}
