
import java.io.File;
import java.io.PrintWriter;
import java.util.Random;

public class GraphPerformance {

    private static final int[] SIZES = {
            100, 250, 500, 750, 1000
    };

    private static final int TRIALS = 3;

    private static SystemGraph createGraph(
            int size, boolean dense, int trial) {

        SystemGraph graph = new SystemGraph();

        for (int i = 1; i <= size; i++) {
            graph.addVertex(String.format("SYS%04d", i));
        }

        // Connect every vertex in a chain.
        for (int i = 1; i < size; i++) {
            graph.addEdge(
                    String.format("SYS%04d", i),
                    String.format("SYS%04d", i + 1)
            );
        }

        Random random = new Random(42 + trial);

        if (dense) {
            for (int i = 1; i <= size; i++) {
                for (int j = i + 2; j <= size; j++) {
                    if (random.nextDouble() < 0.10) {
                        graph.addEdge(
                                String.format("SYS%04d", i),
                                String.format("SYS%04d", j)
                        );
                    }
                }
            }
        } else {
            int extraEdges = size;

            for (int i = 0; i < extraEdges; i++) {
                int first = random.nextInt(size) + 1;
                int second = random.nextInt(size) + 1;

                if (first != second) {
                    graph.addEdge(
                            String.format("SYS%04d", first),
                            String.format("SYS%04d", second)
                    );
                }
            }
        }

        return graph;
    }

    private static long measureBFS(SystemGraph graph) {
        long start = System.nanoTime();

        graph.breadthFirstSearch("SYS0001");

        return System.nanoTime() - start;
    }

    private static long measureDFS(SystemGraph graph) {
        long start = System.nanoTime();

        graph.depthFirstSearch("SYS0001");

        return System.nanoTime() - start;
    }

    public static void main(String[] args) throws Exception {

        File directory = new File("docs");
        directory.mkdirs();

        File output = new File(
                directory,
                "CyberTrack_Graph_Performance.csv"
        );

        try (PrintWriter writer = new PrintWriter(output)) {

            writer.println(
                    "Algorithm,Vertices,Edges,Density,Trial,Time(ns),VerticesProcessed"
            );

            for (int size : SIZES) {
                for (boolean dense : new boolean[]{false, true}) {

                    String density = dense ? "Dense" : "Sparse";

                    for (int trial = 1; trial <= TRIALS; trial++) {

                        SystemGraph graph =
                                createGraph(size, dense, trial);

                        // Warm-up before recording measurements.
                        graph.breadthFirstSearch("SYS0001");
                        graph.depthFirstSearch("SYS0001");

                        long bfsTime = measureBFS(graph);
                        int bfsProcessed =
                                graph.breadthFirstSearch("SYS0001").size();

                        long dfsTime = measureDFS(graph);
                        int dfsProcessed =
                                graph.depthFirstSearch("SYS0001").size();

                        writer.println(
                                "BFS," + size + ","
                                        + graph.getEdgeCount() + ","
                                        + density + "," + trial + ","
                                        + bfsTime + "," + bfsProcessed
                        );

                        writer.println(
                                "DFS," + size + ","
                                        + graph.getEdgeCount() + ","
                                        + density + "," + trial + ","
                                        + dfsTime + "," + dfsProcessed
                        );
                    }
                }
            }
        }

        System.out.println(
                "Graph performance results saved to: "
                        + output.getAbsolutePath()
        );
    }
}
