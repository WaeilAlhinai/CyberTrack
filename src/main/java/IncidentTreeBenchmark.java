
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class IncidentTreeBenchmark {

    private static final int[] SIZES = {100, 250, 500, 750, 1000};
    private static final int TRIALS = 3;
    private static final int SEARCH_REPETITIONS = 1000;

    private static final String MISSING_ID = "INC-999999";

    private static Incident createIncident(String id) {
        return new Incident(
                id,
                "Benchmark Incident " + id,
                "Security",
                IncidentSeverity.HIGH,
                "Benchmark description",
                new AffectedSystem(
                        "SYS-001",
                        "Office Server",
                        "Server",
                        "IT"
                )
        );
    }

    private static String createId(int number) {
        return String.format("INC-%06d", number);
    }

    private static List<Incident> createDataset(int size, String order, int trial) {
        List<Incident> incidents = new ArrayList<>();

        for (int i = 1; i <= size; i++) {
            incidents.add(createIncident(createId(i)));
        }

        if (order.equals("Descending")) {
            Collections.reverse(incidents);
        } else if (order.equals("Randomized")) {
            Collections.shuffle(incidents, new Random(1000 + trial));
        }

        return incidents;
    }

    private static long measureSearch(
            IncidentTree tree, String target, boolean successful) {

        long start = System.nanoTime();

        for (int i = 0; i < SEARCH_REPETITIONS; i++) {
            Incident result = tree.search(target);

            if (successful && result == null) {
                throw new IllegalStateException("Expected incident was not found.");
            }

            if (!successful && result != null) {
                throw new IllegalStateException("Missing incident was found.");
            }
        }

        return (System.nanoTime() - start) / SEARCH_REPETITIONS;
    }

    public static void main(String[] args) {

        String[] orders = {"Ascending", "Descending", "Randomized"};

        StringBuilder csv = new StringBuilder();
        csv.append("Input Order,Input Size,Tree Height,Search Condition,Trial,Average Time (ns)\n");

        System.out.println("CYBERTRACK BST PERFORMANCE");
        System.out.println("----------------------------------------");

        for (String order : orders) {
            for (int size : SIZES) {
                for (int trial = 1; trial <= TRIALS; trial++) {

                    // Generate data before measuring search performance.
                    List<Incident> dataset =
                            createDataset(size, order, trial);

                    IncidentTree tree = new IncidentTree();

                    // Build the tree before measuring searches.
                    for (Incident incident : dataset) {
                        tree.insert(incident);
                    }

                    int height = tree.height();

                    // Use the same successful target for every tree shape.
                    String successfulTarget = createId((size + 1) / 2);

                    long successfulTime =
                            measureSearch(tree, successfulTarget, true);

                    long unsuccessfulTime =
                            measureSearch(tree, MISSING_ID, false);

                    csv.append(order).append(",")
                            .append(size).append(",")
                            .append(height).append(",")
                            .append("Success").append(",")
                            .append(trial).append(",")
                            .append(successfulTime).append("\n");

                    csv.append(order).append(",")
                            .append(size).append(",")
                            .append(height).append(",")
                            .append("Failure").append(",")
                            .append(trial).append(",")
                            .append(unsuccessfulTime).append("\n");

                    System.out.println(
                            order + " | Size: " + size
                                    + " | Height: " + height
                                    + " | Success: " + successfulTime + " ns"
                                    + " | Failure: " + unsuccessfulTime + " ns"
                    );
                }
            }
        }

        // Calculate averages from the raw trial results.
        csv.append("\nAVERAGES\n");
        csv.append("Input Order,Input Size,Tree Height,Search Condition,Average Time (ns)\n");

        for (String order : orders) {
            for (int size : SIZES) {
                for (String condition : new String[]{"Success", "Failure"}) {

                    long total = 0;
                    int count = 0;
                    int height = 0;

                    String[] lines = csv.toString().split("\n");

                    for (String line : lines) {
                        String[] fields = line.split(",");

                        if (fields.length == 6
                                && fields[0].equals(order)
                                && fields[1].equals(String.valueOf(size))
                                && fields[3].equals(condition)) {

                            height = Integer.parseInt(fields[2]);
                            total += Long.parseLong(fields[5]);
                            count++;
                        }
                    }

                    if (count > 0) {
                        csv.append(order).append(",")
                                .append(size).append(",")
                                .append(height).append(",")
                                .append(condition).append(",")
                                .append(total / count).append("\n");
                    }
                }
            }
        }

        try {
            File docsFolder = new File("docs");
            if (!docsFolder.exists()) {
                docsFolder.mkdirs();
            }

            File output = new File(
                    docsFolder,
                    "CyberTrack_Tree_Performance.csv"
            );

            try (FileWriter writer = new FileWriter(output)) {
                writer.write(csv.toString());
            }

            System.out.println("----------------------------------------");
            System.out.println("Performance experiment completed.");
            System.out.println("CSV saved to: " + output.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Could not save performance results.");
            e.printStackTrace();
        }
    }
}
