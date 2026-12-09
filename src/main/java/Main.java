
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IncidentCollection collection = new IncidentCollection();

        AffectedSystem system1 = new AffectedSystem(
                "SYS-001", "Office Server", "Server", "IT Department");

        AffectedSystem system2 = new AffectedSystem(
                "SYS-002", "Employee Laptop", "Laptop", "Security Team");

        collection.addIncident(new Incident(
                "INC-001", "Phishing Email", "Phishing",
                IncidentSeverity.HIGH,
                "Suspicious email detected.", system1));

        collection.addIncident(new Incident(
                "INC-002", "Unauthorized Access", "Access",
                IncidentSeverity.CRITICAL,
                "Unauthorized login detected.", system2));

        boolean running = true;

        while (running) {
            System.out.println("\n========== CyberTrack ==========");
            System.out.println("1. Add Incident");
            System.out.println("2. View All Incidents");
            System.out.println("3. Search Incident");
            System.out.println("4. Update Incident");
            System.out.println("5. Remove Incident");
            System.out.println("6. Incident Summary");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Incident ID: ");
                        String id = scanner.nextLine();

                        System.out.print("Title: ");
                        String title = scanner.nextLine();

                        System.out.print("Type: ");
                        String type = scanner.nextLine();

                        System.out.print("Severity (CRITICAL, HIGH, MEDIUM, LOW): ");
                        IncidentSeverity severity =
                                IncidentSeverity.valueOf(
                                        scanner.nextLine().trim().toUpperCase());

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
                            System.out.println("Incident added successfully.");
                        } else {
                            System.out.println("An incident with that ID already exists.");
                        }
                        break;

                    case "2":
                        System.out.println(collection.displayAll());
                        break;

                    case "3":
                        System.out.print("Enter Incident ID: ");
                        Incident found = collection.getById(scanner.nextLine());

                        if (found == null) {
                            System.out.println("Incident not found.");
                        } else {
                            System.out.println(found);
                        }
                        break;

                    case "4":
                        System.out.print("Incident ID: ");
                        String updateId = scanner.nextLine();

                        System.out.print("New title: ");
                        String newTitle = scanner.nextLine();

                        System.out.print("New type: ");
                        String newType = scanner.nextLine();

                        System.out.print("New severity: ");
                        IncidentSeverity newSeverity =
                                IncidentSeverity.valueOf(
                                        scanner.nextLine().trim().toUpperCase());

                        System.out.print("New description: ");
                        String newDescription = scanner.nextLine();

                        if (collection.updateIncident(updateId, newTitle,
                                newType, newSeverity, newDescription)) {
                            System.out.println("Incident updated.");
                        } else {
                            System.out.println("Incident not found.");
                        }
                        break;

                    case "5":
                        System.out.print("Incident ID to remove: ");

                        if (collection.removeIncident(scanner.nextLine())) {
                            System.out.println("Incident removed.");
                        } else {
                            System.out.println("Incident not found.");
                        }
                        break;

                    case "6":
                        System.out.println("Total incidents: " + collection.size());
                        for (IncidentSeverity level : IncidentSeverity.values()) {
                            System.out.println(level + ": "
                                    + collection.countBySeverity(level));
                        }
                        break;

                    case "0":
                        running = false;
                        System.out.println("CyberTrack closed.");
                        break;

                    default:
                        System.out.println("Invalid menu option.");
                }
            } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
