
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Incident> incidents = new ArrayList<>();

        incidents.add(new Incident(
                "INC-001", "Phishing Email", "Phishing",
                "High", "Suspicious email detected."
        ));

        incidents.add(new Incident(
                "INC-002", "Unauthorized Access", "Access",
                "Critical", "Unauthorized login detected."
        ));

        incidents.add(new Incident(
                "INC-003", "Malware Detection", "Malware",
                "Medium", "Malicious software detected."
        ));

        System.out.println("================================");
        System.out.println("          CyberTrack");
        System.out.println(" Cybersecurity Incident Management");
        System.out.println("================================");

        System.out.println("\nRegistered Incidents: " + incidents.size());

        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter Incident ID to search: ");
        String targetId = scanner.nextLine();

        Incident result = IncidentSearch.searchById(incidents, targetId);

        if (result != null) {
            System.out.println("\nIncident Found!");
            System.out.println("ID: " + result.getId());
            System.out.println("Title: " + result.getTitle());
            System.out.println("Type: " + result.getType());
            System.out.println("Severity: " + result.getSeverity());
            System.out.println("Description: " + result.getDescription());
        } else {
            System.out.println("\nNo matching incident found.");
        }

        scanner.close();
    }
}
