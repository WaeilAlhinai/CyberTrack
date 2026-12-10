
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class IncidentRetrievalBenchmark {

    private static final int TRIALS = 3;
    private static final int SEARCH_REPETITIONS = 1000;
    private static volatile Incident resultHolder;

    private static AffectedSystem createSystem() {
        return new AffectedSystem(
                "SYS-001", "Office Server", "Server", "IT");
    }

    private static Incident createIncident(String id) {
        return new Incident(
                id, "Phishing Email", "Phishing",
                IncidentSeverity.HIGH,
                "Suspicious email detected.", createSystem());
    }

    // Original sequential search approach.
    private static Incident sequentialSearch(
            List<Incident> incidents, String id) {

        for (Incident incident : incidents) {
            if (incident.getId().equalsIgnoreCase(id.trim())) {
                return incident;
            }
        }

        return null;
    }

    private static long measureHashMap(
            IncidentCollection collection, String id) {

        long start = System.nanoTime();

        for (int i = 0; i < SEARCH_REPETITIONS; i++) {
            resultHolder = collection.getById(id);
        }

        return (System.nanoTime() - start) / SEARCH_REPETITIONS;
    }

    private static long measureSequential(
            List<Incident> incidents, String id) {

        long start = System.nanoTime();

        for (int i = 0; i < SEARCH_REPETITIONS; i++) {
            resultHolder = sequentialSearch(incidents, id);
        }

        return (System.nanoTime() - start) / SEARCH_REPETITIONS;
    }

    public static void main(String[] args) throws Exception {

        int[] sizes = {100, 500, 1000, 5000, 10000};

        StringBuilder csv = new StringBuilder();

        csv.append("Algorithm,Condition,Size,Trial,Time(ns)\n");

        System.out.println("CYBERTRACK HASHMAP PERFORMANCE");
        System.out.println("--------------------------------");

        for (int size : sizes) {

            IncidentCollection collection = new IncidentCollection();

            // Generate data outside the measured time.
            for (int i = 0; i < size; i++) {
                collection.addIncident(
                        createIncident(String.format("INC-%06d", i)));
            }

            List<Incident> incidents = collection.getAll();

            String successfulId =
                    String.format("INC-%06d", size / 2);

            String missingId = "INC-MISSING";

            String[] conditions = {"Success", "Failure"};
            String[] ids = {successfulId, missingId};

            for (int condition = 0; condition < conditions.length; condition++) {

                String id = ids[condition];

                // Warm-up calls outside measured trials.
                for (int i = 0; i < 100; i++) {
                    resultHolder = collection.getById(id);
                    resultHolder = sequentialSearch(incidents, id);
                }

                long hashTotal = 0;
                long sequentialTotal = 0;

                for (int trial = 1; trial <= TRIALS; trial++) {

                    long hashTime =
                            measureHashMap(collection, id);

                    long sequentialTime =
                            measureSequential(incidents, id);

                    hashTotal += hashTime;
                    sequentialTotal += sequentialTime;

                    csv.append("HashMap,")
                            .append(conditions[condition]).append(",")
                            .append(size).append(",")
                            .append(trial).append(",")
                            .append(hashTime).append("\n");

                    csv.append("Sequential,")
                            .append(conditions[condition]).append(",")
                            .append(size).append(",")
                            .append(trial).append(",")
                            .append(sequentialTime).append("\n");
                }

                long hashAverage = hashTotal / TRIALS;
                long sequentialAverage = sequentialTotal / TRIALS;

                csv.append("HashMap Average,")
                        .append(conditions[condition]).append(",")
                        .append(size).append(",0,")
                        .append(hashAverage).append("\n");

                csv.append("Sequential Average,")
                        .append(conditions[condition]).append(",")
                        .append(size).append(",0,")
                        .append(sequentialAverage).append("\n");

                System.out.println(
                        "Size: " + size
                                + " | " + conditions[condition]
                                + " | HashMap average: " + hashAverage + " ns"
                                + " | Sequential average: "
                                + sequentialAverage + " ns");
            }
        }

        Path output = Path.of(
                "docs", "CyberTrack_HashMap_Performance.csv");

        Files.writeString(output, csv.toString());

        System.out.println("--------------------------------");
        System.out.println("Performance comparison completed.");
        System.out.println("CSV saved to: " + output.toAbsolutePath());
    }
}
