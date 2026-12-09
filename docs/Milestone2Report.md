# CyberTrack – Milestone 2 Report

## 1. Revision Summary
Milestone 2 builds on the initial CyberTrack project by introducing the incident data model, a baseline searching algorithm, formal requirements, automated tests, and a performance measurement plan.

## 2. Requirements Summary
CyberTrack must support registering and viewing incidents, searching by ID, type, and severity, sorting and prioritizing incidents, and managing incoming incident records.

The system must also provide correct results, validate user input, use readable code, support Java 21, and remain maintainable.

The complete requirements are documented in `requirements.md`.

## 3. Baseline Implementation
The baseline implementation uses Java classes named `Incident` and `IncidentSearch`.

Each incident stores:
- Incident ID
- Title
- Type
- Severity
- Description

The application currently stores incidents in an in-memory list. Users can enter an incident ID and search for a matching record.

## 4. Baseline Algorithm
The selected baseline algorithm is sequential searching by incident ID.

The algorithm examines each incident in the list until it finds a matching ID. If no match exists, it returns null.

### Pseudocode
FOR each incident in the incident list:
- Compare the incident ID with the target ID.
- If they match, return the incident.

If no match is found, return null.

## 5. Complexity Analysis
Let n represent the number of incidents.

- Best-case time complexity: O(1)
- Average-case time complexity: O(n)
- Worst-case time complexity: O(n)
- Auxiliary space complexity: O(1)

The complete analysis is documented in `BaselineAnalysis.md`.

## 6. Testing Summary
Automated tests were created for the incident search functionality.

The test cases cover:
- Finding the first incident.
- Finding an incident later in the list.
- Searching an empty list.
- Searching a list containing one incident.
- Searching for a missing incident.
- Finding the last incident.
- Rejecting an invalid target ID.
- Rejecting a null incident list.

## 7. Performance Measurement Plan
The baseline algorithm will be evaluated using datasets containing 100, 1,000, 5,000, 10,000, and 50,000 incidents.

Search targets will be placed at the beginning, middle, and end of each dataset. Missing targets will also be tested.

The primary measurement is the number of ID comparisons. Execution time may also be recorded across three trials.

The complete plan is documented in `PerformancePlan.md`.

## 8. Conclusion
Milestone 2 establishes the foundation for CyberTrack's incident management functionality. The project now has documented requirements, a working baseline implementation, an initial searching algorithm, automated test cases, and a performance measurement plan.

Future milestones can build on this foundation by introducing additional incident management features and more efficient data structures.
