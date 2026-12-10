
import java.util.*;

public class SystemGraph {

    // Each system ID stores its connected neighboring system IDs.
    private final Map<String, Set<String>> adjacencyList;
    private int edgeCount;

    public SystemGraph() {
        adjacencyList = new TreeMap<>();
        edgeCount = 0;
    }

    public boolean addVertex(String systemId) {
        validateId(systemId);

        if (adjacencyList.containsKey(systemId)) {
            return false;
        }

        adjacencyList.put(systemId, new TreeSet<>());
        return true;
    }

    public boolean containsVertex(String systemId) {
        return systemId != null && adjacencyList.containsKey(systemId);
    }

    public boolean removeVertex(String systemId) {
        if (!containsVertex(systemId)) {
            return false;
        }

        for (String neighbor : adjacencyList.get(systemId)) {
            adjacencyList.get(neighbor).remove(systemId);
            edgeCount--;
        }

        adjacencyList.remove(systemId);
        return true;
    }

    public boolean addEdge(String first, String second) {
        validateId(first);
        validateId(second);

        if (first.equals(second)) {
            throw new IllegalArgumentException(
                    "Self-loops are not allowed.");
        }

        if (!containsVertex(first) || !containsVertex(second)) {
            throw new IllegalArgumentException(
                    "Both systems must exist before adding an edge.");
        }

        if (adjacencyList.get(first).contains(second)) {
            return false;
        }

        adjacencyList.get(first).add(second);
        adjacencyList.get(second).add(first);
        edgeCount++;

        return true;
    }

    public boolean containsEdge(String first, String second) {
        if (!containsVertex(first) || !containsVertex(second)) {
            return false;
        }

        return adjacencyList.get(first).contains(second);
    }

    public boolean removeEdge(String first, String second) {
        if (!containsEdge(first, second)) {
            return false;
        }

        adjacencyList.get(first).remove(second);
        adjacencyList.get(second).remove(first);
        edgeCount--;

        return true;
    }

    public List<String> getNeighbors(String systemId) {
        requireVertex(systemId);

        return Collections.unmodifiableList(
                new ArrayList<>(adjacencyList.get(systemId)));
    }

    public int getVertexCount() {
        return adjacencyList.size();
    }

    public int getEdgeCount() {
        return edgeCount;
    }

    public boolean isEmpty() {
        return adjacencyList.isEmpty();
    }

    public void clear() {
        adjacencyList.clear();
        edgeCount = 0;
    }

    public List<String> getVertices() {
        return Collections.unmodifiableList(
                new ArrayList<>(adjacencyList.keySet()));
    }

    // Breadth-first search using a queue.
    public List<String> breadthFirstSearch(String start) {
        requireVertex(start);

        List<String> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.offer(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            result.add(current);

            for (String neighbor : adjacencyList.get(current)) {
                if (visited.add(neighbor)) {
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }

    // Depth-first search using recursion.
    public List<String> depthFirstSearch(String start) {
        requireVertex(start);

        List<String> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();

        depthFirstSearchHelper(start, visited, result);

        return result;
    }

    private void depthFirstSearchHelper(
            String current,
            Set<String> visited,
            List<String> result) {

        visited.add(current);
        result.add(current);

        for (String neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                depthFirstSearchHelper(neighbor, visited, result);
            }
        }
    }

    // Finds a shortest path by number of edges using BFS.
    public List<String> shortestPath(String start, String destination) {
        requireVertex(start);
        requireVertex(destination);

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> previous = new HashMap<>();

        visited.add(start);
        queue.offer(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            if (current.equals(destination)) {
                break;
            }

            for (String neighbor : adjacencyList.get(current)) {
                if (visited.add(neighbor)) {
                    previous.put(neighbor, current);
                    queue.offer(neighbor);
                }
            }
        }

        if (!visited.contains(destination)) {
            return Collections.emptyList();
        }

        LinkedList<String> path = new LinkedList<>();
        String current = destination;

        while (current != null) {
            path.addFirst(current);
            current = previous.get(current);
        }

        return path;
    }

    private void requireVertex(String systemId) {
        validateId(systemId);

        if (!containsVertex(systemId)) {
            throw new IllegalArgumentException(
                    "System does not exist: " + systemId);
        }
    }

    private void validateId(String systemId) {
        if (systemId == null || systemId.isBlank()) {
            throw new IllegalArgumentException(
                    "System ID cannot be null or empty.");
        }
    }
}
