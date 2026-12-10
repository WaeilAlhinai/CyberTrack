
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class IncidentTreeTest {

    private Incident create(String id) {
        return new Incident(
                id,
                "Test Incident " + id,
                "Security",
                IncidentSeverity.HIGH,
                "Test description",
                new AffectedSystem(
                        "SYS-001",
                        "Office Server",
                        "Server",
                        "IT"
                )
        );
    }

    @Test
    void newTreeIsEmpty() {
        IncidentTree tree = new IncidentTree();
        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertEquals(0, tree.height());
    }

    @Test
    void firstIncidentBecomesRoot() {
        IncidentTree tree = new IncidentTree();
        Incident incident = create("INC-050");
        tree.insert(incident);
        assertSame(incident, tree.search("INC-050"));
    }

    @Test
    void insertsOnBothBranches() {
        IncidentTree tree = new IncidentTree();
        tree.insert(create("INC-050"));
        tree.insert(create("INC-025"));
        tree.insert(create("INC-075"));

        assertEquals(3, tree.size());
        assertEquals(2, tree.height());
    }

    @Test
    void retrievesExistingIncident() {
        IncidentTree tree = new IncidentTree();
        Incident incident = create("INC-050");
        tree.insert(incident);
        assertSame(incident, tree.search("INC-050"));
    }

    @Test
    void missingIncidentReturnsNull() {
        IncidentTree tree = new IncidentTree();
        tree.insert(create("INC-050"));
        assertNull(tree.search("INC-999"));
    }

    @Test
    void duplicateIdIsRejected() {
        IncidentTree tree = new IncidentTree();
        tree.insert(create("INC-050"));

        assertFalse(tree.insert(create("INC-050")));
        assertEquals(1, tree.size());
    }

    @Test
    void duplicateIdIsCaseInsensitive() {
        IncidentTree tree = new IncidentTree();
        tree.insert(create("INC-050"));

        assertFalse(tree.insert(create("inc-050")));
    }

    @Test
    void nullIncidentIsRejected() {
        IncidentTree tree = new IncidentTree();
        assertThrows(IllegalArgumentException.class,
                () -> tree.insert(null));
    }

    @Test
    void blankSearchIdIsRejected() {
        IncidentTree tree = new IncidentTree();
        assertThrows(IllegalArgumentException.class,
                () -> tree.search(" "));
    }

    @Test
    void inorderProducesAscendingOrder() {
        IncidentTree tree = createSevenNodeTree();

        assertEquals(List.of(
                "INC-010", "INC-025", "INC-035",
                "INC-050", "INC-060", "INC-075", "INC-090"
        ), tree.inorderTraversal().stream()
                .map(Incident::getId).toList());
    }

    @Test
    void preorderHasExpectedOrder() {
        IncidentTree tree = createSevenNodeTree();

        assertEquals(List.of(
                "INC-050", "INC-025", "INC-010",
                "INC-035", "INC-075", "INC-060", "INC-090"
        ), tree.preorderTraversal().stream()
                .map(Incident::getId).toList());
    }

    @Test
    void postorderHasExpectedOrder() {
        IncidentTree tree = createSevenNodeTree();

        assertEquals(List.of(
                "INC-010", "INC-035", "INC-025",
                "INC-060", "INC-090", "INC-075", "INC-050"
        ), tree.postorderTraversal().stream()
                .map(Incident::getId).toList());
    }

    @Test
    void levelOrderHasExpectedOrder() {
        IncidentTree tree = createSevenNodeTree();

        assertEquals(List.of(
                "INC-050", "INC-025", "INC-075",
                "INC-010", "INC-035", "INC-060", "INC-090"
        ), tree.levelOrderTraversal().stream()
                .map(Incident::getId).toList());
    }

    @Test
    void ascendingInsertionCreatesRightSkewedTree() {
        IncidentTree tree = new IncidentTree();

        tree.insert(create("A"));
        tree.insert(create("B"));
        tree.insert(create("C"));
        tree.insert(create("D"));

        assertEquals(4, tree.size());
        assertEquals(4, tree.height());
    }

    @Test
    void descendingInsertionCreatesLeftSkewedTree() {
        IncidentTree tree = new IncidentTree();

        tree.insert(create("D"));
        tree.insert(create("C"));
        tree.insert(create("B"));
        tree.insert(create("A"));

        assertEquals(4, tree.height());
    }

    @Test
    void balancedInsertionHasExpectedHeight() {
        IncidentTree tree = createSevenNodeTree();
        assertEquals(3, tree.height());
    }

    @Test
    void findsMinimumAndMaximum() {
        IncidentTree tree = createSevenNodeTree();

        assertEquals("INC-010", tree.minimum().getId());
        assertEquals("INC-090", tree.maximum().getId());
    }

    @Test
    void removesLeafNode() {
        IncidentTree tree = createSevenNodeTree();

        assertTrue(tree.remove("INC-010"));
        assertNull(tree.search("INC-010"));
        assertEquals(6, tree.size());
    }

    @Test
    void removesNodeWithOneChild() {
        IncidentTree tree = new IncidentTree();
        tree.insert(create("B"));
        tree.insert(create("A"));
        tree.insert(create("C"));
        tree.insert(create("D"));

        assertTrue(tree.remove("C"));
        assertEquals(3, tree.size());
        assertNotNull(tree.search("D"));
    }

    @Test
    void removesNodeWithTwoChildren() {
        IncidentTree tree = createSevenNodeTree();

        assertTrue(tree.remove("INC-025"));
        assertNull(tree.search("INC-025"));
        assertEquals(6, tree.size());
        assertEquals(6, tree.inorderTraversal().size());
    }

    @Test
    void missingRemovalReturnsFalse() {
        IncidentTree tree = createSevenNodeTree();
        assertFalse(tree.remove("INC-999"));
        assertEquals(7, tree.size());
    }

    @Test
    void clearResetsTree() {
        IncidentTree tree = createSevenNodeTree();

        tree.clear();

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertEquals(0, tree.height());
    }

    @Test
    void collectionKeepsTreeSynchronizedAfterAddition() {
        IncidentCollection collection = new IncidentCollection();
        Incident incident = create("INC-100");

        collection.addIncident(incident);

        assertSame(incident, collection.getFromTree("INC-100"));
        assertEquals(collection.size(), collection.getTreeSize());
    }

    @Test
    void collectionKeepsTreeSynchronizedAfterRemoval() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(create("INC-100"));

        assertTrue(collection.removeIncident("INC-100"));
        assertNull(collection.getFromTree("INC-100"));
        assertEquals(0, collection.getTreeSize());
    }

    @Test
    void collectionKeepsTreeSynchronizedAfterClear() {
        IncidentCollection collection = new IncidentCollection();
        collection.addIncident(create("INC-100"));
        collection.addIncident(create("INC-200"));

        collection.clear();

        assertEquals(0, collection.getTreeSize());
        assertTrue(collection.isEmpty());
    }

    private IncidentTree createSevenNodeTree() {
        IncidentTree tree = new IncidentTree();

        tree.insert(create("INC-050"));
        tree.insert(create("INC-025"));
        tree.insert(create("INC-075"));
        tree.insert(create("INC-010"));
        tree.insert(create("INC-035"));
        tree.insert(create("INC-060"));
        tree.insert(create("INC-090"));

        return tree;
    }
}
