
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PerformanceExperiment {

    private static final int[] SIZES = {100, 500, 1000, 2000, 3000};
    private static final int TRIALS = 3;

    public static void main(String[] args) {
        System.out.println("SEARCH PERFORMANCE");
        System.out.println("Algorithm,Condition,Size,Trial,Time(ns)");

        for (int size : SIZES) {
            List<Incident> records = createDataset(size);

            for (String condition : new String[]{"Beginning", "Middle", "End", "Missing"}) {
                String target = switch (condition) {
                    case "Beginning" -> records.get(0).getId();
                    case "Middle" -> records.get(size / 2).getId();
                    case "End" -> records.get(size - 1).getId();
                    default -> "INC-MISSING";
                };

                List<Incident> sorted = new ArrayList<>(records);

                for (int i = 0; i < TRIALS; i++) {
                    long start = System.nanoTime();
                    IncidentAlgorithms.sequentialSearch(records, target);
                    long sequentialTime = System.nanoTime() - start;

                    start = System.nanoTime();
                    IncidentAlgorithms.binarySearch(sorted, target);
                    long binaryTime = System.nanoTime() - start;

                    System.out.println("Sequential," + condition + "," + size + "," + (i + 1) + "," + sequentialTime);
                    System.out.println("Binary," + condition + "," + size + "," + (i + 1) + "," + binaryTime);
                }
            }
        }

        System.out.println("\nSORT PERFORMANCE");
        System.out.println("Algorithm,InputType,Size,Trial,Time(ns)");

        for (int size : SIZES) {
            for (String type : new String[]{"Random", "Sorted", "Reverse"}) {
                List<Incident> original = createDataset(size);

                if (type.equals("Sorted")) {
                    original = IncidentAlgorithms.mergeSort(original);
                } else if (type.equals("Reverse")) {
                    original = IncidentAlgorithms.mergeSort(original);
                    Collections.reverse(original);
                }

                for (int trial = 0; trial < TRIALS; trial++) {
                    long start = System.nanoTime();
                    IncidentAlgorithms.selectionSort(new ArrayList<>(original));
                    long selectionTime = System.nanoTime() - start;

                    start = System.nanoTime();
                    IncidentAlgorithms.mergeSort(new ArrayList<>(original));
                    long mergeTime = System.nanoTime() - start;

                    System.out.println("Selection," + type + "," + size + "," + (trial + 1) + "," + selectionTime);
                    System.out.println("Merge," + type + "," + size + "," + (trial + 1) + "," + mergeTime);
                }
            }
        }
    }

    private static List<Incident> createDataset(int size) {
        List<Incident> records = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            AffectedSystem system = new AffectedSystem(
                    "SYS-" + i,
                    "System " + i,
                    "Other",
                    "Unassigned"
            );

            Incident incident = new Incident(
                    String.format("INC-%06d", i),
                    "Incident " + i,
                    "Security",
                    IncidentSeverity.values()[i % IncidentSeverity.values().length],
                    "Performance test incident",
                    system
            );

            records.add(incident);
        }

        return records;
    }
}
