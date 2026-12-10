
public class SystemGraphDemo {

    public static void main(String[] args) {

        SystemGraph graph = new SystemGraph();

        // Create seven cybersecurity systems.
        graph.addVertex("SYS001");
        graph.addVertex("SYS002");
        graph.addVertex("SYS003");
        graph.addVertex("SYS004");
        graph.addVertex("SYS005");
        graph.addVertex("SYS006");
        graph.addVertex("SYS007");

        // Create communication connections.
        graph.addEdge("SYS001", "SYS002");
        graph.addEdge("SYS001", "SYS003");
        graph.addEdge("SYS002", "SYS004");
        graph.addEdge("SYS003", "SYS004");
        graph.addEdge("SYS003", "SYS005");
        graph.addEdge("SYS006", "SYS007");

        System.out.println("=== CYBERTRACK SYSTEM NETWORK ===");

        System.out.println("Vertices: " + graph.getVertexCount());
        System.out.println("Edges: " + graph.getEdgeCount());

        System.out.println("\n=== SYSTEM NEIGHBORS ===");

        for (String system : graph.getVertices()) {
            System.out.println(
                    system + " -> " + graph.getNeighbors(system));
        }

        System.out.println("\n=== BREADTH-FIRST SEARCH ===");
        System.out.println(graph.breadthFirstSearch("SYS001"));

        System.out.println("\n=== DEPTH-FIRST SEARCH ===");
        System.out.println(graph.depthFirstSearch("SYS001"));

        System.out.println("\n=== SHORTEST PATH ===");
        System.out.println(
                graph.shortestPath("SYS001", "SYS004"));

        System.out.println("\n=== UNREACHABLE SYSTEM ===");
        System.out.println(
                graph.shortestPath("SYS001", "SYS006"));

        System.out.println("\n=== DISCONNECTED COMPONENT ===");
        System.out.println(graph.breadthFirstSearch("SYS006"));
    }
}
