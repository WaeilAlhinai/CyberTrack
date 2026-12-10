
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SystemGraphTest {

    private SystemGraph createGraph() {
        SystemGraph graph = new SystemGraph();

        graph.addVertex("SYS001");
        graph.addVertex("SYS002");
        graph.addVertex("SYS003");
        graph.addVertex("SYS004");
        graph.addVertex("SYS005");
        graph.addVertex("SYS006");
        graph.addVertex("SYS007");

        graph.addEdge("SYS001", "SYS002");
        graph.addEdge("SYS001", "SYS003");
        graph.addEdge("SYS002", "SYS004");
        graph.addEdge("SYS003", "SYS004");
        graph.addEdge("SYS003", "SYS005");
        graph.addEdge("SYS006", "SYS007");

        return graph;
    }

    @Test
    void newGraphIsEmpty() {
        SystemGraph graph = new SystemGraph();

        assertTrue(graph.isEmpty());
        assertEquals(0, graph.getVertexCount());
        assertEquals(0, graph.getEdgeCount());
    }

    @Test
    void addVertexSuccessfully() {
        SystemGraph graph = new SystemGraph();

        assertTrue(graph.addVertex("SYS001"));
        assertTrue(graph.containsVertex("SYS001"));
    }

    @Test
    void duplicateVertexIsRejected() {
        SystemGraph graph = new SystemGraph();

        graph.addVertex("SYS001");

        assertFalse(graph.addVertex("SYS001"));
        assertEquals(1, graph.getVertexCount());
    }

    @Test
    void multipleVerticesCanBeAdded() {
        SystemGraph graph = createGraph();

        assertEquals(7, graph.getVertexCount());
    }

    @Test
    void addUndirectedEdgeSuccessfully() {
        SystemGraph graph = createGraph();

        assertTrue(graph.containsEdge("SYS001", "SYS002"));
        assertTrue(graph.containsEdge("SYS002", "SYS001"));
    }

    @Test
    void duplicateEdgeIsRejected() {
        SystemGraph graph = createGraph();

        assertFalse(graph.addEdge("SYS001", "SYS002"));
        assertEquals(6, graph.getEdgeCount());
    }

    @Test
    void selfLoopIsRejected() {
        SystemGraph graph = createGraph();

        assertThrows(IllegalArgumentException.class,
                () -> graph.addEdge("SYS001", "SYS001"));
    }

    @Test
    void edgeRequiresExistingVertices() {
        SystemGraph graph = new SystemGraph();

        graph.addVertex("SYS001");

        assertThrows(IllegalArgumentException.class,
                () -> graph.addEdge("SYS001", "SYS999"));
    }

    @Test
    void neighborsAreReturnedCorrectly() {
        SystemGraph graph = createGraph();

        assertEquals(
                List.of("SYS002", "SYS003"),
                graph.getNeighbors("SYS001")
        );
    }

    @Test
    void missingVertexIsHandled() {
        SystemGraph graph = createGraph();

        assertThrows(IllegalArgumentException.class,
                () -> graph.getNeighbors("SYS999"));
    }

    @Test
    void removeEdgeSuccessfully() {
        SystemGraph graph = createGraph();

        assertTrue(graph.removeEdge("SYS001", "SYS002"));
        assertFalse(graph.containsEdge("SYS001", "SYS002"));
        assertFalse(graph.containsEdge("SYS002", "SYS001"));
        assertEquals(5, graph.getEdgeCount());
    }

    @Test
    void removeVertexAlsoRemovesIncidentEdges() {
        SystemGraph graph = createGraph();

        assertTrue(graph.removeVertex("SYS003"));

        assertFalse(graph.containsVertex("SYS003"));
        assertFalse(graph.containsEdge("SYS001", "SYS003"));
        assertFalse(graph.containsEdge("SYS003", "SYS004"));
        assertEquals(6, graph.getVertexCount());
        assertEquals(3, graph.getEdgeCount());
    }

    @Test
    void bfsReturnsExpectedOrder() {
        SystemGraph graph = createGraph();

        assertEquals(
                List.of("SYS001", "SYS002", "SYS003",
                        "SYS004", "SYS005"),
                graph.breadthFirstSearch("SYS001")
        );
    }

    @Test
    void dfsReturnsExpectedOrder() {
        SystemGraph graph = createGraph();

        assertEquals(
                List.of("SYS001", "SYS002", "SYS004",
                        "SYS003", "SYS005"),
                graph.depthFirstSearch("SYS001")
        );
    }

    @Test
    void traversalFromIsolatedVertexReturnsOnlyThatVertex() {
        SystemGraph graph = new SystemGraph();

        graph.addVertex("SYS001");

        assertEquals(
                List.of("SYS001"),
                graph.breadthFirstSearch("SYS001")
        );

        assertEquals(
                List.of("SYS001"),
                graph.depthFirstSearch("SYS001")
        );
    }

    @Test
    void traversalDoesNotVisitDisconnectedComponent() {
        SystemGraph graph = createGraph();

        assertFalse(
                graph.breadthFirstSearch("SYS001")
                        .contains("SYS006")
        );
    }

    @Test
    void traversalHandlesCycles() {
        SystemGraph graph = createGraph();

        assertEquals(5,
                graph.breadthFirstSearch("SYS001").size());

        assertEquals(5,
                graph.depthFirstSearch("SYS001").size());
    }

    @Test
    void missingTraversalStartIsRejected() {
        SystemGraph graph = createGraph();

        assertThrows(IllegalArgumentException.class,
                () -> graph.breadthFirstSearch("SYS999"));

        assertThrows(IllegalArgumentException.class,
                () -> graph.depthFirstSearch("SYS999"));
    }

    @Test
    void shortestPathReturnsCorrectPath() {
        SystemGraph graph = createGraph();

        assertEquals(
                List.of("SYS001", "SYS002", "SYS004"),
                graph.shortestPath("SYS001", "SYS004")
        );
    }

    @Test
    void unreachableDestinationReturnsEmptyPath() {
        SystemGraph graph = createGraph();

        assertTrue(
                graph.shortestPath("SYS001", "SYS006").isEmpty()
        );
    }

    @Test
    void shortestPathToSameVertexReturnsThatVertex() {
        SystemGraph graph = createGraph();

        assertEquals(
                List.of("SYS001"),
                graph.shortestPath("SYS001", "SYS001")
        );
    }

    @Test
    void clearRemovesEverything() {
        SystemGraph graph = createGraph();

        graph.clear();

        assertTrue(graph.isEmpty());
        assertEquals(0, graph.getVertexCount());
        assertEquals(0, graph.getEdgeCount());
    }

    @Test
    void emptyAndInvalidIdentifiersAreHandled() {
        SystemGraph graph = new SystemGraph();

        assertThrows(IllegalArgumentException.class,
                () -> graph.addVertex(null));

        assertThrows(IllegalArgumentException.class,
                () -> graph.addVertex(" "));
    }
}
