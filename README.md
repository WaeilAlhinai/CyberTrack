## Milestone 8 – Priority-Based Incident Processing

### Overview
Milestone 8 adds priority-based processing to CyberTrack using Java's PriorityQueue. This allows cybersecurity incidents to be processed according to severity instead of only their arrival order.

### Priority Rules
Incidents are processed in this order:
1. CRITICAL
2. HIGH
3. MEDIUM
4. LOW

When incidents have the same severity, the incident submitted first is processed first.

### Implementation
The `PriorityIncidentQueue` class supports:
- Submitting incidents.
- Inspecting the next incident.
- Processing and removing the highest-priority incident.
- Updating incident priority.
- Tracking pending incidents.
- Clearing the queue.
- Preventing duplicate submissions.

The priority queue works with the existing CyberTrack incident collection and stores references to the original incident objects.

### Testing
Automated JUnit tests verify priority ordering, equal-priority handling, priority updates, duplicate prevention, empty queue behavior, and other queue operations.

The complete project test suite passed with **119 tests and 0 failures**.

### Performance Analysis
The priority queue was compared with an unsorted ArrayList using five input sizes and three trials per size.

The experiment measured insertion, inspection, removal, and a complete processing workload.

Performance results are available in:
- `docs/CyberTrack_Priority_Performance.csv`
- `docs/CyberTrack_Priority_Performance_Chart.png`
- `docs/CyberTrack_Milestone8_Performance_Complexity_Analysis.docx`

### Conclusion
The PriorityQueue is suitable for CyberTrack because it efficiently retrieves the most urgent pending incident. It supplements the existing data structures while preserving arrival order among incidents with equal severity.