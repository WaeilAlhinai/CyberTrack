
import java.util.Set;
import java.util.TreeSet;

public class SystemGraphService {

    private final IncidentCollection incidentCollection;
    private final SystemGraph graph;

    public SystemGraphService(IncidentCollection incidentCollection) {
        if (incidentCollection == null) {
            throw new IllegalArgumentException(
                    "Incident collection cannot be null.");
        }

        this.incidentCollection = incidentCollection;
        this.graph = new SystemGraph();

        refreshGraph();
    }

    // Synchronizes graph vertices with affected systems in CyberTrack.
    public void refreshGraph() {
        Set<String> validSystemIds = new TreeSet<>();

        for (Incident incident : incidentCollection.getAll()) {
            if (incident.getAffectedSystem() != null) {
                validSystemIds.add(
                        incident.getAffectedSystem().getSystemId());
            }
        }

        // Add newly referenced systems.
        for (String systemId : validSystemIds) {
            graph.addVertex(systemId);
        }

        // Remove systems no longer referenced by incidents.
        for (String systemId : graph.getVertices()) {
            if (!validSystemIds.contains(systemId)) {
                graph.removeVertex(systemId);
            }
        }
    }

    public boolean connectSystems(String first, String second) {
        refreshGraph();
        return graph.addEdge(first, second);
    }

    public SystemGraph getGraph() {
        refreshGraph();
        return graph;
    }

    public void displayGraph() {
        refreshGraph();

        System.out.println("CyberTrack System Network");
        System.out.println("Vertices: " + graph.getVertexCount());
        System.out.println("Edges: " + graph.getEdgeCount());

        for (String systemId : graph.getVertices()) {
            System.out.println(
                    systemId + " -> " + graph.getNeighbors(systemId));
        }
    }

    public void displayBFS(String start) {
        refreshGraph();

        System.out.println(
                "BFS: " + graph.breadthFirstSearch(start));
    }

    public void displayDFS(String start) {
        refreshGraph();

        System.out.println(
                "DFS: " + graph.depthFirstSearch(start));
    }

    public void displayShortestPath(
            String start, String destination) {

        refreshGraph();

        System.out.println(
                "Shortest path: "
                        + graph.shortestPath(start, destination));
    }
}
