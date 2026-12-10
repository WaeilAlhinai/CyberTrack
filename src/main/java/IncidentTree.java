
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Locale;

public class IncidentTree {

    private static class Node {
        private Incident incident;
        private Node left;
        private Node right;

        private Node(Incident incident) {
            this.incident = incident;
        }
    }

    private Node root;
    private int size;

    private String normalizeId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Incident ID cannot be empty.");
        }
        return id.trim().toLowerCase(Locale.ROOT);
    }

    public boolean insert(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null.");
        }

        String key = normalizeId(incident.getId());

        if (root == null) {
            root = new Node(incident);
            size++;
            return true;
        }

        Node current = root;

        while (true) {
            int comparison = key.compareTo(
                    normalizeId(current.incident.getId()));

            if (comparison == 0) {
                return false;
            } else if (comparison < 0) {
                if (current.left == null) {
                    current.left = new Node(incident);
                    size++;
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node(incident);
                    size++;
                    return true;
                }
                current = current.right;
            }
        }
    }

    public Incident search(String id) {
        String key = normalizeId(id);
        Node current = root;

        while (current != null) {
            int comparison = key.compareTo(
                    normalizeId(current.incident.getId()));

            if (comparison == 0) {
                return current.incident;
            }

            current = comparison < 0
                    ? current.left : current.right;
        }

        return null;
    }

    public boolean contains(String id) {
        return search(id) != null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int height() {
        return height(root);
    }

    private int height(Node node) {
        if (node == null) {
            return 0;
        }

        return 1 + Math.max(height(node.left), height(node.right));
    }

    public List<Incident> inorderTraversal() {
        List<Incident> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private void inorder(Node node, List<Incident> result) {
        if (node == null) return;

        inorder(node.left, result);
        result.add(node.incident);
        inorder(node.right, result);
    }

    public List<Incident> preorderTraversal() {
        List<Incident> result = new ArrayList<>();
        preorder(root, result);
        return result;
    }

    private void preorder(Node node, List<Incident> result) {
        if (node == null) return;

        result.add(node.incident);
        preorder(node.left, result);
        preorder(node.right, result);
    }

    public List<Incident> postorderTraversal() {
        List<Incident> result = new ArrayList<>();
        postorder(root, result);
        return result;
    }

    private void postorder(Node node, List<Incident> result) {
        if (node == null) return;

        postorder(node.left, result);
        postorder(node.right, result);
        result.add(node.incident);
    }

    public List<Incident> levelOrderTraversal() {
        List<Incident> result = new ArrayList<>();

        if (root == null) return result;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.remove();
            result.add(current.incident);

            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }

        return result;
    }

    public Incident minimum() {
        if (root == null) return null;

        Node current = root;
        while (current.left != null) {
            current = current.left;
        }

        return current.incident;
    }

    public Incident maximum() {
        if (root == null) return null;

        Node current = root;
        while (current.right != null) {
            current = current.right;
        }

        return current.incident;
    }

    public boolean remove(String id) {
        String key = normalizeId(id);

        if (!contains(key)) return false;

        root = remove(root, key);
        size--;
        return true;
    }

    private Node remove(Node node, String key) {
        if (node == null) return null;

        int comparison = key.compareTo(
                normalizeId(node.incident.getId()));

        if (comparison < 0) {
            node.left = remove(node.left, key);
        } else if (comparison > 0) {
            node.right = remove(node.right, key);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node successor = node.right;
            while (successor.left != null) {
                successor = successor.left;
            }

            node.incident = successor.incident;
            node.right = remove(node.right,
                    normalizeId(successor.incident.getId()));
        }

        return node;
    }

    public void clear() {
        root = null;
        size = 0;
    }
}
