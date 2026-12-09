# CyberTrack – Milestone 4 Report

## 1. Milestone Summary

Milestone 4 introduces a queue-based workflow for processing pending cybersecurity incidents. The queue follows First In, First Out (FIFO) behavior.

## 2. Revisions from Previous Milestones

The Milestone 2 sequential search and Milestone 3 domain model and collection are retained. The new queue extends the existing application without replacing its primary incident storage.

## 3. Workflow and Structure

The selected workflow is Pending Incident Processing. Incidents enter at the rear of the queue and are processed from the front in arrival order.

An ArrayDeque is used as the underlying dynamic queue. Duplicate incident IDs and null incidents are rejected.

## 4. Implementation

The IncidentQueue class provides enqueue, peekNext, processNext, size, isEmpty, clear, and getWaitingIncidents operations.

Processing an incident removes the oldest waiting incident and changes its status to In Progress.

## 5. Testing Summary

Twelve automated tests were created to cover empty queues, insertion, multiple incidents, FIFO ordering, inspection, removal, size, status updates, duplicate IDs, null input, and clearing the queue.

The complete test suite must pass before submission.

## 6. Design and Complexity Analysis

Let n represent the number of incidents waiting in the queue.

| Operation | Complexity |
|---|---|
| Enqueue | O(n), because duplicate IDs are checked |
| Peek | O(1) |
| Process / Dequeue | O(1) |
| Display | O(n) |
| Size | O(1) |
| Is Empty | O(1) |

The queue requires O(n) additional space. Its dynamic capacity allows it to grow as incidents are added.

## 7. Limitations and Future Improvements

The queue processes incidents by arrival time rather than severity. A future priority queue could allow critical incidents to receive priority. The current implementation provides the required FIFO workflow.

## 8. Execution Evidence

Evidence will include the successful application execution, passing automated tests, FIFO processing demonstration, and repository link.

## 9. Repository

GitHub: https://github.com/WaeilAlhinai/CyberTrack

## 10. Revision History

| Version | Description |
|---|---|
| 1.0 | Initial Milestone 4 implementation and documentation. |