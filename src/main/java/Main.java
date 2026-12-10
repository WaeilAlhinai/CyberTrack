
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            IncidentCollection collection = new IncidentCollection();
            IncidentQueue workflowQueue = new IncidentQueue();
            PriorityIncidentQueue priorityQueue = new PriorityIncidentQueue();

            // Sample incidents
            collection.addIncident(new Incident(
                    "INC-001", "Phishing Email", "Phishing",
                    IncidentSeverity.HIGH,
                    "Suspicious email detected.",
                    new AffectedSystem(
                            "SYS-001", "Office Server", "Server", "IT Department")));

            collection.addIncident(new Incident(
                    "INC-002", "Unauthorized Access", "Access",
                    IncidentSeverity.CRITICAL,
                    "Unauthorized login detected.",
                    new AffectedSystem(
                            "SYS-002", "Employee Laptop", "Laptop", "Security Team")));

            SystemGraphService graphService =
                    new SystemGraphService(collection);

            boolean running = true;

            while (running) {
                printMainMenu();

                if (!scanner.hasNextLine()) {
                    break;
                }

                String choice = scanner.nextLine().trim();

                try {
                    switch (choice) {
                        case "1" ->
                                addIncident(scanner, collection, graphService);
                        case "2" ->
                                System.out.println(collection.displayAll());
                        case "3" ->
                                searchIncident(scanner, collection);
                        case "4" ->
                                updateIncident(scanner, collection);
                        case "5" ->
                                removeIncident(scanner, collection, graphService);
                        case "6" ->
                                showSummary(collection);
                        case "7" ->
                                manageFifoQueue(scanner, collection, workflowQueue);
                        case "8" ->
                                managePriorityQueue(scanner, collection, priorityQueue);
                        case "9" ->
                                manageNetwork(scanner, graphService);
                        case "10" ->
                                showTreeAndSortedIncidents(collection);
                        case "0" -> {
                            running = false;
                            System.out.println("CyberTrack closed.");
                        }
                        default ->
                                System.out.println("Invalid menu option. Choose 0-10.");
                    }
                } catch (IllegalArgumentException |
                         IndexOutOfBoundsException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n========== CyberTrack ==========");
        System.out.println("1. Add Incident");
        System.out.println("2. View All Incidents");
        System.out.println("3. Search Incident");
        System.out.println("4. Update Incident");
        System.out.println("5. Remove Incident");
        System.out.println("6. Incident Summary");
        System.out.println("7. FIFO Workflow Queue");
        System.out.println("8. Priority Incident Queue");
        System.out.println("9. System Network Graph");
        System.out.println("10. Tree and Priority-Sorted View");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addIncident(
            Scanner scanner,
            IncidentCollection collection,
            SystemGraphService graphService) {

        System.out.print("Incident ID: ");
        String id = scanner.nextLine();

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Type: ");
        String type = scanner.nextLine();

        IncidentSeverity severity =
                readSeverity(scanner,
                        "Severity (CRITICAL, HIGH, MEDIUM, LOW): ");

        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Affected System ID: ");
        String systemId = scanner.nextLine();

        System.out.print("Affected System Name: ");
        String systemName = scanner.nextLine();

        System.out.print("System Type: ");
        String systemType = scanner.nextLine();

        System.out.print("System Owner: ");
        String owner = scanner.nextLine();

        AffectedSystem system = new AffectedSystem(
                systemId, systemName, systemType, owner);

        Incident incident = new Incident(
                id, title, type, severity, description, system);

        if (collection.addIncident(incident)) {
            graphService.refreshGraph();
            System.out.println("Incident added successfully.");
        } else {
            System.out.println(
                    "An incident with that ID already exists.");
        }
    }

    private static void searchIncident(
            Scanner scanner, IncidentCollection collection) {

        System.out.print("Enter Incident ID: ");
        Incident found = collection.getById(scanner.nextLine());

        System.out.println(
                found == null ? "Incident not found." : found);
    }

    private static void updateIncident(
            Scanner scanner, IncidentCollection collection) {

        System.out.print("Incident ID: ");
        String id = scanner.nextLine();

        System.out.print("New title: ");
        String title = scanner.nextLine();

        System.out.print("New type: ");
        String type = scanner.nextLine();

        IncidentSeverity severity =
                readSeverity(scanner, "New severity: ");

        System.out.print("New description: ");
        String description = scanner.nextLine();

        if (collection.updateIncident(
                id, title, type, severity, description)) {
            System.out.println("Incident updated.");
        } else {
            System.out.println("Incident not found.");
        }
    }

    private static void removeIncident(
            Scanner scanner,
            IncidentCollection collection,
            SystemGraphService graphService) {

        System.out.print("Incident ID to remove: ");

        if (collection.removeIncident(scanner.nextLine())) {
            graphService.refreshGraph();
            System.out.println("Incident removed.");
        } else {
            System.out.println("Incident not found.");
        }
    }

    private static void showSummary(IncidentCollection collection) {
        System.out.println("Total incidents: " + collection.size());

        for (IncidentSeverity level : IncidentSeverity.values()) {
            System.out.println(
                    level + ": " + collection.countBySeverity(level));
        }

        System.out.println(
                "Incident tree size: " + collection.getTreeSize());

        System.out.println(
                "Incident tree height: " + collection.getTreeHeight());
    }

    private static void manageFifoQueue(
            Scanner scanner,
            IncidentCollection collection,
            IncidentQueue queue) {

        System.out.println("\n--- FIFO Workflow Queue ---");
        System.out.println("1. Add existing incident to queue");
        System.out.println("2. View waiting incidents");
        System.out.println("3. Peek next incident");
        System.out.println("4. Process next incident");
        System.out.println("5. Clear queue");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                System.out.print("Incident ID to enqueue: ");
                Incident incident =
                        collection.getById(scanner.nextLine());

                if (incident == null) {
                    System.out.println("Incident not found.");
                } else {
                    queue.enqueue(incident);
                    System.out.println("Incident added to FIFO queue.");
                }
            }
            case "2" -> {
                List<Incident> waiting = queue.getWaitingIncidents();

                if (waiting.isEmpty()) {
                    System.out.println("FIFO queue is empty.");
                } else {
                    waiting.forEach(System.out::println);
                }
            }
            case "3" -> {
                Incident next = queue.peekNext();

                System.out.println(
                        next == null ? "FIFO queue is empty." : next);
            }
            case "4" -> {
                Incident processed = queue.processNext();

                System.out.println(
                        processed == null
                                ? "FIFO queue is empty."
                                : "Processed incident:\n" + processed);
            }
            case "5" -> {
                queue.clear();
                System.out.println("FIFO queue cleared.");
            }
            default ->
                    System.out.println("Invalid FIFO queue option.");
        }

        System.out.println("Waiting incidents: " + queue.size());
    }

    private static void managePriorityQueue(
            Scanner scanner,
            IncidentCollection collection,
            PriorityIncidentQueue queue) {

        System.out.println("\n--- Priority Incident Queue ---");
        System.out.println("1. Submit existing incident");
        System.out.println("2. View pending incidents by priority");
        System.out.println("3. Peek highest-priority incident");
        System.out.println("4. Process highest-priority incident");
        System.out.println("5. Update pending incident priority");
        System.out.println("6. Clear priority queue");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                System.out.print("Incident ID to submit: ");
                Incident incident =
                        collection.getById(scanner.nextLine());

                if (incident == null) {
                    System.out.println("Incident not found.");
                } else {
                    System.out.println(
                            queue.submitIncident(incident)
                                    ? "Incident submitted to priority queue."
                                    : "That incident is already pending.");
                }
            }
            case "2" -> {
                List<Incident> pending =
                        queue.getPendingInPriorityOrder();

                if (pending.isEmpty()) {
                    System.out.println("Priority queue is empty.");
                } else {
                    pending.forEach(System.out::println);
                }
            }
            case "3" -> {
                Incident next = queue.peekNextIncident();

                System.out.println(
                        next == null ? "Priority queue is empty." : next);
            }
            case "4" -> {
                Incident processed = queue.processNextIncident();

                System.out.println(
                        processed == null
                                ? "Priority queue is empty."
                                : "Processed highest-priority incident:\n"
                                + processed);
            }
            case "5" -> {
                System.out.print("Incident ID: ");
                String id = scanner.nextLine();

                IncidentSeverity severity =
                        readSeverity(scanner, "New severity: ");

                System.out.println(
                        queue.updatePriority(id, severity)
                                ? "Priority updated."
                                : "Incident is not pending in the priority queue.");
            }
            case "6" -> {
                queue.clear();
                System.out.println("Priority queue cleared.");
            }
            default ->
                    System.out.println("Invalid priority queue option.");
        }

        System.out.println(
                "Pending incidents: " + queue.pendingCount());
    }

    private static void manageNetwork(
            Scanner scanner, SystemGraphService service) {

        System.out.println("\n--- System Network Graph ---");
        System.out.println("1. Display network");
        System.out.println("2. Connect two systems");
        System.out.println("3. Breadth-first search (BFS)");
        System.out.println("4. Depth-first search (DFS)");
        System.out.println("5. Shortest path");
        System.out.print("Choose: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> service.displayGraph();

            case "2" -> {
                System.out.print("First system ID: ");
                String first = scanner.nextLine();

                System.out.print("Second system ID: ");
                String second = scanner.nextLine();

                System.out.println(
                        service.connectSystems(first, second)
                                ? "Systems connected."
                                : "Those systems are already connected.");
            }

            case "3" -> {
                System.out.print("Starting system ID: ");
                service.displayBFS(scanner.nextLine());
            }

            case "4" -> {
                System.out.print("Starting system ID: ");
                service.displayDFS(scanner.nextLine());
            }

            case "5" -> {
                System.out.print("Starting system ID: ");
                String start = scanner.nextLine();

                System.out.print("Destination system ID: ");
                service.displayShortestPath(
                        start, scanner.nextLine());
            }

            default ->
                    System.out.println("Invalid graph option.");
        }
    }

    private static void showTreeAndSortedIncidents(
            IncidentCollection collection) {

        if (collection.isEmpty()) {
            System.out.println("No incidents are available.");
            return;
        }

        System.out.println("\nIncident tree (inorder by ID):");
        collection.getTreeInorder().forEach(System.out::println);

        System.out.println(
                "\nIncidents sorted by severity (highest first):");

        IncidentAlgorithms.mergeSort(collection.getAll())
                .forEach(System.out::println);
    }

    private static IncidentSeverity readSeverity(
            Scanner scanner, String prompt) {

        System.out.print(prompt);

        return IncidentSeverity.valueOf(
                scanner.nextLine().trim().toUpperCase());
    }
}
